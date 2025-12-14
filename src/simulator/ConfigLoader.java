package simulator;

import java.io.*;
import java.util.*;

/**
 * Very small key=value parser. Comments with # allowed.
 */
public class ConfigLoader {

    public static Properties load(String path) throws IOException {
        Properties p = new Properties();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            int ln = 0;
            while ((line = br.readLine()) != null) {
                ln++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                int eq = line.indexOf('=');
                if (eq < 0) throw new IOException("Malformed line " + ln + " in config");
                String k = line.substring(0, eq).trim();
                String v = line.substring(eq + 1).trim();
                p.setProperty(k, v);
            }
        }
        return p;
    }
}
