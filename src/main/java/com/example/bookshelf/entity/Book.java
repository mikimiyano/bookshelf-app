package com.example.bookshelf.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

/**
 * 本を表すエンティティクラス。
 * データベースのbooksテーブルにマッピングされる。
 */
@Entity
@Table(name = "books")
@Data               // Lombokでgetter/setter/toString/equals/hashCodeを自動生成
@NoArgsConstructor  // 引数なしコンストラクタ（JPAで必須）
@AllArgsConstructor // 全フィールドコンストラクタ（テスト等で便利）
public class Book {

    /**
     * 本の一意識別子。データベースで自動採番される。
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 本のタイトル。必須項目。
     */
    @NotBlank(message = "タイトルは必須です")
    @Size(max = 255, message = "タイトルは255文字以内で入力してください")
    @Column(nullable = false)
    private String title;

    /**
     * 著者名。必須項目。
     */
    @NotBlank(message = "著者は必須です")
    @Size(max = 255, message = "著者は255文字以内で入力してください")
    @Column(nullable = false)
    private String author;

    /**
     * 出版日。
     */
    @Column(name = "published_date")
    private LocalDate publishedDate;

    /**
     * 本の説明・概要。
     */
    @Size(max = 2000, message = "説明は2000文字以内で入力してください")
    @Column(length = 2000)
    private String description;
}
