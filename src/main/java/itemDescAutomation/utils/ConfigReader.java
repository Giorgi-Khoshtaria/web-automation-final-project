package itemDescAutomation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * კითხულობს src/main/resources/config.properties ფაილს.
 */
public class ConfigReader {

  private static final String FILE = "config.properties";
  private static final Properties properties = new Properties();

  // static ბლოკი ერთხელ სრულდება, კლასის პირველი გამოყენებისას
  static {
    try (InputStream input = ConfigReader.class.getClassLoader()
            .getResourceAsStream(FILE)) {
      if (input == null) {
        throw new IllegalStateException("ვერ ვიპოვე ფაილი: " + FILE);
      }
      properties.load(input);
    } catch (IOException e) {
      throw new IllegalStateException("ვერ წავიკითხე ფაილი: " + FILE, e);
    }
  }

  /**
   * აბრუნებს მნიშვნელობას გასაღებით, მაგ. get("browser").
   * ტერმინალიდან გადაცემულს უპირატესობა აქვს: mvn test -Dbrowser=firefox
   */
  public static String get(String key) {
    String value = System.getProperty(key, properties.getProperty(key));
    if (value == null) {
      throw new IllegalArgumentException(FILE + "-ში არ არის: " + key);
    }
    return value.trim();
  }

  public static int getInt(String key) {
    return Integer.parseInt(get(key));
  }

  public static boolean getBoolean(String key) {
    return Boolean.parseBoolean(get(key));
  }
}