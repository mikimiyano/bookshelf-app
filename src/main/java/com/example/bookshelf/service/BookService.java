package com.example.bookshelf.service;

import com.example.bookshelf.entity.Book;
import com.example.bookshelf.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 本に関するビジネスロジックを提供するサービスクラス。
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true) // デフォルトは読み取り専用でパフォーマンス最適化
public class BookService {

    private final BookRepository bookRepository;

    /**
     * 全ての本を取得する。
     *
     * @return 全ての本のリスト
     */
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    /**
     * IDで本を検索する。
     *
     * @param id 検索する本のID
     * @return 本が見つかった場合はOptionalに包まれた本、見つからない場合は空のOptional
     */
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    /**
     * 本を保存する（新規登録または更新）。
     *
     * @param book 保存する本
     * @return 保存された本（IDが設定される）
     */
    @Transactional // 書き込み操作なのでreadOnly=falseを指定
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    /**
     * IDで本を削除する。
     *
     * @param id 削除する本のID
     */
    @Transactional // 書き込み操作なのでreadOnly=falseを指定
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }

    /**
     * タイトルで本を検索する。
     *
     * @param title 検索するタイトル（部分一致）
     * @return マッチした本のリスト
     */
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    /**
     * 著者名で本を検索する。
     *
     * @param author 検索する著者名（部分一致）
     * @return マッチした本のリスト
     */
    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }
}
