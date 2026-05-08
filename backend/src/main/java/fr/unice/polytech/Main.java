package fr.unice.polytech;


import fr.unice.polytech.api.Gateway;
import fr.unice.polytech.api.router.CustomerRouter;
import fr.unice.polytech.api.router.OrderRouter;
import fr.unice.polytech.utils.logger.LogLevel;
import fr.unice.polytech.utils.logger.Logger;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        Set<String> argSet = new HashSet<>(Arrays.asList(args));
        if(argSet.contains("-v")) {
            Logger.setLevel(LogLevel.VERBOSE);
        }
        if(argSet.contains("--verbose-all")) {
            Logger.setLevel(LogLevel.VERBOSE_ALL);
        }
        Gateway gateway = new Gateway();
        gateway.start();
    }
}
