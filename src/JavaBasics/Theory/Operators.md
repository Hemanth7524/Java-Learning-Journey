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

4. Relational Operators :
    Relational Operators in Java are used to evaluate the relationship between two operands by comparing their values. 
    They help determine whether a specific condition is satisfied and produce a boolean result that can be used to control 
    program execution.

    Relational operators are essential for implementing decision-making and branching logic.
    They return a boolean value (true or false) based on the comparison result.
    These operators are commonly used in if, if-else, switch, while, for, and other control flow statements.

    Tpyes of Relational operators in Java : 
    1. Equal To Operator (==) : The Equal To (==) operator is used to check whether two operands have the same value. 
        It returns true if both operands are equal; otherwise, it returns false.
        Returns true when both operands have equal values.
        Commonly used in conditional statements for comparison.
    2. Not Equal To Operator (!=) : The Not Equal To (!=) operator checks whether two operands have different values. 
        It works opposite to the equal-to operator.
        Returns true when the operands are not equal.
        Frequently used to validate conditions and inputs.
    3. Greater Than Operator (>) : The Greater Than (>) operator checks whether the left operand is greater than the right operand.
        Returns true if the left operand is greater. 
        Useful for comparing numeric values.
    4. Less Than Operator (<) : The Less Than (<) operator checks whether the left operand is smaller than the right operand.
        Returns true if the left operand is less than the right operand.
        Often used in loops and conditional expressions.
    5. Greater Than or Equal To Operator (>=) : The Greater Than or Equal To (>=) operator checks whether the left operand 
        is either greater than or equal to the right operand.
        Returns true if the left operand is greater than or equal to the right operand.
        Useful when equality should also satisfy the condition.
    6. Less Than or Equal To Operator (<=) : The Less Than or Equal To (<=) operator checks whether the left operand is 
        either less than or equal to the right operand.
        Returns true if the left operand is less than or equal to the right operand.
        Commonly used for range checking and loop conditions.
    
5. Logical Operators : Logical operators are used to perform logical "AND", "OR", and "NOT" operations, i.e., 
    the functions similar to AND gate and OR gate in digital electronics. They are used to combine two or more 
    conditions/constraints or to complement the evaluation of the original condition under particular consideration.
    1. Logical AND Operator (&&) : This operator returns true when both the conditions under consideration are satisfied 
        or are true. If even one of the two yields false, the operator results false. In Simple terms, cond1 && cond2 
        returns true when both cond1 and cond2 are true (i.e. non-zero).
        syntax : condition1 && condition2
        Short-Circuiting in AND : when the execution reaches to if statement, the first condition inside the if statement 
        is false and so the second condition is never checked.
    2. Logical OR Operator (||) : This operator returns true when one of the two conditions under consideration is 
        satisfied or is true. If even one of the two yields true, the operator results true. To make the result false, 
        both the constraints need to return false.
        Syntax : condition1 || condition2
        Short-Circuiting in OR : when the execution reaches to if statement, the first condition inside the if statement 
        is true and so the second condition is never checked.
    3. Logical NOT Operator (!) : Unlike the previous two, this is a unary operator and returns true when the condition 
        under consideration is not satisfied or is a false condition. Basically, if the condition is false, the operation 
        returns true and when the condition is true, the operation returns false.
        syntax : !(condition)

6. Ternary Operator : The ternary operator is a compact alternative to the if-else statement. It evaluates a condition 
    and returns one of two values depending on whether the condition is true or false. It is commonly used for:
    Conditional value assignment
    Simple decision-making logic
    Replacing short if-else blocks
    Note: Ternary operators improve readability for simple conditions. For complex logic, if-else statements are preferred.
    Syntax : variable = Expression1 ? Expression2: Expression3 
    Explanation:
    If Expression1 is true, Expression2 is executed
    If Expression1 is false, Expression3 is executed.
    The result is assigned to variable.

