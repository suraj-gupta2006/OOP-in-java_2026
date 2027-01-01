package Unit8;

/*Lab 1: Singleton Pattern
Question
Implement a Configuration class using the Singleton pattern.
The class must have a private constructor, a private static
instance, and a public static getInstance() method.
Demonstrate in main that calling getInstance()
twice returns the same object reference.
*/
class Configuration {
 private static Configuration instance;
 private String appName;
 private Configuration() {
  appName = "Payroll System";
 }
 public static Configuration getInstance() {
  if (instance == null) {
   instance = new Configuration();
  }
  return instance;
 }
 public String getAppName() {
  return appName;
 }
}

public class SingletonDemo {
 public static void main(String[] args) {
  System.out.println("Suraj Gupta");
  Configuration config1 = Configuration.getInstance();
  Configuration config2 = Configuration.getInstance();

  System.out.println("Config 1 app name: " + config1.getAppName());
  System.out.println("Config 2 app name: " + config2.getAppName());
  System.out.println("Same object? " + (config1 == config2));
 }
}
