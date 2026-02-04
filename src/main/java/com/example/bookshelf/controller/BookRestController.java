package com.example.bookshelf.controller;

import com.example.bookshelf.entity.Book;
import com.example.bookshelf.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 本のREST APIコントローラー。
 * JSON形式でデータをやり取りする。
 */
@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {

    private final BookService bookService;

    /**
     * 全ての本を取得する。
     *
     * @return 全ての本のリスト
     */
    @GetMapping
    public List<Book> getAll() {
        return bookService.findAll();
    }

    /**
     * IDで本を取得する。
     *
     * @param id 取得する本のID
     * @return 本が見つかった場合は200 OK、見つからない場合は404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return bookService.findById(id)
                .map(ResponseEntity::ok)
                // 本が見つからない場合は404を返す
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 新しい本を登録する。
     *
     * @param book 登録する本の情報
     * @return 登録された本（201 Created）
     */
    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody Book book) {
        Book savedBook = bookService.save(book);
        // 新規作成なので201 Createdを返す
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    /**
     * 本を更新する。
     *
     * @param id   更新する本のID
     * @param book 更新内容
     * @return 更新された本（200 OK）、見つからない場合は404 Not Found
     */
    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @Valid @RequestBody Book book) {
        return bookService.findById(id)
                .map(existingBook -> {
                    // URLパスのIDをエンティティに設定して更新対象を明確にする
                    book.setId(id);
                    return ResponseEntity.ok(bookService.save(book));
                })
                // 本が見つからない場合は404を返す
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 本を削除する。
     *
     * @param id 削除する本のID
     * @return 削除成功時は204 No Content、見つからない場合は404 Not Found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return bookService.findById(id)
                .map(book -> {
                    bookService.deleteById(id);
                    // 削除成功時はボディなしの204を返す
                    return ResponseEntity.noContent().<Void>build();
                })
                // 本が見つからない場合は404を返す
                .orElse(ResponseEntity.notFound().build());
    }
}
