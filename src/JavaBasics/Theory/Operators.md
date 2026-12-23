Operators in Java : 

Java operators are the symbols that are used to perform various operations on variables and values. 
By using these operators, we can perform operations like addition, subtraction, checking less than or greater than, etc.
They enable data manipulation, mathematical calculations, comparisons, and decision-making in programs.

Work with one, two, or three operands.
Help construct expressions and control program execution.
Follow precedence and associativity rules to determine how expressions are grouped.

1. Arithmetic Operators : 
    Arithmetic operators in Java are used to perform mathematical calculations on numeric values. 
    They are among the most commonly used operators in programming and help perform operations such 
    as addition, subtraction, multiplication, division, and finding remainders. 
    These operators work with Java's primitive numeric data types like int, float, double, long, and others.
    Used to perform mathematical calculations on operands.
    Can be applied to integer and floating-point data types.
    Include both unary and binary operators.

    1. Addition(+) : The addition operator is a binary operator that adds two operands and returns their sum.
    2. Subtraction(-) : The subtraction operator is a binary operator that subtracts the second operand from the first operand.
    3. Multiplication(*) : The multiplication operator is a binary operator that multiplies two operands and returns their product.
    4. Division(/) : The division operator is a binary operator that divides the first operand by the second operand and returns the quotient.
    5. Modulus(%) : The modulus operator is a binary operator that returns the remainder after dividing the first operand by the second operand.

2. Unary Operator :
    A Unary Operator in Java is a special type of operator that performs an operation on a single operand. 
    It is commonly used to modify a value, reverse its sign, or evaluate logical expressions, making code more concise and efficient.
    Unary operators require only one operand to perform an operation.
    They are frequently used for value manipulation and condition evaluation.
    Unary operators can increase code readability by reducing the need for additional statements.
    1. Unary Minus Operator (-) : The unary minus operator changes the sign of its operand. 
        It converts a positive value into a negative value and vice versa.
        Negates the value of the operand.
        Commonly used in arithmetic expressions and calculations.
    2. Logical NOT Operator (!) : The logical NOT operator reverses a boolean value. If the operand is true, it becomes false, and vice versa.
    3. Increment Operator (++) : The increment operator increases the value of a variable by 1. 
        It is available in both prefix and postfix forms. It can be used in two separate ways:
        1: Post-increment operator : When placed after the variable name, the value of the operand is incremented 
            but the previous value is retained temporarily until the execution of this statement and it gets 
            updated before the execution of the next statement.
        Syntax: num++
        2: Pre-increment operator : When placed before the variable name, the operand's value is incremented instantly.
        Syntax: ++num
    4. Decrement Operator (--) : The decrement operator decreases the value of a variable by 1. Like increment, 
        it has both prefix and postfix forms. It can be used in two separate ways:
        1: Post-decrement operator : When placed after the variable name, the value of the operand is decremented but 
            the previous values is retained temporarily until the execution of this statement and it gets updated 
            before the execution of the next statement.
        Syntax: num--
        2: Pre-decrement operator: When placed before the variable name, the operand's value is decremented instantly.
        Syntax: --num
    5. Bitwise Complement Operator (~) : The bitwise complement operator inverts every bit of an integer value. 
        All 0s become 1s, and all 1s become 0s.

3. Assignment Operators :
    Java assignment operators are used to assign values to variables. These operators modify the value of a variable 
    based on the operation performed. The most commonly used assignment operator is =, but Java provides multiple 
    compound assignment operators for shorthand operations.
    Supports both simple (=) and compound (+=, -=, *=, /=, %=) assignments.
    Compound operators perform implicit type casting in some cases.
    Reduces code length by combining operation and assignment in one step.
    1. Simple Assignment Operator : The Simple Assignment Operator is used with the “=” sign where the left side consists 
        of the operand and the right side consists of a value. The value of the right side must be of the same data type 
        that has been defined on the left side.
    1: (=) operator : This is the most straightforward assignment operator, which is used to assign the value on the 
        right to the variable on the left. This is the basic definition of an assignment operator and how it functions. 
        num1 = num2;
    2. Compound Assignment Operator : The Compound Operator is used where +,-,*, and / is used along with the = operator.
    1: (+=) operator : This operator is a compound of '+' and '=' operators. It operates by adding the current value of 
        the variable on the left to the value on the right and then assigning the result to the operand on the left.
        num1 += num2;
    2: (-=) operator : This operator is a compound of '-' and '=' operators. It operates by subtracting the variable's 
        value on the right from the current value of the variable on the left and then assigning the result to the 
        operand on the left.
        num1 -= num2;
    3: (*=) operator : This operator is a compound of '*' and '=' operators. It operates by multiplying the current 
        value of the variable on the left to the value on the right and then assigning the result to the operand on the left.
        num1 *= num2;
    4: (/=) operator : This operator is a compound of '/' and '=' operators. It operates by dividing the current value of 
        the variable on the left by the value on the right and then assigning the quotient to the operand on the left.
        num1 /= num2;
    5: (%=) operator : This operator is a compound of '%' and '=' operators. It operates by dividing the current value 
        of the variable on the left by the value on the right and then assigning the remainder to the operand on the left.
        num1 %= num2;
    6: (&=) Bitwise AND and Assign : Performs bitwise AND operation and assigns the result. Works at binary level on bits of numbers.
        variable &= value;
    7: (|=) Bitwise OR and Assign : Performs bitwise OR operation and assigns the result. Sets bits where either operand has 1.
        variable |= value;
    8: (^=) Bitwise XOR and Assign : Performs bitwise XOR and assigns the result. Sets bit to 1 only when bits are different.
       variable ^= value;
    9: (<<=) Left Shift and Assign : Shifts bits to the left and assigns the result. Equivalent to multiplying by powers of 2.
       variable <<= value;
   10: (>>=) Right Shift and Assign : Shifts bits to the right and assigns the result. Equivalent to dividing by powers of 2. 
       variable >>= value;