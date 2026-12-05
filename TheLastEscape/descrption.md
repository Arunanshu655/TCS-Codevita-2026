# The Last Escape

## Problem Overview

You are given a network of underground chambers connected by tunnels. Each chamber has a construction cost, and some tunnels already exist between the chambers.

Your task is to make the entire network safe by constructing additional tunnels so that the network remains connected even if any single tunnel is removed.

In graph theory, this means the final network must be **2-edge-connected** — there should be no bridge in the network.

## Understanding the Network

The underground structure can be represented as an undirected graph:

- Each chamber represents a vertex.
- Each existing tunnel represents an edge.
- Each chamber has an associated construction cost.

A tunnel is called a **bridge** if removing it disconnects the network.

For example:

```text
1 ---- 2 ---- 3
```

Every tunnel in this network is a bridge because removing any one of them disconnects the chambers.

However:

```text
1 ---- 2
 \    /
   3
```

This network has no bridges because every chamber can still be reached through an alternative route if one tunnel is removed.

## Constructing Additional Tunnels

You can construct new tunnels between chambers to eliminate bridges.

The cost of constructing a tunnel depends on the construction costs of its two endpoint chambers.

If a new tunnel connects chamber `u` and chamber `v`, its cost is:

```text
cost[u] + cost[v]
```

The objective is to minimize the total construction cost while making the entire network connected and free of bridges.

## Understanding Connected Components

A useful way to approach this problem is to first identify all bridges in the original graph.

After removing the bridges conceptually, the remaining graph breaks into components.

Each component can be treated as a single node in a new graph, called the **bridge tree**.

The bridges between the original components become edges in this new graph.

This helps us understand how the network is connected and which components need additional tunnels.

## Important Graph Concepts

### 1. Bridge

An edge whose removal increases the number of connected components in a graph.

### 2. Bridge Tree

A compressed representation of the original graph where every 2-edge-connected component becomes one node, and every bridge becomes an edge between those nodes.

### 3. Leaf Node

A node with degree 1 in the bridge tree.

Leaf components are important because they represent the ends of the network that need additional connections.

### 4. 2-Edge-Connected Graph

A connected graph in which removing any single edge does not disconnect the graph.

## Important Points

1. **Undirected graph:** Tunnels allow movement in both directions.
2. **Construction cost:** The cost of a new tunnel is the sum of the costs of its endpoint chambers.
3. **Bridge detection:** Every existing bridge must be handled.
4. **Component formation:** Removing bridges helps identify the 2-edge-connected components.
5. **Bridge tree:** The compressed graph makes it easier to determine the required connections.
6. **Minimum cost:** The goal is to achieve a connected, bridge-free network at minimum total cost.
7. **Disconnected networks:** The initial network may contain multiple connected components, which must also be considered.

## What You Need to Track

During the solution, maintain:

- The number of chambers and existing tunnels.
- The construction cost of every chamber.
- The adjacency list of the graph.
- Discovery time and low-link values for bridge detection.
- The list of identified bridges.
- The component ID of every chamber after removing bridges.
- The minimum chamber cost in each component.
- The degree of every node in the bridge tree.

## Simple Intuition

Think of the problem as repairing an underground tunnel system.

Some tunnels are critical because their removal can isolate entire sections of the network. Simply adding one tunnel between two chambers may not be enough.

The key is to identify the vulnerable connections first, compress the graph into 2-edge-connected components, and then determine the cheapest way to connect the network so that no single tunnel failure can disconnect it.

The main challenge is combining **DFS, bridge detection, graph compression, and greedy cost calculation** to obtain the minimum construction cost.
