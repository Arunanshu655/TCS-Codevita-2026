# Broken Clock

## Problem Overview

You are given a digital clock that uses seven-segment displays to show time in `HH:MM` format.

However, the clock is faulty. Some display segments do not work correctly, and the clock can switch between different operating modes.

Your task is to simulate the clock's behaviour, handle faulty segments and mode changes, and determine the final displayed time along with the total number of segment substitutions required.

## Understanding Seven-Segment Displays

A seven-segment display consists of seven individual segments arranged to represent digits from 0 to 9.

Each digit is formed by turning specific segments ON or OFF.

When some segments become faulty, the clock may not display the intended digit correctly. The problem involves handling these faulty segments according to the given substitution rules.

## Clock Operating Modes

The clock operates in three different modes:

### 1. Normal Mode

- The clock displays time in its normal operating state.
- The regular seven-segment digit representation is used.
- Faulty segments are handled according to the substitution rules.

### 2. Alternate Mode

- The clock switches to an alternate display configuration.
- The segment representation or substitution behaviour changes according to the alternate mapping.
- The displayed time must be interpreted using the active mode.

### 3. Recovery Mode

- The clock enters recovery mode when the specified failure conditions occur.
- It attempts to restore a valid display state using the recovery rules.
- The clock continues operating according to the recovery behaviour defined in the problem.

## Faulty Segments and Substitution

Some segments are identified as faulty through the input.

When a faulty segment affects a digit:

- The clock must apply the permitted substitution.
- The substitution count must be maintained.
- The resulting digit must follow the mapping rules of the current operating mode.

The goal is to calculate the total number of substitutions performed throughout the simulation.

## Mode Changes and Special Conditions

The clock does not necessarily remain in one mode throughout its execution.

Mode transitions depend on the conditions described in the problem:

- The clock periodically changes its operating mode.
- Repeated display values can trigger special handling.
- Certain time intervals can activate recovery behaviour.
- The clock must maintain the correct state while processing these transitions.

It is important to process these events in the correct order because a mode change can affect how subsequent digits are displayed.

## Important Points

1. **Seven-segment representation:** Every digit is represented using a combination of seven segments.
2. **Faulty segments:** Some segments cannot function normally and require substitution.
3. **Different modes:** Normal, Alternate, and Recovery modes may use different display mappings.
4. **Substitution count:** Every required substitution contributes to the final count.
5. **Mode transitions:** The active mode can change during the simulation.
6. **Repeated displays:** Repeated time displays must be handled according to the special rules.
7. **Final clock state:** Both the total substitutions and final displayed time are important.

## What You Need to Track

During the simulation, maintain:

- Current clock time (`HH:MM`).
- The seven-segment representation of each digit.
- The faulty segment information.
- The currently active operating mode.
- The total number of substitutions.
- The number of repeated displays or relevant failure events.
- The conditions required to enter recovery mode.

## Final Output

After processing the clock's operations, output:

1. The total number of segment substitutions.
2. The final displayed time in `HH:MM` format.

## Simple Intuition

Think of this problem as repairing and operating a digital clock that has malfunctioning display segments.

The clock continues to run, but some segments do not behave correctly. Depending on the current operating mode, the clock applies different rules to correct its display.

The main challenge is to simulate the clock carefully, keep track of faulty segments, count every substitution, and handle mode transitions without losing the correct time state.
