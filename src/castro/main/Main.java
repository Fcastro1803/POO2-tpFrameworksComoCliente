package castro.main;

import castro.framework.MenuFramework;

public class Main {
    public static void main(String[] args) {
        String pathConfig = "config.properties";
        if (args.length > 0) {
            pathConfig = args[0];
        }
        MenuFramework framework = new MenuFramework(pathConfig);
        framework.iniciar();
    }
}