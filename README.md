# Analysis V-SUMM

This repository contains the foundational artifact of the Analysis V-SUM approach: the metamodels of a set of safety and requirements analyses, and the Vitruvius consistency-preservation rules that keep them consistent with each other and with architecture models. It follows the structure of the Methodologist Template (Ecore models in `model`, Reactions in `consistency*`) and builds on its own, without the template's example `viewtype` and `vsum` modules.

Only metamodels and rules are shared here. Case studies, view definitions and tooling built on top of them are not part of this repository.

## Contents

| Module | Content |
|---|---|
| `model` | Ecore metamodels and genmodels (see below), plus `FtaDedup`, a small helper the FTA rules use to avoid duplicate events per component |
| `consistency` | Rules between the architecture models (SysML, ROS) and the analysis models (RAAML-based), in both directions |
| `consistency-interanalysis` | Rules that propagate information between analyses (HARA, STPA, FMEA, FTA, requirements, GSN) |
| `consistency-compute` | Rules that recompute derived values when inputs change |

### Metamodels

| Metamodel | Purpose |
|---|---|
| `sysml`, `rosmetamodel` | Architecture views of the system (SysML structure, ROS nodes and topics) |
| `raaml`, `core`, `library` | RAAML-based common concepts and shared library elements |
| `hara`, `stpa`, `fmea`, `fta` | Hazard analysis and risk assessment, system-theoretic process analysis, failure mode and effects analysis, fault tree analysis |
| `req` | Safety requirements with ASIL attributes |
| `gsn` | Goal Structuring Notation for assurance arguments |

### Rule groups

- **Architecture and analyses** (`consistency`): `sysml2raaml*`, `ros2raaml*`, `raaml2sysml`, `raaml_*2sysml`, `raaml_*2ros`, `sysml2ros`, `ros2sysml`.
- **Between analyses** (`consistency-interanalysis`): for example HARA hazard to STPA hazard and FTA event, STPA unsafe control action to FMEA item, FTA event and requirement, FMEA failure mode to FTA basic event, and the links from each analysis to GSN goals and evidence.
- **Derived values** (`consistency-compute`): FMEA risk priority number (severity, occurrence, detection), FTA gate recalculation, ASIL inheritance along the requirement derivation chain, FTA top-event probability to requirement status, and FMEA to HARA ASIL reassessment.

## Build

Requirements: JDK 17 or newer and Maven (the included Maven wrapper can be used).

From the repository root:

```bash
./mvnw clean install
```

If the `model` module is rebuilt after changes, disable incremental compilation, otherwise the rule modules may fail with unresolved references:

```bash
./mvnw clean install -Dmaven.compiler.useIncrementalCompilation=false
```

The build generates the EMF model code and the Reactions Java sources; these generated files are git-ignored.

## Notes

- Editing a `.reactions` file requires re-installing the module that contains it before dependent modules see the change.
- `root` is a keyword in the Reactions language and cannot be used as an identifier.
