package com.example.spark;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;

import static org.apache.spark.sql.functions.count;
import static org.apache.spark.sql.functions.sum;

public class OrderBatchJob {

    public static void main(String[] args) {

        // Create Spark session (Driver)
        SparkSession spark = SparkSession.builder()
                .appName("Order Batch Demo")
                .master("local[*]")   // Local mode, no cluster required
                .getOrCreate();

        // Read bounded input data
        Dataset<Row> orders = spark.read()
                .option("header", "true")
                .option("inferSchema", "true")
                .csv("data/orders.csv");

        // Define transformations (no execution yet)
        Dataset<Row> result = orders
                .groupBy("region")
                .agg(
                        count("orderId").alias("orderCount"),
                        sum("amount").alias("totalAmount")
                );

        // Action: triggers the Spark job
        result.show();

        // Stop Spark engine (job lifecycle ends)
        spark.stop();
    }
}
