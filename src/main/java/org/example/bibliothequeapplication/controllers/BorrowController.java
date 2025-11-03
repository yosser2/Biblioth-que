package org.example.bibliothequeapplication.controllers;

import org.example.bibliothequeapplication.entities.Borrow;
import org.example.bibliothequeapplication.iservices.IBorrowService;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/borrows")
@AllArgsConstructor
public class BorrowController {
    private final IBorrowService borrowService;

    @PostMapping("/borrow")
    public Borrow borrowBook(@RequestBody Map<String, Object> request) {
        Long bookId = Long.valueOf(request.get("bookId").toString());
        Long memberId = Long.valueOf(request.get("memberId").toString());
        LocalDate borrowDate = request.get("borrowDate") != null 
            ? LocalDate.parse(request.get("borrowDate").toString())
            : LocalDate.now();
        
        return borrowService.borrowBook(bookId, memberId, borrowDate, null);
    }

    @PostMapping("/return/{borrowId}")
    public Borrow returnBook(
            @PathVariable Long borrowId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate) {
        return borrowService.returnBook(borrowId, returnDate);
    }

    @PostMapping("/return")
    public Borrow returnBookByMemberAndBook(@RequestBody Map<String, Object> request) {
        Long memberId = Long.valueOf(request.get("memberId").toString());
        Long bookId = Long.valueOf(request.get("bookId").toString());
        LocalDate returnDate = request.get("returnDate") != null 
            ? LocalDate.parse(request.get("returnDate").toString())
            : LocalDate.now();
        
        return borrowService.returnBookByMemberAndBook(memberId, bookId, returnDate);
    }

    @GetMapping("/all")
    public List<Borrow> getAllBorrows() {
        return borrowService.getAllBorrows();
    }

    @GetMapping("/get/{id}")
    public Borrow getBorrowById(@PathVariable Long id) {
        return borrowService.getBorrowById(id);
    }

    @GetMapping("/member/{memberId}")
    public List<Borrow> getBorrowsByMember(@PathVariable Long memberId) {
        return borrowService.getBorrowsByMember(memberId);
    }

    @GetMapping("/member/{memberId}/active")
    public List<Borrow> getActiveBorrowsByMember(@PathVariable Long memberId) {
        return borrowService.getActiveBorrowsByMember(memberId);
    }

    @GetMapping("/book/{bookId}")
    public List<Borrow> getBorrowsByBook(@PathVariable Long bookId) {
        return borrowService.getBorrowsByBook(bookId);
    }
}

