# Simple Text Echo App

A take-home assignment implementing a text input screen that echoes the submitted text back to the user.

## What the app does

- User types text into a field and taps Submit
- The submitted text is displayed above the input field
- The Submit button is disabled when the input is empty
- Submitted text survives screen rotation

## Architecture

**MVVM** with unidirectional data flow:

- `MainActivity` — sets up the Compose content, no business logic
- `TextEchoScreen` — stateless composable, receives state and callbacks as parameters
- `TextEchoViewModel` — holds state as `StateFlow`, exposes a single `onSubmit(text)` function

State is hoisted to `TextEchoScreen` and passed down to the stateless `TextEchoContent` composable, keeping it easy to test and preview.

## Key decisions

**`viewModel()`** - Using the Compose lifecycle `viewModel()` delegate ensures the ViewModel is retained across configuration changes (e.g. screen rotation). `remember` would recreate it on every rotation, losing state.

**`collectAsStateWithLifecycle()`** - Collects the `StateFlow` in a lifecycle-aware way — pauses collection when the app is in the background, which avoids unnecessary work.

**Stateless `TextEchoContent`** - The inner composable takes plain values and lambdas, with no dependency on the ViewModel. This makes it independently previewable and testable.

## Testing

Unit tests cover `TextEchoViewModel`:

- Initial state is empty
- Submitting text updates the state
- Only the last submitted value is kept
- Submitting an empty string clears the state
- State is preserved after screen rotation (ViewModel instance is reused by the framework)

`kotlinx-coroutines-test` and `mockk` are included in the test dependencies, ready for when the repository is integrated and async behaviour needs to be tested.