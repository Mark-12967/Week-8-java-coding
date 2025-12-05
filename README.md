[![Open in Codespaces](https://classroom.github.com/assets/launch-codespace-2972f46106e565e64193e422d61a12cf1da4916b45550586e14ef0a7c637dd04.svg)](https://classroom.github.com/open-in-codespaces?assignment_repo_id=21244283)
# CSCI160-CH5PE55
Chapter 5 Programming Exercise 55 From Java Illuminated Book by Anderson and Franceschi

## Build a Calculator
We want to build simple "English language" calculator that does the following:
- takes three inputs from the keyboard, two of them **single digits** (0 to 9)
- takes char from the keyboard, representing one of five operations from the keyboard: (addition), (subtraction), (multiplication), (division), and (exponentiation)
- *Note: The ints and char will be on the same line. Example: 2 2 +*
- outputs the description of the operation in plain English, as well as the numeric result

For instance, if the two numbers are and 3, and the operation is *, then the output should be *five multiplied by three is 15*  
**Note that the result is given as number, not word.**  

If the two numbers are 2 and 9, and the operation is -, then the out put should be *two minus nine is -7*

If the two numbers are and 2, and the operation is ^, then the output should be *five to the power two is 25*
**Hint: to perform the exponentiation, use the pow method of the Math class.**

If the two numbers are and 0, and the operation is /, then the output should be *Division by zero is not allowed*  
**Here the operation will not be performed.**  

If the two numbers are 25 and 3, and the operation is +, then the output should be *Invalid number*

As for the operators, they should be translated into English as follows:
- plus
- minus
- multiplied by
- divided by
- to the power

You should use the switch ... case selection statement to translate the input values into words.

**You need to consider these special situations:**
- For division, there is special constraint: you cannot divide by 0, and you should therefore test whether the second number is 0. If it is 0, then you should output message saying that you are not allowed to divide by 0.
- The "operator" is not one of the preceding five operators; in that case, output message saying that the operator is not valid one.  
- One or two of the numbers is not valid digit; again, you should output message to that effect.  
**Hint: You can deal with these special situations in the default statement of the switch block and possibly use some boolean variables to keep track of this information, as you may need it later in your program**

## AutoGrader Test Information:  
**Invalid First Digit Test**  
Input:  39 3 +  
Expected Output: Invalid number  

**Invalid Second Digit Test**  
Input: 5 15 -  
Expected Output:  Invalid number  

**Invalid Operator Test**  
Input: 2 3 %  
Expected Output:  Invalid operator  

**Addition Test**  
Input: 4 5 +   
Expected Output:  four plus five is 9  

**Subtraction Test**  
Input:  9 5 -  
Expected Output: nine minus five is 4  

**Multiplication Test**  
Input:  2 5 *
Expected Output: two multiplied by five is 10    

**Division by Zero Test**  
Input: 4 0 /  
Expected Output:  Division by zero is not allowed  

**Division Test**  
Input: 8 4 /  
Expected Output: eight divided by four is 2  




