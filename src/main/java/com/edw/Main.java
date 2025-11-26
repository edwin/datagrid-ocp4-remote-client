package com.edw;

import org.infinispan.client.hotrod.RemoteCache;
import org.infinispan.client.hotrod.RemoteCacheManager;
import org.infinispan.client.hotrod.configuration.ClientIntelligence;
import org.infinispan.client.hotrod.configuration.ConfigurationBuilder;

import java.nio.charset.Charset;

/**
 * <pre>
 *  com.edw.Main
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 26 Nov 2025 17:55
 */

public class Main {

    public static void main(String[] args) {
        new Main().startTesting();
    }

    public Main() {

    }

    private void startTesting() {
        ConfigurationBuilder builder = new ConfigurationBuilder();
        builder
                .addServer()
                .host("xxxx") // url of datagrid
                .port(443)
            .security()
                .authentication()
                .username("xxxx")
                .password("xxxx")
                .saslMechanism("DIGEST-MD5")
            .ssl()
                .enable()
                .trustStoreFileName("customcacerts") // change it with your certificate file
                .trustStorePassword("xxxx".toCharArray())
                .trustStoreType("JKS")
                .hostnameValidation(false)
                .clientIntelligence(ClientIntelligence.BASIC);

        RemoteCacheManager cacheManager = new RemoteCacheManager(builder.build());

        System.out.println("Connected to Infinispan server");

        RemoteCache<String, String> cache = cacheManager.getCache("test"); // get cache named "test"

        System.out.println("Start adding Data");
        cache.put("key", "value");
        cache.put("hello", "world");

        System.out.println("get Data");
        String value = cache.get("hello");

        System.out.println("the value of the key is: " + value + "");

        System.exit(1);
    }

}
