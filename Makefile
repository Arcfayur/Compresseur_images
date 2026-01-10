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
${BUILD_PATH}MainConvertisseur.class : src/MainConvertisseur.java ${BUILD_PATH}FenetreConvertisseur.class 
	${JC} ${JCFLAGS} src/MainConvertisseur.java
	@echo "Fichiers compilés."
	@echo "Pour lancer le convertisseur :"
	@echo "    - make convert                               (créer l'archive .jar du convertisseur)"
	@echo "    - java -jar ConvertisseurPIF.jar             (exécuter l'archive .jar du convertisseur)"
	@echo "    - java -jar ConvertisseurPIF.jar <fichier>   (exécuter l'archive .jar du convertisseur avec un fichier passé en argument)"
	@echo ""
	@echo "Pour lancer le visualisateur :" 
	@echo "    - make visualize                              (créer l'archive .jar du visualisateur)"
	@echo "    - java -jar VisualisateurPIF.jar              (exécuter l'archive .jar du visualisateur)"
	@echo "    - java -jar VisualisateurPIF.jar <fichier>    (exécuter l'archive .jar du visualisateur avec un fichier passé en argument)"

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

${BUILD_PATH}CreateurFichierPIF.class : src/CreateurFichierPIF.java ${BUILD_PATH}TableDeCodesCanonique.class
	${JC} ${JCFLAGS} src/CreateurFichierPIF.java

${BUILD_PATH}FenetreConvertisseur.class ControleurBoutonCompresser.class : src/FenetreConvertisseur.java src/ControleurBoutonCompresser.java ${BUILD_PATH}FilesDePriorite.class ${BUILD_PATH}ArbreDeHuffman.class ${BUILD_PATH}TableDeCodes.class ${BUILD_PATH}TableDeCodesCanonique.class
	${JC} ${JCFLAGS} src/FenetreConvertisseur.java src/ControleurBoutonCompresser.java

### REGLES OPTIONNELLES ###
convert: ${BUILD_PATH}MainConvertisseur.class
	echo "Main-Class: fr.iutfbleau.PIF.MainConvertisseur" > MANIFEST.MF
	jar cvfm ConvertisseurPIF.jar MANIFEST.MF -C build .
	rm MANIFEST.MF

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

### BUTS FACTICES ###
.PHONY : convert cleanjar clean mrproper javadoc cleanjavadoc
