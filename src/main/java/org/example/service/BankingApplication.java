
package org.example.service;

import io.javalin.Javalin;
import org.example.model.*;

public class BankingApplication {

    private final BankService bankService;
    private Javalin app;

    public BankingApplication(BankService bankService) {
        this.bankService = bankService;
    }

    public static BankingApplication createDefault() {
        return new BankingApplication(new BankService());
    }

    public Javalin start(int port) {
        app = Javalin.create();
        app.get("/accounts", ctx -> ctx.json(bankService.getAccounts()));
        app.post("/accounts", ctx -> {
            CreateAccountRequest req = ctx.bodyAsClass(CreateAccountRequest.class);
            ctx.status(201).json(bankService.createAccount(req));
        });
        app.post("/transfers", ctx -> {
            TransferRequest req = ctx.bodyAsClass(TransferRequest.class);
            ctx.json(bankService.transfer(req));
        });
        app.start(port);
        return app;
    }

    public void stop() { if (app != null) app.stop(); }
    public int port() { return app.port(); }
}
