package com.example.bookshelf.repository;

import com.example.bookshelf.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 本エンティティのリポジトリ。
 * JpaRepositoryを継承し、基本的なCRUD操作を提供する。
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * タイトルで部分一致検索する（大文字小文字を区別しない）。
     *
     * @param title 検索するタイトル文字列
     * @return マッチした本のリスト
     */
    List<Book> findByTitleContainingIgnoreCase(String title);

    /**
     * 著者名で部分一致検索する（大文字小文字を区別しない）。
     *
     * @param author 検索する著者名
     * @return マッチした本のリスト
     */
    List<Book> findByAuthorContainingIgnoreCase(String author);
}
