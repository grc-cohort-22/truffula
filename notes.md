# Truffula Notes
As part of Wave 0, please fill out notes for each of the below files. They are in the order I recommend you go through them. A few bullet points for each file is enough. You don't need to have a perfect understanding of everything, but you should work to gain an idea of how the project is structured and what you'll need to implement. Note that there are programming techniques used here that we have not covered in class! You will need to do some light research around things like enums and and `java.io.File`.

PLEASE MAKE FREQUENT COMMITS AS YOU FILL OUT THIS FILE.

## App.java
* The main method of the code that everything will pass through
* Simply responsible for running the application.

## ConsoleColor.java

* It is an enum so we represent different colors.
* uses ascii values to set the colors.
* passes the code into the console and returns .
* Has reset to return text to default color

## ColorPrinter.java / ColorPrinterTest.java

* Class to print text in specific color
* print(String message, boolean reset)
    * Has the message
    * optional reset on the color
* Test with and without rest

## TruffulaOptions.java / TruffulaOptionsTest.java

* Stores the configurations for the program.
* Store options 
    * hidden files
    * colored output
    * output behavior
* Test if root directory is set up correctly

## TruffulaPrinter.java / TruffulaPrinterTest.java

* Responsible for printing tree structures.
* Uses ColorPrinter for colored text
* Early waves print the tree, later waves will organize alphabetically 
* Test formatting
* Test oporating system
* Test hidden files
* Test if we have a file in case

## AlphabeticalFileSorter.java

* Sorts files alphabetically.
* In wave 6 tells us it uses 'java.io'.
* Reads files from directory.