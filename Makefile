# Variables
JAVAC = javac
JAVA = java
SRC_DIR = src
BIN_DIR = bin
LIB_DIR = lib
LIBS = $(LIB_DIR)/gui.jar
CLASSPATH = $(BIN_DIR):$(LIBS)
DEFAULT_MAP = cartes/carteSujet.map

# Liste des tests nécessitant la bibliothèque GUI
TEST_GUI = TestDijkstra TestInvader Main

# Compilation de toutes les classes
all: $(TEST_GUI)

# Compilation générique
$(TEST_GUI):
	$(JAVAC) -d $(BIN_DIR) -classpath $(LIBS) -sourcepath $(SRC_DIR) $(SRC_DIR)/tests/$@.java

# Commande pour TestStrategieElementaire
exeDefault:
	$(JAVA) -classpath $(CLASSPATH) tests.Main

exeCustom:
	@echo "Usage: make exeCustom MAP=<nom_carte>"
	$(JAVA) -classpath $(CLASSPATH) tests.Main $(MAP)

# Commandes pour d'autres tests
exeDijkstra:
	$(JAVA) -classpath $(CLASSPATH) tests.TestDijkstra

exeInvader:
	$(JAVA) -classpath $(CLASSPATH) tests.TestInvader

# Nettoyage
clean:
	rm -rf $(BIN_DIR)/*
