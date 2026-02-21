# Robot Firefighters Simulation

A Java simulation of an autonomous firefighter robot team. Robots navigate a grid map, find shortest paths to fires, extinguish them, and refill their water tanks. All are coordinated by a fire chief that dispatches orders based on a defined strategy.

>The entire codebase is written in French.

## Screenshots

| Map overview | Robots in action |
|---|---|
| ![Map](screenshots/map.png) | ![Robots](screenshots/robots_action.png) |

## How it works

The simulation runs on a discrete-event engine. Each action (movement, dump, refill) is scheduled as a timestamped event. On every simulation step, all events up to the current date are executed and the display is refreshed.

The fire chief monitors which robots are free and assigns them to active fires. When a robot runs out of water, it autonomously heads to the nearest water source to refill before taking new assignments.

Pathfinding uses Dijkstra's algorithm, accounting for each robot's terrain constraints and speed variations (e.g. tracked robots slow down in forests, wheeled robots can't cross rocks).


## Robot types

| Robot | Max speed | Terrain | Refill |
|---|---|---|---|
| Drone | 150 km/h | Anywhere | Must land on a water tile |
| Wheeled | 80 km/h | Free terrain & habitat only | Adjacent to water |
| Tracked | 80 km/h (−50% in forest) | No water or rock | Adjacent to water |
| Legged | 30 km/h (10 on rock) | No water | Never (infinite tank) |

## Build & run

```bash
# compile everything
make all

# clean compiled files
make clean
```

## All available targets

| Target | Description |
|---|---|
| `make exeDefault` | Full simulation with fire chief strategy |
| `make exeCustom MAP=<n>` | Same, with a custom map  (filename only with .map extension)|
| `make exeDijkstra` | Pathfinding test on `carteSujet.map` |
| `make exeLecture` | Reads and displays a map, no simulation |
| `make exeInvader` | Graphical demo (provided by teachers) |

---

## Project structure

```
.
├── assets/                   # images for rendering (terrain, fires, robots)
├── cartes/                   # map files (.map)
├── lib/                      # GUI library (provided by teachers)
├── src/
│   ├── donnees/
│   │   ├── carte/            # map grid, tiles, terrain types, directions
│   │   ├── incendie/         # fire entities
│   │   └── robots/           # abstract robot hierarchy + all 4 robot types
│   ├── evenements/           # all discrete events (move, extinguish, refill, strategy...)
│   ├── parcours/             # Dijkstra pathfinding + path/tile data structures
│   ├── simulation/           # event loop, fire chief strategy, simulation data
│   ├── io/                   # .map file parser
│   └── tests/                # test entry points
├── Makefile
└── problem-statement.pdf     # project specifications (in French)
```

## Map format

Maps are plain text files. Lines starting with `#` are comments and blank lines are ignored.

```
8 8 10000           # rows  columns  tile_size(m)
TERRAIN_LIBRE
EAU
...
# Fires
6
7 0 50000           # row  col  water_needed(L)
...
# Robots
3
3 3 DRONE 150       # row  col  type  [optional_speed]
6 5 ROUES
4 7 PATTES
```

## Authors

- Sami Benarous
- Jérémie Villepreux
