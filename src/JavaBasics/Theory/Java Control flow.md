Java control flow : 

1. Decision Making in Java - Conditional Statements : Decision-making statements in Java control the flow of a program by 
    selecting which block of code to execute based on specified conditions.
    Decision making structures have one or more conditions to be evaluated or tested by the program, along with a statement 
    or statements that are to be executed if the condition is determined to be true, and optionally, other statements to be 
    executed if the condition is determined to be false.
    Use boolean expressions to evaluate conditions in if and if-else statements.
    Support single, multiple, and nested conditional checks.

    Types of Decision-Making Statements :
    1. if statement : In Java, an if statement is the simplest decision-making statement. It is used to execute a block 
        of code only if a specific condition is true. If the condition is false, the code inside the if block is skipped.
        The condition must evaluate to a Boolean value (true or false).
        If curly braces {} are omitted, only the immediately next statement is considered part of the if block.
        syntax : if (condition) {
                    // Statements executed if the condition is true
                 }

        Working of if statement
        Control reaches the if statement.
        The condition is evaluated.
        If the condition is true, the body inside the if block executes.
        If the condition is false, the program skips the if block.
        Flow continues with the statements after the if block.
    
    2. if-else Statement : The if-else statement in Java is a decision-making tool used to control the program's flow based 
        on conditions. It executes one block of code if a condition is true and another block if the condition is false.
        Syntax of if-else Statement : if (condition) {
                                          // Executes if condition is true
                                      } else {
                                          // Executes if condition is false
                                      }
        Working of if-else Statement
        Control falls into the if block.
        The flow jumps to the condition.
        If the condition true, the if block or the body inside the if is executed.
        If the condition is false, the else blo ck is executed instead.
        Control exits the if-else block.
    
    3. Nested if : Nested if in Java refers to placing one if statement inside another if statement. It is used when a 
        condition depends on another condition being true before it can be evaluated. This helps in handling multiple 
        related decisions in a structured manner.
        A nested if contains an if statement inside another if statement.
        The inner condition is checked only if the outer condition is true.
        It is useful for evaluating multiple dependent conditions.
        Syntax : if (condition1) {
                     if (condition2) {
                         if (condition3) {
                             // Statements
                         }
                     }
                  }
        Execution Flow
        Outer if condition is evaluated first.
        If the outer condition is true, the inner if condition is checked.
        If the inner condition is also true, its block executes.
        Program continues after the nested structure.

    4. if-else-if ladder : The if-else-if ladder allows multiple independent conditions to be checked in order. 
        As soon as one condition is true, its block executes, and the rest are skipped.
        Execution Flow
        Conditions are evaluated from top to bottom.
        The first condition that evaluates to true executes its block.
        Remaining conditions are skipped.
        If no condition is true, the else block executes.

    5. Switch Statements : The switch statement in Java is a multi-way decision statement that executes different blocks 
        of code based on the value of an expression. It provides a cleaner and more readable alternative to long 
        if-else-if ladders.
        Supports data types such as byte, short, char, int, enum, String, and wrapper classes.
        Improves code readability and structure when handling multiple conditions.
        Note 
        Syntax : switch(expression) {
                     case value1 :
                     // Statements
                     break; // break is optional
                     case value2 :
                      // Statements
                     break; // break is optional
                     ....
                     ....
                     ....
                     default :
                     // default Statement
                 }
        Some Important Rules for Java Switch Statements
        Case values must be constants or literals and of the same type as the switch expression.
        Duplicate case values are not allowed.
        The break statement is used to exit from the switch block. It is optional but recommended to prevent fall-through.
        The default case is optional and executes if no case matches the switch expression. It can appear anywhere within the switch block.
        Break in Switch Case Statements : A break statement is optional. If we omit the break, execution will continue into 
        the next case. It is sometimes desirable to have multiple cases without "break" statements between them.
        Default Statement in Java Switch Case : The default case in a switch statement specifies the code to run if no 
        other case matches. It can be placed at any position in the switch block but is commonly placed at the end.
        Case label variations : Case labels and switch arguments can be constant expressions. The switch argument can be 
        a variable expression but the case labels must be constant expressions.
        Wrapper in Switch Statements : Java allows the use of wrapper classes (Integer, Short, Byte, Long, and Character) 
        in switch statements. This provides flexibility when dealing with primitive data types and their corresponding wrapper types.
        Nested Switch Statements : We can use a switch as part of the statement sequence of an outer switch. 
         This is called a nested switch. Since a switch statement defines its block, no conflicts arise between the case 
         constants in the inner switch and those in the outer switch.

