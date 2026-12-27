NEMO AI — FRESH ANDROID PROJECT

Package: com.nemo.ai
Project root: Vatn-main
Android: Kotlin / Android Gradle Plugin 8.6.1 / Kotlin 2.0.21
Build workflow: .github/workflows/main.yml

IMPORTANT SOURCE LAYOUT
- app/src/main/java/com/nemo/ai/Cfg.kt: settings/preferences and mixColor helper.
- app/src/main/java/com/nemo/ai/brain.kt: Mem and Brain AI engine.
- app/src/main/java/com/nemo/ai/PanchangFetcher.kt: live Chennai Panchang retrieval.
- app/src/main/java/com/nemo/ai/Cmd.kt: typed/voice settings commands.
- Other existing Kotlin files, resources, manifest, and Bubble HTML are retained.

PANCHANG NOTES
- PanchangFetcher is declared in exactly one Kotlin source file.
- Brain.ask routes Panchang requests directly to PanchangFetcher before requiring an AI key.
- Timestamp parsing accepts fractional seconds and ISO timezone offsets.
- The final machine-readable line remains: Nakshatra: ... | Tamil month: ...
- This endpoint is astronomical sidereal/Lahiri, not Vakya Panchangam.

BUILD ON GITHUB
1. Extract this ZIP.
2. Upload the contents of Vatn-main to the root of your GitHub repository (not the enclosing folder).
3. Commit to main.
4. Open Actions > Build Nemo APK.
5. Download the Nemo-APK artifact after the workflow succeeds.

API KEYS
Add your Gemini/Claude key inside Nemo's setup screen. Do not put API keys or access tokens into source files or GitHub commits.

BUILD VERIFICATION
The source archive and XML/resource structure were checked locally. A full Android Gradle build and APK installation have NOT been executed in this environment. The GitHub Actions build is the required final compile check; do not treat the project as verified until that workflow completes successfully.
