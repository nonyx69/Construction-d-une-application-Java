package fr.nexus.erp;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SaveMode;
import org.apache.spark.sql.SparkSession;

import java.util.Properties;

public class DataEngine {

    public static void runPipeline() {

        System.setProperty("hadoop.home.dir", "C:\\Hadoop\\hadoop-3.3.6");
        System.load("C:\\Hadoop\\hadoop-3.3.6\\bin\\hadoop.dll");

        SparkSession spark = SparkSession.builder()
                .appName("Test Projet")
                .config("spark.master", "local[*]")
                .getOrCreate();


        String url = "jdbc:mysql://localhost:3306/nexus_erp";
        String user = "root";
        String password = "";

        Properties connectionProp = new Properties();
        connectionProp.put("user", user);
        connectionProp.put("password", password);
        connectionProp.put("driver", "com.mysql.cj.jdbc.Driver");

        System.out.println("=====================================");
        System.out.println("Connexion DB");
        System.out.println("=====================================");

        Dataset<Row> dfMySQL = spark.read().jdbc(url, "server_logs", connectionProp);

        dfMySQL.printSchema();
        dfMySQL.show();


        System.out.println("=====================================");
        System.out.println("Etape MAP");
        System.out.println("=====================================");

        Dataset<Row> dfMap = dfMySQL
                .select("nom_serveur", "region_serveur", "statut_serveur")
                .filter(dfMySQL.col("region_serveur").isNotNull());

        dfMap.show(5);


        System.out.println("=====================================");
        System.out.println("Etape REDUCE et SHUFFLE");
        System.out.println("=====================================");

        Dataset<Row> dfReduce = dfMap
                .orderBy("region_serveur", "nom_serveur");

        dfReduce.show(5);

        System.out.println("=====================================");
        System.out.println("Exportation de la data");
        System.out.println("=====================================");

        String cheminExportJSON = "archives_logs_serveurs";

        dfReduce.write()
                .mode(SaveMode.Overwrite)
                .partitionBy("region_serveur")
                .json(cheminExportJSON);

        System.out.println("Export réalisé : " + cheminExportJSON);

        String chemin1ExportJSON = "archives_logs_serveurs_json";

        dfReduce.write()
                .mode(SaveMode.Overwrite)
                .partitionBy("region_serveur")
                .json(chemin1ExportJSON);

        System.out.println("Export réalisé : " + chemin1ExportJSON);

        System.out.println("Succès.");

        spark.stop();
    }
}