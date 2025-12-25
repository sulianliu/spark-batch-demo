# Spark Batch Demo (Local Mode)

This repository demonstrates a **minimal Apache Spark batch job** written in Java and executed in **local mode**.  
The goal is to illustrate Spark’s **batch execution model**, **job lifecycle**, and **lazy evaluation**, without requiring a cluster or external services.

---

## What This Demo Shows

- Spark as a **run-once batch engine**, not a long-running server
- Clear **Driver lifecycle**: start → compute → stop
- Lazy transformations vs actions
- Grouping and aggregation using Spark SQL / DataFrames
- Running Spark locally with Java 17

---

## Project Structure

```
spark-batch-demo/
├── data/
│   └── orders.csv
├── src/main/java/com/example/spark/
│   └── OrderBatchJob.java
├── pom.xml
└── README.md
```

---

## Example Job Logic

The batch job performs the following steps:

1. Create a Spark session (Driver)
2. Read bounded CSV input data
3. Define transformations (group + aggregate)
4. Trigger execution with an action
5. Shut down the Spark engine

```java
SparkSession spark = SparkSession.builder()
        .appName("Order Batch Demo")
        .master("local[*]")
        .getOrCreate();
```

---

## Running the Demo

### Prerequisites

- Java 17
- Maven
- No Spark installation required (Spark runs in embedded local mode)

---

### Required JVM Options (Java 17+)

Spark uses internal JDK APIs that require module access on Java 17+.  
The following JVM options must be provided:

```
--add-opens=java.base/java.lang=ALL-UNNAMED
--add-opens=java.base/java.util=ALL-UNNAMED
--add-opens=java.base/java.nio=ALL-UNNAMED
--add-opens=java.base/sun.nio.ch=ALL-UNNAMED
```

---

### Option A: Run via Command Line (Recommended)

**Windows (cmd):**

```cmd
set JAVA_TOOL_OPTIONS=--add-opens=java.base/java.lang=ALL-UNNAMED --add-opens=java.base/java.util=ALL-UNNAMED --add-opens=java.base/java.nio=ALL-UNNAMED --add-opens=java.base/sun.nio.ch=ALL-UNNAMED
mvn exec:java -Dexec.mainClass="com.example.spark.OrderBatchJob"
```

---

### Option B: Run from IntelliJ IDEA

1. Create an **Application** run configuration
2. Enable **VM options**
3. Add the JVM options as a single line
4. Run the application

Alternatively, set the environment variable:

```
JAVA_TOOL_OPTIONS=--add-opens=java.base/java.lang=ALL-UNNAMED --add-opens=java.base/java.util=ALL-UNNAMED --add-opens=java.base/java.nio=ALL-UNNAMED --add-opens=java.base/sun.nio.ch=ALL-UNNAMED
```

---

## Expected Output

```
+------+----------+-----------+
|region|orderCount|totalAmount|
+------+----------+-----------+
|    CA|         3|        370|
|    US|         2|        500|
+------+----------+-----------+
```

The process exits normally after the batch job completes.

---

## Notes on Warnings

You may see SLF4J warnings such as:

```
Failed to load class "org.slf4j.impl.StaticLoggerBinder"
```

These occur because no logging backend is configured and can be **safely ignored** for this demo.

When running via `mvn exec:java`, additional thread or shutdown warnings may appear during JVM exit.  
These are tooling-related and **do not indicate job failure**.

---

## Key Takeaways

- Spark jobs are **finite, one-time computations**
- Transformations are lazy and only executed on actions
- Spark manages its own execution engine and lifecycle
- Local mode is ideal for learning and prototyping

---

## License

This project is provided for educational and demonstration purposes.
