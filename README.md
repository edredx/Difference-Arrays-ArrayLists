# Difference Between Arrays and ArrayLists in Java

Arrays and ArrayLists in Java are both used to store multiple values in a single variable. They are similar because they both allow us to access elements using an index, starting at zero. However, there are some differences in how they work and when we should use them.

An array has a fixed size, meaning once it is created, its size cannot be changed. We can still change the values inside the array, but if we need more space, we would have to create another array. Arrays can store primitive data types such as int and double, as well as objects like Strings. We use .length to find the size of an array (Oracle, n.d.-b).

An ArrayList is more flexible because it can grow or shrink depending on how many elements we need to store. It has built-in methods such as add(), remove(), get(), and set() that make working with data easier. Unlike regular arrays, ArrayLists store objects instead of primitive types directly. We can use wrapper classes like Integer when working with whole numbers (Oracle, n.d.-a).

For my Java project, I used student names to demonstrate the differences. I started with three students in both an array and an ArrayList. I changed one of the student names in both examples. With the ArrayList, I was also able to add and remove students and display how the size changed.

One thing I learned is that choosing between the two really depends on what the program needs. Arrays are useful when we already know how many elements we need and want less overhead. ArrayLists are more convenient when the amount of data may change while the program is running.

I created and tested this program using Visual Studio Code, and it ran successfully without any errors.

## References

Oracle. (n.d.-a). ArrayList. Java Platform, Standard Edition 17 API Specification.
https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayList.html

Oracle. (n.d.-b). Arrays. The Java Tutorials.
https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html
