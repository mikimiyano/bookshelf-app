package com.example.bookshelf.controller;

import com.example.bookshelf.entity.Book;
import com.example.bookshelf.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 本のWeb画面用コントローラー。
 * Thymeleafテンプレートを使用した画面を提供する。
 */
@Controller
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    /**
     * 本の一覧画面を表示する。
     *
     * @param model ビューに渡すモデル
     * @return 一覧画面のテンプレート名
     */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "books/list";
    }

    /**
     * 本の詳細画面を表示する。
     *
     * @param id    表示する本のID
     * @param model ビューに渡すモデル
     * @return 詳細画面のテンプレート名、本が見つからない場合は一覧にリダイレクト
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        return bookService.findById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    return "books/detail";
                })
                // 本が見つからない場合は一覧画面にリダイレクト
                .orElse("redirect:/books");
    }

    /**
     * 新規登録画面を表示する。
     *
     * @param model ビューに渡すモデル
     * @return 登録フォームのテンプレート名
     */
    @GetMapping("/new")
    public String newBook(Model model) {
        // 空のBookオブジェクトをフォームにバインド
        model.addAttribute("book", new Book());
        // フォームを新規登録モードで表示するためのフラグ
        model.addAttribute("isNew", true);
        return "books/form";
    }

    /**
     * 本を新規登録する。
     *
     * @param book               登録する本の情報
     * @param result             バリデーション結果
     * @param model              ビューに渡すモデル
     * @param redirectAttributes リダイレクト先に渡す属性
     * @return 成功時は一覧にリダイレクト、エラー時はフォーム再表示
     */
    @PostMapping
    public String create(@Valid @ModelAttribute Book book,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        // バリデーションエラーがあればフォームを再表示
        if (result.hasErrors()) {
            model.addAttribute("isNew", true);
            return "books/form";
        }
        bookService.save(book);
        // リダイレクト先で表示するフラッシュメッセージを設定
        redirectAttributes.addFlashAttribute("message", "本を登録しました");
        return "redirect:/books";
    }

    /**
     * 編集画面を表示する。
     *
     * @param id    編集する本のID
     * @param model ビューに渡すモデル
     * @return 編集フォームのテンプレート名、本が見つからない場合は一覧にリダイレクト
     */
    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        return bookService.findById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    // フォームを編集モードで表示するためのフラグ
                    model.addAttribute("isNew", false);
                    return "books/form";
                })
                // 本が見つからない場合は一覧画面にリダイレクト
                .orElse("redirect:/books");
    }

    /**
     * 本を更新する。
     *
     * @param id                 更新する本のID
     * @param book               更新内容
     * @param result             バリデーション結果
     * @param model              ビューに渡すモデル
     * @param redirectAttributes リダイレクト先に渡す属性
     * @return 成功時は詳細画面にリダイレクト、エラー時はフォーム再表示
     */
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute Book book,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        // バリデーションエラーがあればフォームを再表示
        if (result.hasErrors()) {
            model.addAttribute("isNew", false);
            return "books/form";
        }
        // URLパスのIDをエンティティに設定して更新対象を明確にする
        book.setId(id);
        bookService.save(book);
        redirectAttributes.addFlashAttribute("message", "本を更新しました");
        return "redirect:/books/" + id;
    }

    /**
     * 本を削除する。
     *
     * @param id                 削除する本のID
     * @param redirectAttributes リダイレクト先に渡す属性
     * @return 一覧画面にリダイレクト
     */
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        bookService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "本を削除しました");
        return "redirect:/books";
    }
}
