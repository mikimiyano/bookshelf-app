package com.example.bookshelf;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 蔵書管理アプリケーションのエントリーポイント。
 * Spring Bootアプリケーションを起動する。
 */
@SpringBootApplication
public class BookshelfApplication {

    /**
     * アプリケーションのメインメソッド。
     *
     * @param args コマンドライン引数
     */
    public static void main(String[] args) {
        SpringApplication.run(BookshelfApplication.class, args);
    }
}
