name: build
on: [push, workflow_dispatch]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v5
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '25'
      - run: |
          git clone --depth 1 -b 26.2 https://github.com/FabricMC/fabric-example-mod template
          unzip -q shahbura-source.zip
          rm -rf template/src
          cp -r shahbura/src shahbura/build.gradle shahbura/gradle.properties template/
          cd template
          chmod +x gradlew
          ./gradlew build
      - uses: actions/upload-artifact@v4
        with:
          name: shahbura-jar
          path: template/build/libs/*.jar
