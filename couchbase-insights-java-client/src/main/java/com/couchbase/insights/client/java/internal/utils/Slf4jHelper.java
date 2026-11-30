/*
 * Copyright 2026 Couchbase, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.couchbase.insights.client.java.internal.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Slf4jHelper {

  private Slf4jHelper() {
  }

  public static void warnIfMissingSlf4jProvider() {
    String loggerFactoryClassName = LoggerFactory.getILoggerFactory().getClass().getName();
    boolean missingSlf4jprovider = loggerFactoryClassName.equals("org.slf4j.helpers.NOPLoggerFactory");

    if (missingSlf4jprovider) {
      String slf4jVersion = "2.0.20";
      System.err.printf(
        "WARN: The Couchbase JVM SDKs use SLF4J for logging, but there does not appear to be an SLF4J provider on the class path.%n" +
          "To see log messages from the Couchbase SDKs, please add an SLF4J provider as a dependency of your project.%n" +
          "If you're using Maven, a simple way to enable basic logging is to add these dependencies to your POM:%n" +
          "    <dependency>%n" +
          "        <groupId>org.slf4j</groupId>%n" +
          "        <artifactId>slf4j-api</artifactId>%n" +
          "        <version>" + slf4jVersion + "</version>%n" +
          "    </dependency>%n" +
          "    <dependency>%n" +
          "        <groupId>org.slf4j</groupId>%n" +
          "        <artifactId>slf4j-simple</artifactId>%n" +
          "        <version>" + slf4jVersion + "</version>%n" +
          "    </dependency>%n" +
          "Or if you're using Gradle, add these to your dependencies section:%n" +
          "    implementation(\"org.slf4j:slf4j-api:" + slf4jVersion + "\")%n" +
          "    implementation(\"org.slf4j:slf4j-simple:" + slf4jVersion + "\")%n" +
          "If you see this warning even though there's an SLF4J provider on the class path,%n" +
          "it may be due to an `slf4j-api` version mismatch; try adding an explicit dependency%n" +
          "on the version of `slf4j-api` required by your selected provider.%n" +
          "To learn more about SLF4J providers, see https://www.slf4j.org/manual.html#swapping%n" +
          "%n"
      );
    }
  }
}
