### VARIABLES ###
JC = javac

ifeq ($(OS),Windows_NT)
	SEP = ;
else
	SEP = :
endif

JCFLAGS = -encoding UTF-8 -implicit:none -d build -cp "build" -sourcepath "src"
JVM = java

JVMFLAGS = -cp "build"


PACKAGE_NAME = fr.iutfbleau.PIF.
BUILD_PATH = build/fr/iutfbleau/PIF/

### REGLES ESSENTIELLES ###

${BUILD_PATH}MainConvertisseur.class : src/MainConvertisseur.java ${BUILD_PATH}FenetreConvertisseur.class ${BUILD_PATH}MainVisualisateur.class
	${JC} ${JCFLAGS} src/MainConvertisseur.java
	@echo "Fichiers compilés."
	@echo "Pour lancer le convertisseur :"
	@echo "    - make convert (compilation du jar)" 
	@echo "    - java -jar ConvertisseurPIF.jar / make runconvert"
	@echo "    - java -jar ConvertisseurPIF.jar <fichier>"
	@echo "    - java -jar ConvertisseurPIF.jar <fichier> <sortie>"
	@echo ""
	@echo "Pour lancer le visualisateur :" 
	@echo "    - make visualize (compilation du jar)"
	@echo "    - java -jar VisualisateurPIF.jar / make runvisualize"
	@echo "    - java -jar VisualisateurPIF.jar <fichier.pif>"
	@echo "(Vous pouvez aussi utiliser make all pour créer les 2 archives .jar en une seule commande)"

${BUILD_PATH}TableDeFrequences.class : src/TableDeFrequences.java
	${JC} ${JCFLAGS} src/TableDeFrequences.java

${BUILD_PATH}FilesDePriorite.class : src/FilesDePriorite.java ${BUILD_PATH}TableDeFrequences.class ${BUILD_PATH}Noeud.class
	${JC} ${JCFLAGS} src/FilesDePriorite.java

${BUILD_PATH}Noeud.class : src/Noeud.java
	${JC} ${JCFLAGS} src/Noeud.java

${BUILD_PATH}ArbreDeHuffman.class : src/ArbreDeHuffman.java ${BUILD_PATH}FilesDePriorite.class
	${JC} ${JCFLAGS} src/ArbreDeHuffman.java

${BUILD_PATH}TableDeCodes.class : src/TableDeCodes.java ${BUILD_PATH}ArbreDeHuffman.class ${BUILD_PATH}Noeud.class
	${JC} ${JCFLAGS} src/TableDeCodes.java

${BUILD_PATH}TableDeCodesCanonique.class : src/TableDeCodesCanonique.java ${BUILD_PATH}TableDeCodes.class ${BUILD_PATH}EntreeDeTableCanonique.class
	${JC} ${JCFLAGS} src/TableDeCodesCanonique.java

${BUILD_PATH}EntreeDeTableCanonique.class : src/EntreeDeTableCanonique.java
	${JC} ${JCFLAGS} src/EntreeDeTableCanonique.java	

${BUILD_PATH}FenetreConvertisseur.class ControleurBoutonCompresser.class CreateurFichierPIF.class : src/FenetreConvertisseur.java src/ControleurBoutonCompresser.java src/CreateurFichierPIF.java ${BUILD_PATH}FilesDePriorite.class ${BUILD_PATH}ArbreDeHuffman.class ${BUILD_PATH}TableDeCodes.class ${BUILD_PATH}TableDeCodesCanonique.class
	${JC} ${JCFLAGS} src/FenetreConvertisseur.java src/ControleurBoutonCompresser.java src/CreateurFichierPIF.java


${BUILD_PATH}MainVisualisateur.class : src/MainVisualisateur.java ${BUILD_PATH}LecteurFichierPIF.class ${BUILD_PATH}FenetreVisualisateur.class
	${JC} ${JCFLAGS} src/MainVisualisateur.java

${BUILD_PATH}LecteurFichierPIF.class : src/LecteurFichierPIF.java ${BUILD_PATH}EntreeDeTableCanonique.class
	${JC} ${JCFLAGS} src/LecteurFichierPIF.java

${BUILD_PATH}FenetreVisualisateur.class : src/FenetreVisualisateur.java ${BUILD_PATH}JImagePIF.class ${BUILD_PATH}ControleurFenetreVisualisateur.class
	${JC} ${JCFLAGS} src/FenetreVisualisateur.java

${BUILD_PATH}ControleurFenetreVisualisateur.class : src/ControleurFenetreVisualisateur.java ${BUILD_PATH}JImagePIF.class
	${JC} ${JCFLAGS} src/ControleurFenetreVisualisateur.java

${BUILD_PATH}JImagePIF.class : src/JImagePIF.java
	${JC} ${JCFLAGS} src/JImagePIF.java


### REGLES OPTIONNELLES ###
convert: ${BUILD_PATH}MainConvertisseur.class
	echo "Main-Class: fr.iutfbleau.PIF.MainConvertisseur" > MANIFEST.MF
	jar cvfm ConvertisseurPIF.jar MANIFEST.MF -C build .
	rm MANIFEST.MF

visualize : ${BUILD_PATH}MainVisualisateur.class
	echo "Main-Class: fr.iutfbleau.PIF.MainVisualisateur" > MANIFEST.MF
	jar cvfm VisualisateurPIF.jar MANIFEST.MF -C build .
	rm MANIFEST.MF

all : convert visualize

clean :
	-rm -r build/fr/iutfbleau/PIF/*.class

cleanjar:
	-rm *.jar

mrproper : clean
	-rm -r build/fr/iutfbleau/PIF/Main*.class

javadoc :
	mkdir javadoc
	javadoc -d javadoc/ src/*

cleanjavadoc :
	rm -r javadoc

cleanall : clean cleanjar cleanjavadoc

runconvert: convert
	java -jar ConvertisseurPIF.jar

runvisualize: visualize
	java -jar VisualisateurPIF.jar

### BUTS FACTICES ###
.PHONY : convert visualize runconvert runvisualize all cleanjar clean cleanall mrproper javadoc cleanjavadoc
