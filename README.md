# LLM dependency upgrader (Java / Maven)

- `demo-app/`: target app with deliberately vulnerable versions. Do not deploy.
- `upgrader/`: scanner, local vulnerability library (`src/main/resources/vulndb.json`) and LLM agent.

| Library | From | To | CVE | Severity | Code change |
|---|---|---|---|---|---|
| log4j-core | 2.14.1 | 2.25.4 | CVE-2021-44228, CVE-2021-45046 | Critical | No |
| commons-text | 1.9 | 1.14.0 | CVE-2022-42889 | Critical | No |
| snakeyaml | 1.33 | 2.4 | CVE-2022-1471 | Critical (NVD) | Yes, `ConfigLoader.java` |
| jsoup | 1.13.1 | 1.23.2 | CVE-2021-37714 | High | Yes, `HtmlSanitizer.java` |
| jackson-mapper-asl | 1.9.13 | jackson-databind 2.18.12 | CVE-2019-10202, CVE-2019-10172 | Critical, High | Yes, `JsonExporter.java` |

## Run
Needs JDK 17+, Maven, access to Maven Central and an LLM API key.

    cd demo-app && mvn test && cd ..          # baseline passes
    cd upgrader && mvn package && cd ..
    java -jar upgrader/target/upgrader-1.0.0.jar scan demo-app
    export LLM_API_KEY=your-key               # PowerShell: $env:LLM_API_KEY="your-key"
    java -jar upgrader/target/upgrader-1.0.0.jar upgrade demo-app

Optional: `LLM_MODEL`, `LLM_BASE_URL`, `MVN_CMD`. For an OpenAI-compatible endpoint set
`LLM_PROVIDER=openai` and `LLM_MODEL`.

## Flow
scan -> LLM picks versions (checked against the library) -> pom.xml updated -> `mvn clean test`
-> on failure the LLM rewrites the source (up to 3 tries) -> rescan. Any failure rolls back.

## Limits
- Scans direct dependencies in one pom.xml; no transitive, parent or BOM resolution.
- The vulnerability library is a hand-maintained list, not a live feed.
- Source files and build output are sent to your LLM provider.
- LLM-written code runs during tests. Use a sandbox for untrusted projects, and review the diff.
