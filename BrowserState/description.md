# Browser State

## Problem Overview

You need to simulate a web browser that can have multiple tabs open. Every tab maintains its own browsing history, and a sequence of commands changes the browser's state.

The goal is to process the commands in order while correctly maintaining the tabs, their histories, and the currently active tab.

## How Browser History Works

Each tab has a list of visited pages and a pointer to the page currently being viewed.

For example:

```text
Google -> YouTube -> Wikipedia
```

If the current page is `YouTube`:

- `BACK 1` moves to `Google`.
- `FORWARD 1` moves to `YouTube`.
- If you go back to `Google` and then visit a new page, the old forward history (`YouTube` and `Wikipedia`) is removed.

This is how the back and forward buttons work in a normal browser.

## Commands

| Command | Meaning |
|---|---|
| `VISIT X` | Visit page `X` in the current tab. |
| `BACK K` | Move back by up to `K` pages in the current tab's history. |
| `FORWARD K` | Move forward by up to `K` pages in the current tab's history. |
| `NEW X` | Open a new tab and visit page `X` in it. |
| `SWITCH T` | Switch to tab `T`. |
| `CLOSE` | Close the current tab. |
| `RESTORE` | Restore a previously closed tab. |

Each tab has an independent history. Switching tabs does not mix their visited pages.

## Important Points

1. **Separate history for every tab:** Back and forward operations affect only the active tab.
2. **Forward history is cleared after a new visit:** If you go back and then visit another page, the old forward pages are discarded.
3. **Tab switching:** `SWITCH T` changes the active tab.
4. **Tab IDs are unique:** Tab identifiers are not reused after a tab is closed. Do not assume a tab's ID is its current position in a list of open tabs.
5. **Closed tabs:** Closing and restoring tabs must be handled separately from normal page navigation.

## What You Need to Track

While processing the commands, maintain:

- All currently open tabs.
- The unique ID of each tab.
- The browsing history of each tab.
- The current position in each tab's history.
- The currently active tab.
- The tabs that have been closed and may be restored.

After processing all commands, print the final browser state in the format required by the problem statement.

## Simple Intuition

Think of every tab as having its own small browsing history. The browser keeps track of which tab is active and which tabs have been closed. Each command updates this information.

The main challenge is to simulate the commands in the correct order without mixing up tab histories or losing tab IDs.
