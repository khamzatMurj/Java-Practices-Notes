![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)

---

# Overview

In this practice, you will identify potential issues related to the use of erroneous **product id** value
and then fix these issues with appropriate exception handling and analyze NullPointerException
details.

---

## <u>1. Use Exception Handling to Fix Logical Errors</u>

Make the main method of the Shop class request print the product report using a non existent product ID.

![img_3.png](img_3.png)
![img_4.png](img_4.png)

### 1. Creating custom Exception Class

create the class **`ProductManagerException`** 

![img_5.png](img_5.png)
![img_6.png](img_6.png)
![img_7.png](img_7.png)
![img_8.png](img_8.png)

### 2. Report the exception details 

![img_9.png](img_9.png)
Now we have to handle the exception and report it to the user as a log
![img_10.png](img_10.png)
![img_11.png](img_11.png)
![img_12.png](img_12.png)


---

## <u>2. Add Text Parsing Operations</u>

Overview

In this practice, you will add code to the ProductManager class to **parse** Strings and extract
information to create Product and Review objects. Your code should be designed to parse text
values as if you've loaded them from the delimited files. Assume that data is presented in a non-
locale-specific, portable format. **Parse operations** can throw various exceptions related to text,
numeric, and date format issues, Your task is to handle these different exceptions in a
consistent fashion.

---

![img_13.png](img_13.png)

1. now we have to create the resource bundle

![img_14.png](img_14.png)
