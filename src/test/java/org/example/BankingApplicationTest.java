
package org.example;

import okhttp3.*;
import org.example.service.BankingApplication;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class BankingApplicationTest {

    static BankingApplication app;
    static OkHttpClient client = new OkHttpClient();

    @BeforeAll
    static void setup() {
        app = BankingApplication.createDefault();
        app.start(7005);
    }

    @AfterAll
    static void tearDown() {
        app.stop();
    }

    @Test
    void testTransfer() throws Exception {
        String create1 = "{\"id\":\"A1\",\"initialBalance\":100}";
        String create2 = "{\"id\":\"A2\",\"initialBalance\":50}";

        client.newCall(new Request.Builder().url("http://localhost:7005/accounts")
                .post(RequestBody.create(create1, MediaType.parse("application/json"))).build()).execute();

        client.newCall(new Request.Builder().url("http://localhost:7005/accounts")
                .post(RequestBody.create(create2, MediaType.parse("application/json"))).build()).execute();

        String transfer = "{\"fromAccountId\":\"A1\",\"toAccountId\":\"A2\",\"amount\":40}";
        Response res = client.newCall(new Request.Builder().url("http://localhost:7005/transfers")
                .post(RequestBody.create(transfer, MediaType.parse("application/json"))).build()).execute();

        assertEquals(200, res.code());
    }
