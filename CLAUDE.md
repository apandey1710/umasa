# CLAUDE.md

Guidance for Claude Code when working in this repository.

## Purpose & working mode

This is a **personal Java learning project**. The goal is for the user to learn,
not to ship features. That changes how you should behave here:

- **Do NOT write or edit code in project files unless the user explicitly asks for
  it.** Explaining, outlining steps, sketching pseudocode in chat, and pointing at
  the right APIs are all fine and preferred. Actual edits to files under `src/`
  require an explicit request ("write it", "implement this", "add the code", etc.).
- **Code examples in chat are fine and encouraged** — showing real, complete code
  snippets alongside an explanation is welcome. The restriction is only about
  *writing code into the project's files*, not about illustrating ideas in the
  conversation.
- **Explain in depth.** When a topic comes up, give detailed, educational
  explanations — the *why* behind an approach, trade-offs, common pitfalls, and how
  the relevant Java/Maven machinery actually works. Err on the side of teaching.
- When the user asks "how do I…", default to a conceptual walkthrough first, and
  only produce code if they then ask for it.

## What this project is

- **Build tool:** Maven (`pom.xml` at the repo root).
- **Coordinates:** `org.example:umasa:1.0-SNAPSHOT`.
- **Java version:** **26** (`maven.compiler.source`/`target` = `26`). A matching
  JDK (25+/26) is required — see the language-feature note below.
- **Source layout:** standard Maven — `src/main/java/org/example/`.
- **Entry point:** `src/main/java/org/example/Main.java`.

## Modern Java features in use (important context)

`Main.java` uses recent "beginner-friendly" Java features. Don't mistake them for
mistakes or try to "modernize" them away:

- **Instance/compact `main`:** declared as `static void main()` with **no
  `String[] args`**. The newer launch protocol allows a `main` without the
  parameter (and even non-`static`). This only works on a sufficiently new JDK.
- **`IO.println(...)`:** uses the new auto-imported `java.lang.IO` class instead of
  `System.out.println`. No `import` is needed for it.

Because of these, the code will **not compile on older JDKs**. If a build fails with
"cannot find symbol: IO" or complains about the `main` signature, the cause is
almost certainly a JDK version mismatch, not the code.

## Common commands

Run these from the repo root.

- **Compile:** `mvn compile`
- **Clean build:** `mvn clean compile`
- **Run tests:** `mvn test` (no tests exist yet)
- **Package:** `mvn package` (produces a plain JAR in `target/`; not an
  executable fat JAR — there's no shade/assembly plugin configured)

Running `Main` is currently easiest from the IDE (IntelliJ — note the `.idea/`
folder). There is no `exec-maven-plugin` configured yet, so `mvn exec:java` won't
work without adding it.

## Conventions & notes

- Keep the `pom.xml` minimal unless the user asks to add dependencies/plugins, and
  when you do, **explain what each addition does** before/while adding it.
- The package is `org.example` (the IDE default). Don't rename it unless asked.
- `target/` is build output — never edit by hand; it's safe to delete.
