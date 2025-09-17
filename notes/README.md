## 1. Refactor ProductManager to Use to a Nested List :

>Overview
In this practice, you will **put all localization and text formatting capabilities** into a static nested
class inside the ProductManager.<br>
This design change does not require you to write a lot of new code, but rather move existing
code, which involves mostly cutting and pasting code from the ProductManager class to the
ResourceFormatter static nested class.


1. Create an Inner Class called ResourceFormatter inside the ProductManager class.
2. make a Map<String, ResourceFormatter> of locals as key and values as Resource Formatter (instantiation)
3. move the code(attributes only and create constructor) from the ProductManager class to the ResourceFormatter class
4. Attributes: 
   1. Resourceformater object membre
   2. HashMap
5. Create Method
   1. formatProduct : old logic
   2. formatReview : old logic
   3. getText : from resource bundler
5. in the outer class create these methods
   1. changeLocal : get from hashmap based on key
   2. Constructors ProductManager 



### 1.1 Enable Unicode Support for resource translations : 
![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)

----

---

---

-----

## 2. Produce Customized Product Reports :

>Overview
In this practice, you add to the ProductManager class the ability to generate product reports
based on the flexible sorting conditions provided by using lambda expressions that implement a
Comparator interface.
>

1. Make a printProducts method to print all the products
2. use the method with comparator as lambda function in shop class

```java 
pm.printProducts(
 (p1, p2) -> p2.getRating().ordinal() - p1.getRating().ordinal()
);

System.out.println("------------------------");
pm.printProducts(
 (p1, p2) -> p2.getPrice().compareTo(p1.getPrice())
);


Comparator<Product> comp1 = (p1, p2) -> p2.getRating().ordinal() - p1.getRating().ordinal();
Comparator<Product> comp2 = (p1, p2) -> p2.getPrice().compareTo(p1.getPrice());
pm.printProducts(comp1.thenComparing(comp2));
System.out.println("-------------------\n");
pm.printProducts(comp2.reversed().thenComparing(comp1));
```

