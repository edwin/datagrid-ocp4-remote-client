# Data Grid OCP4 Remote Client

A Java client application for connecting to Red Hat Data Grid (Infinispan) running on OpenShift Container Platform 4 (OCP4).

## Overview

This project demonstrates how to connect to a Red Hat Data Grid instance running on OpenShift using the HotRod client protocol with SSL/TLS security. It shows basic cache operations such as putting and retrieving data from a remote cache.

## Prerequisites

- Java Development Kit (JDK) 21
- Maven 3.6+
- Access to a Red Hat Data Grid instance running on OpenShift
- Server certificate for SSL connection

## Generate customcacerts Certificate

Before running the application, you need to create a truststore with the server's certificate:

```shell
$ echo "" | openssl s_client -connect cache-2.apps-crc.testing:443 -showcerts 2>/dev/null | openssl x509 -out certfile.cert

$ keytool -import -alias ca -file certfile.cert -keystore customcacerts -storepass changeit
```

Note: Replace `cache-2.apps-crc.testing:443` with your actual Data Grid server hostname and port.

## Configuration

Edit the `Main.java` file to configure the connection to your Data Grid server:

```
ConfigurationBuilder builder = new ConfigurationBuilder();
builder
        .addServer()
        .host("xxxx") // Replace with your Data Grid server hostname
        .port(443)    // Replace with your Data Grid server port
    .security()
        .authentication()
        .username("xxxx") // Replace with your username
        .password("xxxx") // Replace with your password
        .saslMechanism("DIGEST-MD5")
    .ssl()
        .enable()
        .trustStoreFileName("customcacerts") // Path to your truststore file
        .trustStorePassword("xxxx".toCharArray()) // Replace with your truststore password
        .trustStoreType("JKS")
        .hostnameValidation(false)
        .clientIntelligence(ClientIntelligence.BASIC);
```

## Building the Project

To build the project, run:

```shell
mvn clean package
```

## Running the Application

After building, you can run the application with:

```shell
java -cp target/datagrid-ocp4-remote-client-1.0-SNAPSHOT.jar com.edw.Main
```

## Usage Examples

The sample application demonstrates:

1. Connecting to a remote Data Grid server with SSL and authentication
2. Putting data into a cache
3. Retrieving data from a cache

Example output:
```
Connected to Infinispan server
Start adding Data
get Data
the value of the key is: world
```

## Dependencies

- Infinispan HotRod Client (version 16.0.1)

## Data Grid Configuration
```yaml
apiVersion: infinispan.org/v1
kind: Infinispan
metadata:
  name: example-infinispan
  namespace: cache
spec:
  security:
    endpointAuthentication: true
    endpointEncryption:
      certSecretName: example-infinispan-cert-secret
      certServiceName: service.beta.openshift.io
      clientCert: None
      type: Service
    endpointSecretName: example-infinispan-generated-secret
  expose:
    host: cache-2.apps-crc.testing
    type: Route
  replicas: 1
```

```yaml
apiVersion: infinispan.org/v2alpha1
kind: Cache
metadata:
  name: test-cache
  namespace: cache
spec:
  clusterName: example-infinispan
  name: test
  template: |
    <distributed-cache name="test" owners="2">
      <encoding>
        <key media-type="text/plain" />
        <value media-type="text/plain" />
      </encoding>
    </distributed-cache>
```

## Author

Muhammad Edwin < edwin at redhat dot com >