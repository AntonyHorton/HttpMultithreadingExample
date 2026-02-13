package ru.anokhin.HttpExample;

public class HttpServerRunner {
    public static void main(String[] args) {
        HttpServer server = new HttpServer(8082,100);
        server.run();
    }
}