7. Bitwise Operators : Bitwise operators in Java operate directly on the binary representation of integer values, 
    performing operations bit by bit instead of on whole numbers. This makes them efficient for low-level processing 
    and performance-critical tasks.
    Work only with integral types like byte, short, int, long, and char
    Used in system-level programming, optimization, and competitive coding
    Help in fast bit manipulation such as masking, shifting, and toggling bits
    1. Bitwise AND (&) : This operator is a binary operator, denoted by '&.' It returns bit by bit AND of input values, 
        i.e., if both bits are 1, it gives 1, else it shows 0.
        Example:
                 a = 5 = 0101 (In Binary)
                 b = 7 = 0111 (In Binary)
                 Bitwise AND Operation of 5 and 7
                     0101
                   & 0111
                  ________
                     0101  = 5 (In decimal)

    2. Bitwise OR (|) : This operator is a binary operator, denoted by '|'. It returns bit by bit OR of input values, 
        i.e., if either of the bits is 1, it gives 1, else it shows 0.
        Example:
                 a = 5 = 0101 (In Binary)
                 b = 7 = 0111 (In Binary)
                 Bitwise OR Operation of 5 and 7
                      0101
                    | 0111
                   ________
                      0111  = 7 (In decimal) 
    
    3. Bitwise XOR (^) : This operator is a binary operator, denoted by '^.' It returns bit by bit XOR of input values, 
        i.e., if corresponding bits are different, it gives 1, else it shows 0.
        Example:
                  a = 5 = 0101 (In Binary)
                  b = 7 = 0111 (In Binary)
                  Bitwise XOR Operation of 5 and 7
                        0101
                      ^ 0111
                       ________
                        0010  = 2 (In decimal)

    4. Bitwise Complement (~) : This operator is a unary operator, denoted by '~'. It inverts all the bits of the given 
        number (0 becomes 1 and 1 becomes 0).
        Important: In Java, int is a 32-bit signed integer.
        Example:
                 a = 5
                 32-bit binary representation of 5:
                 00000000 00000000 00000000 00000101
                 After applying ~a (bitwise complement):
                 11111111 11111111 11111111 11111010
                 In decimal, this value is -6.
                 This is because in Java:
                 ~N = -(N + 1)
                  So   ~5 = -(5 + 1) = -6
        Note : The bitwise complement operator ~ in Java inverts all 32 bits of an integer.
        For any integer N, the result of ~N is equal to: ~N = -(N + 1)

    5. Signed Left Shift Operator (<<) : The left shift operator shifts the bits of a number to the left by a specified 
        number of positions. Zeros are added to the right side.
        Syntax: left_operand << number
        x << n
        Here,
        x: an integer
        n: a non-negative integer
        left shift x by n positions <=> x * 2n
        Return type: An integer after shifting x by n positions toward left
        Exception: When n is negative the output is undefined
    
    6. Signed Right Shift Operator (>>) : The right shift operator shifts bits to the right. The sign bit (MSB) is 
        copied to fill vacant positions, preserving the number’s sign.
        Syntax:left_operand >> number
        In Java, bitwise shift operators are used to move the bits of a number to the left or right.
        The right shift operators shift bits toward the right side of a number’s binary representation.
        If the number is positive, 0 is filled on the left.
        If the number is negative, 1 is filled on the left (sign extension).
        Unsigned Right Shift Operator : The unsigned right shift operator (>>>) shifts bits to the right but always fills
         0 on the left, regardless of the sign.
         Does not preserve the sign bit
         Converts negative numbers into large positive values

== vs equals() 

The == operator and equals() method are used to compare values and objects. The == operator compares primitive values or object 
references, whereas the equals() method compares the logical equality of objects based on its implementation.

== checks whether two object references point to the same object.
equals() compares object contents when the class overrides the method.
String overrides equals() to compare character sequences instead of references.

Equality Operator (==)
The == operator compares primitive values directly and checks reference equality when used with objects.

For primitive data types, it checks whether two values are equal.
For objects, it checks whether both references point to the same object.
It returns a boolean value (true or false).

equals() Method
The equals() method is defined in the Object class and is used to compare the logical equality of objects. 
By default, Object.equals() compares object references, but classes can override it to compare their contents.
For example, the String class overrides equals() to compare the actual character sequences.

Compares object contents when the class provides an appropriate implementation.
Returns true if the objects are considered equal.
Can be overridden to define custom equality for user-defined classes.
