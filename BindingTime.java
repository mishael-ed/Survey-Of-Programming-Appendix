int value = 5;
value = value + 10;   // Valid
// value = "five";    // Compile-time error

/* 
In this example, the variable value is bound to the int type
during compilation, and any attempt to bind it to a different type 
is rejected before execution.

In Python, variable binding occurs at runtime. Variables are bound 
to objects dynamically, and the binding can change as the program executes. 
This late binding reflects Python’s emphasis on flexibility and rapid development.

*/
