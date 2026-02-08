# Unit 1
 
A] Byte Code : -
1)IT is said to be 0's & 1's. But it is also a verified code. 
Which is done by compiler to hide the source code and maintain ownership . 
2)Due to whcih compiler makes the code error free , bug free and ensure it is an intermediate state , where it is not readable by humans.
3)JVM converts it byte code into Machine Code . Every machine has its own JVM.
So, Due to Bytecode - Souce code is secured, verifies and Automatically runs the code on every machine.
4)JVM makes the ocde wite once and run anywhere irresepective of the machine configurations.
5)It makes the code secure in such a way that it does not reqiure actual machines , as byte code runs on JVM which serves as Machine to run any application. Also it can define the maximum memory usage . It can manage the access. It also Defines and manages resources for applications. This is also said to be  Sandboxing.

B] Java Buzzwords : -
1]Robustness
Java is said to be Robust as JVM manages memeory management , exceptional handling , and type checking mechanisms and also manages the Applicatiion crashes (In any other languages , if memory allocations continues in loops the system crashes, But in Java due to JVM the specific interface will crashed.)

2]MUltithreading
Multithreading means Executing multiple threads (tasks) concurrentlly and makes the performance smoother and efficient task management.
Other programming languages was also multithreaded , but java made it simple.

3]Architectural Neutral
Java is Architecture Neutral because JVM runs bytecode(compiled code) on any machine , regardless of machine's hardware configurations.

4]Interpreted and High Performance
Java is interpreted language , as it converts bytecode into machine code with interpretability .
Interpreted % Compiled - Languaages like javascript are compiled language as its code is compiled and runs at once in a single code. With interpreatability Code is executed in a step by step manner. 
JVM is aligned with high performance due to updates in JVM.

5]Distributed
Java made the libraries in sucha way that is easy to access resources from internet.
It is designed to algine perfectly with Network Based Appliccation and to perform smoothly with interneet.

C] Object-Oriented Programming : -
Ways to Write code 
1]Procedural - In this code is written based on procedures ,tasks to perform . Here code is written as a procdures , where code directly starts with functions and methods. 
2]Object-Oriented - Here focus is on data. According to data , objects and classes are defined and their properties are declared and tasks are assigned.

# Unit 2

A] TextEditor Program

import java.lang.*;

public class ProgramTextEditor {
  Public static void main (String[] args){
    System.out.println("Program on TexxtEditor")
  }
} 

a]to execute Explaination :
1)public - Public ensures that JVM can access (Eveeryone can access it)
2)class - To define a class
3)Next , className - className should not include any space , hyphen , etc., New word can be start with Capital Letter.
4){} - contains the full class code.
5)void - the return type , void returns nothing.
6)main - name of thid method , JVM searches for Main to start executing
7)(String[] args) - to take user input
8); - to define the ending of line

a].Java - Contains Java Source Code , High level , Used in Development ,Editable , Human Readable

b].Class - Contains Java Bytecode , For JVM to execute , Not meant to edited as it is already in Bytecode.



a]JDK :- 1)Software required to develop Java Applicationss.
       2)Includes JRE , Interpreter/Loader , compiler , Document generator.
       3)Superset of JRE.

b]JRE :- 1)Part of JDK , But can be download separately.
       2)Provides Libraries , JVM and other components.
       3)Dose not have tools like compiler or interpreter.

c]JVM ;- 1)Part of JVM , responsible for executing bytecode.
       2)Ensures that write once and run anywhere.
       3)Not a platform independent. Evey machine needed its separate JVM. Depends on Operating system.

[public static void main (String args[])] :-
1)public - THe main method should be public is to access it through JVM.
2)static - This is a keyword , it states it porvides that creating object is not mandatory to execute.
3)void - a return type , it return's nothing.
4)main - It's a enttry point , JVM searches for main and starts exceuting the code.It's a kind of entry point. without it JVM  does not know , where to begin running the code.
5)(String args[]) - Array of string type as it can hold multiple values of same type. args can be renamed with anyname but args is industry standard.

*IDE(INtegrated Development Environment)
import java.lang.*; - Provides the already written functionalities like System.out.print , etc.

# Unit 3

A]Variables - 
1)They are containers for storing data values.Address of memory locatiion.Contains Variable Name and Value.
E.g.1)int yourNumber =45;
    2)int yourNumber :- Declaration , =45 :- Initalization
