package com.the_boys.mini_banck.controller;

import com.the_boys.mini_banck.dto.TransactionResponseDTO;
import com.the_boys.mini_banck.dto.TransferRequestDTO;
import com.the_boys.mini_banck.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponseDTO transfer(@Valid @RequestBody TransferRequestDTO request) {
        return transactionService.transfer(request);
    }


}
