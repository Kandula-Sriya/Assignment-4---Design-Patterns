# Design Patterns Assignment

**Author:** Sriya Kandula **Version:** 1.0

Java implementations of the five design patterns from the lecture, each with JUnit tests. Class names follow the lecture examples. Every class has Javadoc covering its author and version, each attribute and why it exists, and each method's purpose, parameters and return value.

| Pattern | Type | Package | Main classes | Demo | JUnit test classes |
|---|---|---|---|---|---|
| Singleton | Creational | `designpatterns.singleton` | `SingleObject` | `SingletonPatternDemo` | `SingleObjectTest` |
| Façade | Structural | `designpatterns.facade` | `Shape`, `Circle`, `Rectangle`, `Square`, `ShapeMakerFacade` | `FacadePatternDemo` | `ShapeMakerFacadeTest` |
| Factory | Creational | `designpatterns.factory` | `Shape`, `Circle`, `Rectangle`, `Square`, `ShapeFactory` | `FactoryPatternDemo` | `ShapeFactoryTest` |
| State | Behavioral | `designpatterns.state` | `State`, `StartState`, `StopState`, `Context` | `StatePatternDemo` | `ContextTest`, `StartStateTest`, `StopStateTest` |
| Filter | Structural | `designpatterns.filter` | `Person`, `Criteria`, `CriteriaMale`, `CriteriaFemale`, `CriteriaSingle`, `AndCriteria`, `OrCriteria` | `CriteriaPatternDemo` | `CriteriaMaleTest`, `CriteriaFemaleTest`, `CriteriaSingleTest`, `AndCriteriaTest`, `OrCriteriaTest` |

Test classes and methods follow the lecture convention: one test class per class (`<ClassName>Test`) and one test method per method (`test<MethodName>`), each with positive (`assertEquals`) and negative (`assertNotEquals`) test cases.

**All 52 JUnit test methods pass** (17 for Part I, 35 for Part II).

## What the tests check

- **Singleton:** `testGetInstance` checks that `getInstance()` always returns the same object and that the constructor is private, so only a single object can ever be created. `testShowMessage` checks the message "Hello Singleton Class!".
- **Façade:** `testDrawCircle`, `testDrawRectangle` and `testDrawSquare` check that each `ShapeMakerFacade` method returns the right shape's `draw()` result ("Circle::draw()" and so on) and not another shape's.
- **Factory:** `testGetShape` checks that "Circle", "SqUAre" and "RECTANGLE" give the matching class (case-insensitive), that a circle request is not a square, and that unknown or null types give `null`.
- **State:** `testSetState`/`testGetState` (Context), and `testDoAction`/`testToString` for `StartState` and `StopState`, check that each state moves the context into itself.
- **Filter:** `testMeetCriteria` for each criteria checks male, female and single filtering, single AND male, single OR female (no duplicates), and that the original list is not changed.

## Part II (bonus): Moon Rover redesigned with the State pattern

Package `designpatterns.moonrover`. It is based on the course's sample Moon Rover implementation.

**Before:** `Rover` used `switch`/`if` on state-name Strings ("At Rest", "Move Forward", "Move Backward"), and each moving state kept its sub-state ("Accelerate", "Constant Speed", "Decelerate") in a String field that it changed with more `if` statements.

**After:** every situation is its own state class, and `Rover` (the Context) only delegates each pedal action to its current state.

| Class | Role |
|---|---|
| `RoverState` | State interface: `pressRightPedal`, `pressRightPedalForTime`, `pressLeftPedal`, `pressLeftPedalForTime`. Default methods reject the action, so each state overrides only what it allows. |
| `Rover` | Context: holds the current state, `setState`/`getState`, and delegates every action. |
| `AtRest` | Right pedal ×1 → Forward Accelerate. Left pedal held 5 s → Backward Accelerate. |
| `ForwardAccelerate` | Right ×2 → Forward Decelerate. Right held 5 s → Forward Constant Speed. |
| `ForwardConstantSpeed` | Right held 3 s → Forward Decelerate. Right held 5 s → Forward Accelerate. |
| `ForwardDecelerate` | Right ×2 → Forward Accelerate. Right ×3 → At Rest. Right held 3 s → Forward Constant Speed. |
| `BackwardAccelerate` | Left ×2 → Backward Decelerate. Left held 3 s → Backward Constant Speed. |
| `BackwardConstantSpeed` | Left ×1 → Backward Decelerate. Left held 3 s → Backward Accelerate. |
| `BackwardDecelerate` | Left ×1 → Backward Constant Speed. Left ×2 → Backward Accelerate. Left ×3 → At Rest. |
| `MoonRoverDemo` | Drives the rover through the same sequence as the original main method. |

All other actions are rejected with an error, and the state does not change.

**Tests:** `RoverTest` and one test class per state (`AtRestTest`, `ForwardAccelerateTest`, …). Each class has `testPressRightPedal`, `testPressRightPedalForTime`, `testPressLeftPedal` and `testPressLeftPedalForTime`. They check every valid transition (positive) and that invalid actions are rejected without changing the state (negative).

The sample also had a bug: the At Rest error message said "Right Pedal" for the 5-second left-pedal action. This version fixes it.

## Screenshots

| | |
|---|---|
| JUnit: all tests passed (NetBeans Test Results) | [screenshots/01-junit-all-tests-passed.png](screenshots/01-junit-all-tests-passed.png) |
| Part II: Moon Rover JUnit tests (RoverTest, AtRestTest, ForwardDecelerateTest expanded) | [screenshots/05-moonrover-junit-tests.png](screenshots/05-moonrover-junit-tests.png) |
| Moon Rover demo and all other sample runs | [`sample-runs/`](sample-runs) |
| Factory demo run | [screenshots/04-factory-demo-run.png](screenshots/04-factory-demo-run.png) |

The text output of every demo and of the full JUnit run is in [`sample-runs/`](sample-runs).

## How to run

Open the folder in **NetBeans** (File → Open Project). Then:
- **Tests:** Run → Test Project (Alt+F6). Maven downloads JUnit 4.13.2 automatically.
- **Demos:** select a `...PatternDemo.java` file → Run → Run File (Shift+F6).

Java 17, Maven, JUnit 4.13.2.