You can separately Declare any variable and Intialize it later.

Data Type  |    Size       |  Deafult Value       
byte       |   1 byte      |     0 
short      |   2 byte      |     0
int        |    4 byte     |      0
long       |    8 byte     |      0L
char       |    2 byte     |     "\u0000"
float      |    4 byte     |      0.0f
double     |    8 byte     |      0.0d
boolean    |    1 bit      |      false


                         Java Data Types
                         |              |
          ________________               _________________________
          |              ___                                     |
          |             |  |                                     |
Primitive Data Types ___|  Numeric            Non Primitive Data Types:
|                         |      |                strings
|                         |      |                arrays
Boolean                ____       _____           objects
|                      |               |          etc.
|                     Character        Integral
boolean                 |                  |
                        |                  |
                        char               |
                                           |
                                           |
                                 ___________
                                 |          |
                                 Integer    Floating Point
                                 |          |
                _____________________        _______
                |     |      |      |        |      |
                byte  short  int  long      float   double

Identifier(Variable) Rules :-
1) It allows all alphanumeric characters ([A-Z],[a-z][0-9],'$','_')
2) Cannot include any keywords e.g. int , public , etc.
3) Cnnot begin with number
4) They are case-sensitive

B]Literals 
1)Integer literals - 10,5,-8,etc.
2)Floating-point literals - 1.2,0.25,-1.999,etc.
3)Boolean literals - true,false
4)Character literals - 'a','A','N',etc.It is stored in single quotes as it's size is 2 byte and can only store single clock.
5)string literals - "hi","hello",etc.
Basically Any vlaue is nothing but literals.

C]Escape Sequences 
Allows to Execute Specific actions , described below :-
1)\t - Adds a Space of Tab
2)\n -  Adds a newline
3)\b - Removes a Single Space
4)\' - Adds a Single Quotes
5)\" - Adds a Double Quotes
6)\\ - Adds a Backslash

D]User Input
1)nextInt(); //Use [Integer.parseInt(input.nextLine)] to skip enter in memory buffer , which allows next string to execute.
2)nextDouble();
3)nextFloat();
4)nextLong();
5)nextLine();
6)



E]Type Conversion
1)Implicit or Coercion(widening) : -
It is done automatically
byte->short->int->long->float->double
2)Explicit or Casting(Narrowing) : -
byte<-short<-int<-long<-float<-double

# Unit 4

A] Operators
1)Assignment Oprtr = Assigns the right-hand operand's value to left-hand.
if we write (9=myInt)Here , myInt will scan and check myInt memory address and collects that value but when it comes to assign that value left-hand side , there's already integer literal is present . Hence , it cannot assign that value to left-hand side. Therefore , at left-hand side there should be always a identifier whose value can be changed or assigned.

B]Assignment Operators
1)+ -> Addition
2)- -> Subtraction
3)* -> Multiplication
4)/ -> Division
5)% -> Modulus

C]Order of Operation(Precedence)
BOADMASS : -
  Bracket
    |
  Operator
    |
  Divide
    |
  Multiplication
    |
  Addition
    |
  Subtraction

D]ShortHand Operators
1)+= -> Addition Assignment
2)-= -> Subtraction Assignment 
3)*= -> Multiplication Assignment
4)/= -> Divsion Assignment 
5)%= -> Modulus Assignment

E]Unary Operators
1)- -> Coverts a positive value to negative (x=-y)
2)Pre-Increment -> Increment the value by 1 and then use it in our statemetnt (x=++y)
3)Post-Increment -> use current value in statement and then increment it by 1 (x=y++)
4)Pre-Decrement -> Decrement the value by 1 and then use it in our statemetnt (x=--y)
5)Post-Decrement -> use current value in statement and then decrement it by 1 (x=y--)


*To write Math.pow(whose power,how much power)

F]if-else Statements
Syntax : Uses if () {} to check a condition.
1)It executes based on condition.
2)You can avoid curly brackets if you have single line to print.3)In curly brackets you can print as many as statements you want.But it is not a industry practice
4)If-else Ladder (Syntax 1) -> if () {
  }else {
    if (){

    }else{

    }
  }
(Sntax 2) ->   if () {

}else if {

} else {

}

G]Relational Operators(Comparison Oprtrs)
Equality :- 1) == -> checks value equality
Inequality :- 1) != -> checks value inequality
Relational :- 1) > -> Greater than
              2) < -> Less than
              3) >= -> Greater than or equal to
              4) <= <- Less than or equal to
