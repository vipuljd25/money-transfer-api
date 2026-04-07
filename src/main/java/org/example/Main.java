
package org.example;

import org.example.service.BankingApplication;

public class Main {
    public static void main(String[] args) {
        BankingApplication app = BankingApplication.createDefault();
        Runtime.getRuntime().addShutdownHook(new Thread(app::stop));
        app.start(7000);
        System.out.println("Running at http://localhost:" + app.port());
    }
}
