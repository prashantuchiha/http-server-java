package com.prashant;


import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import com.prashant.config.Configuration;
import com.prashant.config.ConfigurationManager;
import com.prashant.core.ServerListenerThread;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hello world!
 *
 */
public class HttpServer 
{
    private final static Logger LOGGER = LoggerFactory.getLogger(HttpServer.class);
    public static void main( String[] args )
    {
        LOGGER.info( "Hello World!" );

        ConfigurationManager.getInstance().loadConfigurationFile("src/main/resources/http.json");
        Configuration conf = ConfigurationManager.getInstance().getConfiguration();
        LOGGER.info("Using port: " + conf.getPort());
        LOGGER.info("Using webroot: "+ conf.getWebroot());

        try {
            ServerListenerThread serverListenerThread = new ServerListenerThread(conf.getPort(), conf.getWebroot());
            serverListenerThread.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
