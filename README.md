# LEIPhotos — Desktop Photo Library & Album Manager

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Academic Project](https://img.shields.io/badge/Academic--Project-FCUL--2026-blue)](#academic-context--attribution)
[![Language](https://img.shields.io/badge/Language-Java%2017%2B-orange)](#technical-specifications--system-architecture)
[![UI Toolkit](https://img.shields.io/badge/UI%20Toolkit-Eclipse%20SWT-purple)](#getting-started)
[![Testing](https://img.shields.io/badge/Testing-JUnit%205-green)](#technical-specifications--system-architecture)
[![Focus](https://img.shields.io/badge/Focus-OOD%20%7C%20Design%20Patterns-red)](#applied-design-patterns)

A full-featured desktop photo management application built in **Java** following **Object-Oriented Design (OOD)** principles, layered architecture, and classic software design patterns. Developed around an architectural class specification provided by course faculty, the system supports photo library lifecycle management, dynamic filtered views with event-driven caching, custom albums, regular expression search, and EXIF metadata parsing.

<p align="center">
  <img src="docs/class_diagram.png" alt="LEIPhotos Architectural Class Diagram" width="100%">
  <br>
  <em>Figure 1: Integrated Package and Class Architecture Diagram for the LEIPhotos System.</em>
</p>

> **Academic Context & Portfolio Preservation:** Developed in 2026 in collaboration with **two fellow Software Engineering students** for the **Object-Oriented Development** (_Desenvolvimento Centrado em Objetos — DCO_) course within the BSc in Software Engineering program at the **Faculty of Sciences of the University of Lisbon (FCUL)**. Implemented from a foundational UML class specification provided by the course professor, the team's technical mastery and architectural understanding were validated through a **comprehensive individual written exam (accounting for 80% of the final project grade)**. This repository was refactored and documented for portfolio preservation and adherence to industry standards.

---

## Technical Specifications & System Architecture

- **Layered & Decoupled Package Architecture:** Strictly organized into four primary packages (`ui`, `domain`, `services`, `utils`) enforcing unidirectional dependencies (`ui` $\rightarrow$ `domain` $\rightarrow$ `services` / `utils`) and encapsulating domain internals behind a unified facade.
- **Event-Driven Domain Model:** Built on a generic `Subject<E>` / `Listener<E>` Observer infrastructure, ensuring `MainLibrary` broadcasts granular domain events (`PhotoAddedLibraryEvent`, `PhotoRemovedLibraryEvent`, `PhotoChangedLibraryEvent`) to keep views and albums synchronized in real time.
- **Dynamic Views & Caching Engine:** Implements filtered and sorted library views (`ALL_MAIN`, `ALL_TRASH`, `FAVOURITES_MAIN`, `MOST_RECENT`) backed by `Predicate<IPhoto>`, `Comparator<IPhoto>`, and an invalidated cache in `MainLibraryView` for efficient repeated queries.
- **Soft-Deletion & Trash Lifecycle:** Manages photo removal via `RecentlyDeletedLibrary` (extending `ATrashLibrary`), retaining deleted items for a configurable retention window before lazy cleanup upon view retrieval.
- **EXIF Metadata Extraction & Regex Matching:** Integrates the external `JavaXT` imaging library via an Adapter layer to parse camera model, manufacturer, capture timestamps, and GPS coordinates, paired with `RegExprMatchable` across domain records (`Photo`, `PhotoMetadata`, `GPSLocation`).
- **Architectural Evolution (UML Design Extension):** Designed a backward-compatible UML extension introducing **Smart Albums** (automated predicate-based photo collection) and **Folder Albums** (hierarchical album nesting via the Composite pattern).

---

## System Overview & Component Structure

The codebase is structured across four decoupled layers and six specialized domain sub-packages:

```text
  ┌────────────────────────────────────────────────────────────────────────┐
  │                           SYSTEM LAYERS                                │
  ├────────────────────────────────────────────────────────────────────────┤
  │ 1. Presentation (ui)     ──► Eclipse SWT Desktop Graphical Interface   │
  │ 2. Facade & Controllers  ──► LEIPhotos Entry Point & Use-Case Logic    │
  │ 3. Domain Core & Views   ──► Entities, Events, Albums & Cached Views   │
  │ 4. Services & Utils      ──► JavaXT EXIF Adapter & Observer Primitives │
  └────────────────────────────────────────────────────────────────────────┘
```

---

## Applied Design Patterns

All core domain responsibilities and cross-layer interactions are structured around established Object-Oriented design patterns:

| Pattern                 | Implementation                                                          | Architectural Role                                                                                                                                       |
| :---------------------- | :---------------------------------------------------------------------- | :------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Facade**              | `LEIPhotos`, `IPhoto`, `I*Controller`                                   | Exposes a clean, restricted API to the `ui` layer while hiding internal domain implementations.                                                          |
| **Observer**            | `Subject<E>`, `Listener<E>`, `MainLibrary`, `MainLibraryView`, `AAlbum` | Propagates photo additions, edits, and deletions to invalidate view caches and prune albums automatically.                                               |
| **Adapter**             | `JavaXTMetadataReaderAdapter`                                           | Adapts `services.JavaXTJpegMetadataReader` to `JpegMetadataReader` and translates low-level exceptions into domain exceptions (`JpegMetadataException`). |
| **Factory & Singleton** | `PhotoFactory`, `JpegMetadataReaderFactory`                             | Centralizes object instantiation using thread-safe Java `enum` singletons.                                                                               |
| **Template Method**     | `ATrashLibrary`, `ALibraryView`, `AAlbum`                               | Defines skeleton workflows for lazy trash cleanup, predicate/comparator view evaluation, and album listener hooks.                                       |
| **Strategy**            | `java.util.Comparator<IPhoto>`, `java.util.function.Predicate<IPhoto>`  | Enables runtime swapping of sorting criteria and dynamic filtering rules across library views.                                                           |
| **Composite (Design)**  | `IAlbumElement`, `IPhoto`, `IAlbum`, `AAlbum` (Part II Extension)       | Unifies photos and albums under `IAlbumElement`, allowing albums to recursively nest sub-albums and photos to arbitrary depth.                           |

---

## Architectural Evolution (Design Proposal — Part II)

As part of the second phase of the project, we designed a backward-compatible architectural extension (also available in full PDF format in [`architectural_extension.pdf`](docs/architectural_extension.pdf)) to support automated and hierarchical album organization without altering existing client contracts:

<p align="center">
  <img src="docs/architectural_extension.png" alt="Part II Architectural Extension UML Diagram" width="100%">
  <br>
  <em>Figure 2: UML Class Diagram Extension for Smart Albums (Observer) and Hierarchical Folder Albums (Composite).</em>
</p>

- **Smart Albums (Observer & Polymorphism):** `SmartAlbum` specializes `AAlbum` with a logical `criteria` (`Predicate<IAlbumElement>`). Leveraging the `Listener<PhotoLibraryEvent>` contract inherited by `IAlbum`, it overrides `processEvent` to intercept `MainLibrary` notifications and automatically populate incoming photos that satisfy the predicate[cite: 2].
- **Folder Albums (Composite Pattern):** Introduces `IAlbumElement` as a common supertype for both `IPhoto` and `IAlbum`. Refactoring `AAlbum` to manage a generic collection of `IAlbumElement` instances enables recursive folder-like album hierarchies of unlimited depth[cite: 2].

---

## Getting Started

### Prerequisites

- **Java Development Kit (JDK):** JDK 17 or higher (utilizes Java `record` types, generics, lambdas, and `java.time`).
- **Dependencies:** Eclipse SWT library matching your operating system (`win32`, `cocoa`, or `gtk`) and `javaxt-core` JAR configured on the build path.

### Build & Execution Sequence

1. **Clone the Repository:**
    ```bash
    git clone [https://github.com/LuisPinto2/leiphotos.git](https://github.com/LuisPinto2/leiphotos.git)
    cd leiphotos
    ```
2. **Import & Configure Build Path:**
   Open the `LeiPhotos/` project in your IDE (Eclipse or IntelliJ IDEA) and ensure the provided SWT and JavaXT libraries are included in the project classpath.
3. **Run the Application & Verification Suites:**
    - **Desktop GUI:** Run the main entry class in the `leiphotos.ui` package to launch the interactive SWT interface.
    - **Automated End-to-End Walkthrough:** Run `SimpleClient` (`leiphotos.client`) to execute a console demonstration covering photo imports, favorites, regex searches, album management, and timed trash cleanup.
    - **Unit Test Suite:** Execute the **JUnit 5** test suites in `tests/leiphotos/` (covering `Photo`, `RecentlyDeletedLibrary`, and end-to-end workflows) to verify domain invariants and edge cases.

---

## Repository Structure

```text
leiphotos/
├── docs/
│   ├── class_diagram.png            # Part I base UML class architecture diagram
│   └── architectural_extension.png  # Part II UML extension diagram (Smart & Folder Albums)
├── LeiPhotos/
│   ├── photos/                      # Sample JPEG dataset with EXIF & GPS metadata for testing
│   ├── resources/                   # Application visual assets
│   ├── src/
│   │   ├── javaxt/io/               # Provided JavaXT Image wrapper for EXIF extraction
│   │   └── leiphotos/
│   │       ├── client/              # Automated end-to-end console demo (SimpleClient)
│   │       ├── domain/              # Core domain model, controllers, views, albums & metadata adapters
│   │       ├── services/            # Low-level JavaXT JPEG metadata reader service
│   │       ├── ui/                  # Provided Eclipse SWT graphical user interface
│   │       └── utils/               # Generic Observer interfaces & RegExprMatchable contract
│   ├── tests/leiphotos/
│   │   ├── client/                  # End-to-end integration test suites
│   │   └── domain/                  # JUnit 5 unit tests
│   ├── .classpath                   # Eclipse build path configuration
│   └── .project                     # Eclipse project descriptor
├── .gitignore                       # Exclusion rules for compiled artifacts & IDE metadata
├── Diagrama.pdf                     # Part II UML diagram & design rationale document (PDF)
├── LICENSE                          # Project MIT License
└── README.md                        # Complete System Documentation
```

---

## Academic Context & Attribution

- **Core Implementation & Architectural Design:** Developed collaboratively by **Luís Pinto** and **two teammates** as a 3-member engineering team.
- **Academic Origin & Timeline:** Developed in 2026 for the **Object-Oriented Development** (_Desenvolvimento Centrado em Objetos_) course at the **Faculty of Sciences, University of Lisbon (FCUL)**.
- **Base Specification & Assessment:** Foundational UML class diagrams, skeleton interfaces, and SWT UI were provided by the course professor. Following code delivery and the UML architectural extension report, competency was individually assessed via a **written technical exam (80% weight)**.

### Academic Integrity Notice & Intellectual Property

- **Notice on Academic Integrity & IP:** This repository is published purely for portfolio preservation, technical demonstration, and educational purposes.
    - **For Current Students:** While the project license legally permits viewing and learning from this codebase, copying, modifying, or submitting any part of this code for official university coursework strictly violates the Academic Integrity Regulations of the Faculty of Sciences of the University of Lisbon (FCUL) and constitutes academic dishonesty/plagiarism.

**Disclaimer:** The authors hold no responsibility for any misuse or academic misconduct committed by third parties.
