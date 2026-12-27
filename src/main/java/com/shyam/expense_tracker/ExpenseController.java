package com.shyam.expense_tracker;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseRepository repository;
    private final AppUserRepository users;

    public ExpenseController(ExpenseRepository repository, AppUserRepository users) {
        this.repository = repository;
        this.users = users;
    }

    @GetMapping
    public List<Expense> getAll(Principal principal) {
        return repository.findByOwnerUsername(principal.getName());
    }

    @PostMapping
    public Expense add(@Valid @RequestBody Expense data, Principal principal) {
        Expense expense = new Expense();
        expense.setOwner(users.findByUsername(principal.getName()).orElseThrow());
        return copyAndSave(data, expense);
    }

    @PutMapping("/{id}")
    public Expense update(@PathVariable Long id, @Valid @RequestBody Expense data,
                          Principal principal) {
        return copyAndSave(data, findMine(id, principal));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Principal principal) {
        repository.delete(findMine(id, principal));
    }

    private Expense findMine(Long id, Principal principal) {
        return repository.findByIdAndOwnerUsername(id, principal.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private Expense copyAndSave(Expense from, Expense to) {
        to.setTitle(from.getTitle());
        to.setAmount(from.getAmount());
        to.setCategory(from.getCategory());
        to.setExpenseDate(from.getExpenseDate());
        return repository.save(to);
    }
}