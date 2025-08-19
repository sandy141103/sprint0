#!/bin/bash

file="FrontController"
source="/Users/admin/Documents/GitHub/FRAMEWORK/TEST/WEB-INF/lib/"
package="classes/mvc/"

# Compilation des fichiers Java
javac -d . java/*.java

# Création du répertoire pour le jar
mkdir -p jar

# Création du jar
jar -cvf jar/"$file".jar "$package"*.class

echo "Le fichier $file.jar a été créé dans le répertoire jar."
