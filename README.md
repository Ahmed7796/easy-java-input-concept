# Easy Java Input Concept

## Are you tired of initializing Java Scanners for each input you use? Well, so am I.
This simple concept's main purpose is to shed some insight on how Java Scanners can be verbose, but that doesn't have to be the case with you.
The main concept of Java is Object Oriented Development, allowing you to structure data into classes with their own properties and methods.
The concept here is basically creating a customized Java class that has methods for reading input of each datatype, whether it's an integer, a floating decimal point value, or even a String.
All that is required of you is to understand how Java Scanners parse certain datatypes.

## Sample Output (On NetBeans CLI)
<img width="1604" height="478" alt="noname" src="https://github.com/user-attachments/assets/2ae51aa3-375d-4d71-8201-652a8b9e36d0" />

## Java Scanners
The Java Scanner is a utility that breaks down input into "tokens" (like words or numbers) using a delimiter, usually whitespace. It translates raw text from the console into usable data types through methods like nextInt() or nextLine().
While powerful, it often requires repetitive setup and manual error handling, which is why creating a helper class to wrap its functionality is such a common and useful project.

## The Easy-Input Concept
The concept is pretty simple. The class Input.java (In this repository it's located in "src\BMI_tool\") has a static final scanner initialized which prevents creation of multiple objects in the memory. And it's used to handle all the scanners in the other methods.
The sample methods include:
- Integer reader (positive/non-zero).
- String reader.
- Floating decimal point value reader (positive/non-zero).

This concept also allows you to include error handling using try-catch clauses, if your certain projects require so.
You begin by setting up the class structure, including imports (java.util.Scanner). 
Afterwards, the methods used in this concept are all **public**, **static** and take **one argument** which is the prompt **(String)**.

## Logic
### Class Setup
<img width="3200" height="1316" alt="Input java (1)" src="https://github.com/user-attachments/assets/ebbabe2d-9f12-407e-a99e-02bd4671fd25" />
You begin by initializing your package, class, imports, and the static scanner as shown in the figure above.

### Method Setup
<img width="3200" height="1676" alt="Input java (2)" src="https://github.com/user-attachments/assets/9342df8d-0dfa-45c0-be72-11d0bef3e560" />
The methods follow a simple structure, a public static method to be usable throughout all your Java classes, and the method type is according to your input type.
It tells the scanner to read the line as a string.

<img width="3680" height="3748" alt="Input java (3)" src="https://github.com/user-attachments/assets/6527c00b-8305-494a-afda-c55785ff0751" />
The sample above is slightly more advanced as it requires error handling, it handles for two cases:

1. The value is not an integer. 
2. The value is less than or equal to zero.

You can also implement your own conditions in case your project revolves around negative integers or zeroes.

## Usage
<img width="3680" height="3748" alt="Main java" src="https://github.com/user-attachments/assets/affcfdb4-875e-40fb-bee0-705ce8753ece" />

### Usage in your own project
1. Copy the Input.java class in "src\BMI_tool\" into your own project.
2. Make the call in your main method by writing:
> VarType VarName = Input.readVarType("Your_Prompt_Here");




## Conclusion
While modern Java applications don't require the use for Scanners and what not, this tool is to help learners understand how Object Oriented Development is like, and how to use their critical thinking skills
by developing their own tools to ease their workflows. Feel free to clone or fork this repository to try out the sample BMI calculator tool to understand how this input helper can be really handy when handling
CLI-based inputs without having to initialize scanners repeatedly.




