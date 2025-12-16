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
${BUILD_PATH}Main.class : src/Main.java ${BUILD_PATH}FilesDePriorite.class ${BUILD_PATH}ArbreDeHuffman.class ${BUILD_PATH}TableDeCodes.class ${BUILD_PATH}TableDeCodesCanonique.class
	${JC} ${JCFLAGS} src/Main.java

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


### REGLES OPTIONNELLES ###
run : ${BUILD_PATH}Main.class
	${JVM} ${JVMFLAGS} ${PACKAGE_NAME}Main res/image.bin

clean :
	-rm -r build/fr/iutfbleau/PIF/*.class

mrproper : clean
	-rm -r build/fr/iutfbleau/PIF/Main.class

javadoc :
	mkdir javadoc
	javadoc -d javadoc/ src/*

cleanjavadoc :
	rm -r javadoc

### BUTS FACTICES ###
.PHONY : run clean mrproper javadoc cleanjavadoc