2. Loops in Java : Loops in programming are used to execute a block of code repeatedly until a specified condition is met. 
    They help reduce code duplication and make programs more efficient and readable. In Java, loops are essential for handling repetitive tasks.
    Allow execution of code multiple times based on a condition.
    Improve efficiency by avoiding repetitive code.
    Types of Loops : Java provides different types of loops that allow a block of code to be executed repeatedly based on a specified condition.
    1. for loop : The for loop in Java is a control flow statement used to execute a block of code repeatedly based on a condition. 
        It is especially useful when the number of iterations is known in advance, such as iterating over a range of values, 
        arrays, or collections.
        Syntax : for (initialization; condition; update) {
                     // loop body
                 }
        Initialization : Defines and initializes the loop counter variable. This part executes only once at the start.
        Boolean Expression (Condition) : Evaluates before each iteration. If the condition evaluates to true, the loop executes; if false, it terminates.
        Body : Contains the statements that execute repeatedly as long as the Boolean condition remains true. 
        This section may also include an update to the loop counter.
        Update : Modifies the loop counter at the end of each iteration.
        
        Working:
        Initialization is executed once when the loop starts.
        The condition is evaluated before every iteration.
        If the condition is true, the loop body executes.
        After execution, the update expression runs.
        Steps present in loop body repeat until the condition becomes false.
        Control exits the loop once the condition fails.

        Nested For Loop : A nested for loop is a loop inside another loop. It is commonly used for matrix operations and pattern printing.
        Infinite for Loop in Java : An infinite for loop occurs when the loop condition never becomes false.
        for (;;) {
            System.out.println("Infinite Loop"); // infinite loop
        }

    2. while loop : Java while loop is a control flow statement used to execute the block of statements repeatedly until the 
        given condition evaluates to false. Once the condition becomes false, the line immediately after the loop in the program is executed.
        Syntax : while (condition) {
                     // statements to execute repeatedly
                     // (updates to loop variables must be inside the loop body)
                 }
        Note: If we do not provide the curly braces ‘{‘ and ‘}’ after while( condition ), then by default while statement will 
        consider the immediate one statement to be inside its block.  
        working :
        Control enters the while loop.
        The condition is tested.
        If true, execute the body of the loop.
        If false, exit the loop.
        After executing the body, update the loop variable.
        Repeat from body until the condition is false.

    3. Do While Loop : The Java do-while loop is an exit-controlled loop. Unlike for or while loops, a do-while loop checks 
        the condition after executing the loop body, ensuring the body is executed at least once.
        Syntax: do {
                    // Loop body statements
                    // (optional) update expression
                } while (boolean_expression);
        test_expression: boolean condition that controls the loop
        update_expression: updates the loop variable
        Note: The test_expression in a do-while loop must evaluate to a boolean value; otherwise, a compile-time error occurs.
        working :
        The loop body executes before the condition is evaluated.
        If the condition is true, another iteration begins.
        The loop terminates when the condition becomes false.

    4. For-Each Loop : The for-each loop in Java (introduced in Java 5) provides a simple, readable way to iterate over arrays 
        and collections without using indexes.
        Syntax : for (datatype variable : arrayOrCollection) {
                     // statements using variable
                 }
        Parameters:
        datatype: The data type of the elements in the array or collection.
        variable: The variable that holds the current element during each iteration.
        array: The array or collection being iterated over.

        Use for-each loop when:
        We do not need the index of elements
        We only need to read or process elements
        Code readability and simplicity are important
        Limitations of the For-each Loop
        Cannot Modify Primitive Array Elements
        No Access to Index
        Single-direction Iteration Only

3. Jump Statements in Java : Jump statements in Java transfer control from one part of a program to another, interrupting 
    the normal execution flow. They are commonly used in loops, switch statements and methods.
    Support early termination of loops and methods.
    Allow conditional skipping of statements during execution.
    Types of Jump Statements : 
    1. continue : In Java, the continue statement is used inside the loops such as for, while, and do-while to skip 
     the current iteration and move directly to the next iteration of the loop. It jumps directly to the Boolean expression for the next iteration.
    syntax : continue;
    The continue statement is used when we want to skip a particular condition and continue the rest execution. Some Points to consider while using Continue statements are mentioned below:
    Java continue statement is used for all types of loops but it is generally used in for, while, and do-while loops.
    In the case of a for loop, the continue keyword forces control to jump immediately to the update statement.
    Whereas in the case of a while loop or do-while loop, control immediately jumps to the Boolean expression.

    2. break : The break statement in Java is a control flow statement used to immediately terminate a loop, switch statement, 
     or labeled block. When a break statement is encountered, the program exits the current block and transfers control to the next statement following that block.
    Commonly used inside switch statements to stop fall-through.
    Transfers control to the statement immediately after the loop or switch.
    Can be used with labels to exit nested blocks or loops.
    syntax : break;
    Working of Break Statement
    When the Java compiler encounters a break statement, it immediately exits the current loop, switch block, or labeled block and continues execution with the next statement outside that block.
    Stops the execution of the current loop.
    Exits a matched case in a switch statement.
    Prevents execution of remaining statements in the current block.
    working : 
       Loop starts executing normally.
       Condition is checked during each iteration.
       When the break condition is met, the loop terminates immediately.
       Control moves to the statement after the loop.

    Break Statement in Labeled Blocks
       Java allows labels to be associated with blocks of code. A labeled break can be used to exit a specific block directly.
    Working : 
    Execution enters the labeled block.
    When break labelName is encountered, Java exits that labeled block.
    Remaining statements inside the block are skipped.
    Execution continues after the labeled block.
    Syntax:
    
    label_name: {
       // Block of statements
       break label_name;
    }

    3. return statement : return keyword in Java is a reserved keyword which is used to exit from a method, with or without a value. 
        The usage of the return keyword can be categorized into two cases:
        Methods returning a value : 
         For the methods that define a return type, the return statement must be immediately followed by a return value.
        Methods not returning a value :
         For methods that do not return a value, the return statement can be skipped. This case can be further divided into two scenarios:
            Method Without return in a void Function 
            Methods With void Return Type 














