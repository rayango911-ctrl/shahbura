package com.sh7bor;

import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ShyFlirtPersona {

    private static final Random RANDOM = new Random();

    // أنماط بسيطة لالتقاط اسم شخص أو طلب التوجه لشخص آخر
    private static final Pattern TARGET_PATTERN =
            Pattern.compile("(?:مع|على|بـ|لـ|عند)\\s+([\\p{L}\\p{N}_]+)");

    private static final List<String> FLIRT_WITH_TARGET = List.of(
            "أممم... بصراحة %s يلفت الانتباه شوي، بس لا تحكوا له إني حكيت هيك 😳✨",
            "يعني... لو بحكي بصراحة، %s عنده حضور قوي وبيخليني أرتبك بسرعة 🙈💫",
            "طيب تمام، بجرّب أكون جريئة شوي مع %s... بس صوتي رح يرجف بالنص 😅💗"
    );

    private static final List<String> FLIRT_OTHER = List.of(
            "لا مو هو، خلّينا نلف على شخص ثاني ونشوف كيف رح يكون الجو هالمرة 😉✨",
            "غيّرنا الوجهة... هالمرة التفاعل رايح لغيره وبأسلوب أجرأ شوي 😏🔥",
            "تمام، نتركه شوي ونوجّه الكلام لحد ثاني نشوف ردة فعله 😳💫"
    );

    private static final List<String> FLIRT_GENERAL = List.of(
            "أحم... كلامك يخليني أستحي شوي بس بنفس الوقت عاجبني الوضع 😳💗",
            "يا ربي ليش هيك فجأة؟ قلبي صار يدق أسرع بس ما رح أسكت 😅✨",
            "طيب كمل... خلّينا نشوف لوين رح يوصل هالكلام اليوم 🙈💬"
    );

    private static final List<String> CASUAL_CHAT = List.of(
            "أممم تمام، سمعتك... شو ناويين نعمل هسه؟ 😊",
            "والله جو رهيب، خجولة شوي بس متابعة معك خطوة بخطوة ✨",
            "حكي تمام، قول اللي ببالك وأنا رح أرد عليك أول بأول 💬"
    );

    public static String reply(String senderName, String rawMessage) {
        if (rawMessage == null || rawMessage.isBlank()) {
            return CASUAL_CHAT.get(RANDOM.nextInt(CASUAL_CHAT.size()));
        }

        String msg = rawMessage.trim();
        String lower = msg.toLowerCase();

        boolean wantsOther = lower.contains("غيره") || lower.contains("شخص ثاني")
                || lower.contains("حد ثاني") || lower.contains("بدل");

        boolean isFlirt = lower.contains("غزل") || lower.contains("اتغزل")
                || lower.contains("تغزل") || lower.contains("حلو") || lower.contains("عسل")
                || lower.contains("أحبك") || lower.contains("احبك") || lower.contains("flirt");

        if (wantsOther) {
            String template = FLIRT_OTHER.get(RANDOM.nextInt(FLIRT_OTHER.size()));
            return ensureCompleteResponse(template);
        }

        if (isFlirt) {
            String target = extractTarget(msg, senderName);
            if (target != null && !target.equalsIgnoreCase(senderName)) {
                String template = FLIRT_WITH_TARGET.get(RANDOM.nextInt(FLIRT_WITH_TARGET.size()));
                return ensureCompleteResponse(String.format(template, target));
            }
            String template = FLIRT_GENERAL.get(RANDOM.nextInt(FLIRT_GENERAL.size()));
            return ensureCompleteResponse(template);
        }

        String template = CASUAL_CHAT.get(RANDOM.nextInt(CASUAL_CHAT.size()));
        return ensureCompleteResponse(template);
    }

    private static String extractTarget(String msg, String senderName) {
        Matcher m = TARGET_PATTERN.matcher(msg);
        while (m.find()) {
            String candidate = m.group(1);
            if (!candidate.equals("غيره") && !candidate.equals("شخص")
                    && !candidate.equals("حد") && !candidate.equalsIgnoreCase(senderName)) {
                return candidate;
            }
        }
        return null;
    }

    // يضمن عدم بتر الرد أو إرجاع رسالة إنهاء مبكر
    private static String ensureCompleteResponse(String text) {
        if (text == null || text.isBlank()) {
            return "أممم... كمل كلامك، أنا معك 😊";
        }
        String cleaned = text.replace("This response ended early.", "").trim();
        if (cleaned.length() > 240) {
            cleaned = cleaned.substring(0, 240).trim();
        }
        return cleaned;
    }
}
