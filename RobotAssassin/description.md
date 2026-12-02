# Robot Assassin

## Problem Overview

You are given a grid-based battlefield containing multiple robots. Each robot has its own starting position, direction, movement instructions, and strength.

Your task is to simulate the movement of all robots according to their instructions while handling obstacles, lasers, checkpoints, and robot destruction.

At the end, you need to determine the remaining strength of each robot.

## Understanding Robot Movement

Each robot follows a sequence of movement commands.

The main commands are:

| Command | Meaning |
|---|---|
| `F` | Move one cell forward in the current direction. |
| `L` | Turn left and attempt to move one cell forward. |
| `R` | Turn right and attempt to move one cell forward. |

For example, if a robot is facing East:

- `F` moves it one cell to the East.
- `L` changes its direction to North and attempts to move.
- `R` changes its direction to South and attempts to move.

If a robot tries to move into a blocked cell or outside the grid, it stays in its current position. However, its direction change is still applied.

## Robot Execution

Robots execute their movement instructions in the order specified by the problem.

After a movement, the robot may encounter special cells or objects that affect its state.

### Lasers

Lasers can destroy robots when they are triggered. A destroyed robot may be eliminated permanently or revived, depending on whether it has previously reached a checkpoint.

### Checkpoints

Checkpoints provide two important benefits:

- The robot gains 10 strength points.
- Its current state is saved as a revival point.

The saved state includes its position, direction, and strength.

### Revival

When a robot is destroyed:

- If it has reached a checkpoint, it is revived at its most recently saved checkpoint state.
- If it has never reached a checkpoint, it is eliminated.

A revived robot continues with the remaining instructions according to the problem's simulation rules.

## Important Points

1. **Direction matters:** Every robot maintains its own current direction.
2. **Turning and moving:** `L` and `R` both change direction and attempt a forward movement.
3. **Blocked movement:** A robot cannot move through obstacles or outside the grid, but its turn is still applied.
4. **Checkpoint bonus:** Reaching a checkpoint increases the robot's strength by 10.
5. **Saved state:** A checkpoint stores the robot's position, direction, and strength for revival.
6. **Destruction:** Robots without a saved checkpoint are eliminated when destroyed.
7. **Independent robots:** Each robot maintains its own movement sequence and state.

## What You Need to Track

During the simulation, maintain the following information for every robot:

- Robot name or ID.
- Current row and column.
- Current direction.
- Movement instruction sequence.
- Current strength.
- Whether it has reached a checkpoint.
- Its most recently saved checkpoint state.
- Whether it is still active or has been eliminated.

You also need to keep track of the battlefield grid, including obstacles, lasers, and checkpoints.

## Final Output

After all movement instructions have been processed, print the remaining robots and their final strength values.

The output is ordered lexicographically by robot name.

## Simple Intuition

Think of this problem as controlling several robots inside a maze.

Each robot follows its own instructions, turns when required, and interacts with objects on the battlefield. Some cells can increase its strength, while others can destroy it.

The interesting part is handling all these events in the correct order, especially when a robot is destroyed and needs to return to its previously saved checkpoint.

The main challenge is to simulate the entire battlefield accurately while maintaining the individual state of every robot.
