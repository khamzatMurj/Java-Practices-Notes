# Text Log Parsing Operations

> 1. Load the configuration file and initialize the **MessageFormat** objects within the ProductManager class.

![img_15.png](img_15.png)
![img_16.png](img_16.png)
---

#### 🔹 “An alternative design of the configuration file is to use the `java.util.Properties` class, which reads the property files from any stream, usually a file located somewhere on your file system.”

➡️ Instead of embedding the configuration file in your program, you can use `Properties` to **load it from anywhere**, like:

* `/etc/myapp/config.properties`
* `C:\config.properties`
* a URL stream

So the config can be **external** and changed **without recompiling** your program.

Example:

```java
Properties props = new Properties();
try (FileInputStream in = new FileInputStream("config.properties")) {
    props.load(in);
}
String url = props.getProperty("db.url");
```

---

> 2. add a parser 
![img_17.png](img_17.png)
![img_18.png](img_18.png)

 
> 3. Customize the logger behaviour 

![img_19.png](img_19.png)
![img_20.png](img_20.png)

> 4. Test in shop3 class

![img_21.png](img_21.png)
![img_22.png](img_22.png)

> 5. Adding a NumberFormatExcepption 

![img_23.png](img_23.png)
![img_24.png](img_24.png)

> 6. Adding the product parser

![img_25.png](img_25.png)
![img_26.png](img_26.png)
![img_27.png](img_27.png)

> 7. Trigger Data Exception

![img_28.png](img_28.png)