*Order of Relation Oprtrs is less than Arithmetic Oprtrs

H]Logical Operators
1)AND(&&) -> All conditions must be true for the result to be true.
2)OR(||) -> Only one condition must be true for the result to be true.
3)NOT(!) -> Inverts the Boolean vakue of a condition.
*Lower Priority than Math and Comparison Oprts.

I]Operator Precedence 
1)Unary oprtrs ->Right to Left
2)Arithmetic oprtrs -> Left to Right
3)Shift oprtrs ->Left to Right
4)Relational oprtrs ->Left to Right
5)Bitwise oprtrs ->Left to Right
6)Logical oprtrs -> Left to Right
7)Ternary oprtrs ->Right to Left
8)Assignment oprtrs ->Right to Left

J]Bitwise Operators
1)AND oprtr(&) ->  Output is 1 if corresponding bits of both operands are 1 , esle 0.
2)OR oprtr(|) -> Output is 0 if corresponding bits of both operands are 0 , esle 1.
3)XOR oprtr(^) -> Output is 1 if corrresponding bits of the oerands are different. 
4)NOT oprtr(~) -> Inverts the bits of its operand(o becomes 1 , 1 becomes 0)
5)Left Shift oprtr(<<) -> Shifts the left operand's bits to left by number of positions specified by right operand , filling new rightmost bits with zeros.(Multiplies the number with 2 as many times you write)
6)Right Shift oprtr(>>) -> Shiftd operand's bits to right.If the left operand is positive , zeros are filled into the new leftmost bits;If negative , ones are filled in.(Divides the number with 2 as many times you write)    

# Unit 5

A]Comments
1)Used to add notes in Java codde.
2)Improves readability.
3)Syntax : 1) Single Line -> //
         2) Multi Line -> /* */
         3) Java Docs -> /** */ 


B]Loops
1)While loop -> while (condition){
  //Body of Loop
}

* Key things to remeber (Intialization,Condition,Updateing Value)

C]Functions/Methods(for Java)
1)Block of reusable code.
2)DRY Principle -> Don't Repeat Yourself
3)Organize code and perform specific tsks.
4)Naming rule is same as Variable names.
5)Syntax :  e.g. public int addition(int operand1 , int operand2) 
{
  int sum ;
  sum=operand1+operand2;
  return sum;
}
public ->Modifier to be accessed through JVM 
int -> Return type
addition -> Function name
(int operand1, int operand2) -> Parameter-List
{
   
} -> Function Body

*As all the functions belons to a class in Java ,therefore they are called Methods in java.

D]Return Satement
1)Sends a value back from a function.
2)It can return Value , Varibale , calculation ,etc.
3)return ends the function immidiately.
4)Prefer returning values over using global variables.
5)Function calls make code jump around.

E]Argumnets/Parameters
1)Input values that a function takes is a parameter.
2)Paraameter put values into function , while return gets value out.
3)Naming convention is same as variables.
4)Functions can take more than more one.
5)Can set a default value foe parameter.
6)Values dfeined in a method is a Parameter and  values passed in a method is a Argument.


# Unit6

A]Array(1D Array)
1)An Array is just a ;ist of values.
2)Index starts with 0.
3)Arrays are used fir storing multiple values in a single variable.
4)Allocates the contiguous locations available in memory.
5)Syntax : - 
a]int[] myInts=new int[10];
int[] ->Type of array 
myInts ->array variable name
new int -> element type
[10] -> length
b]int[] intValues={1,2,3,4,5,6,7,8,9,10}
int[] ->Type of array
int Values ->array variable name
 {1,2,3,4,5,6,7,8,,9,10} ->List of Initialization values
6)Use{} to creat a new array, {} enclose list of values
7)Arrays can be saved to a variable.
8)Accessing values : use [] with index.
9)Syntax Rules :a)Brackets start and end the array.
                b)Values separated by commas.
                c)Can span multiple lines.
10)array's size cannot be modified once it is declared or crated.


B]2D Arrays
1)Syntax : -
a]int[][] numArr=new int[2][3];
Here, no of colums should be in eah row.
b]int[][] inArray={{1,2,3},{4,5,6}};
Here , it is not mandatory to have same no of columns.
Inner array can be of diiferent size. They are said to be hetrogenous Array.But it is not used for simplicity.