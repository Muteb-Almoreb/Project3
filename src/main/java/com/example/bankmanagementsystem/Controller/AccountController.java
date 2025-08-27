    package com.example.bankmanagementsystem.Controller;


    import com.example.bankmanagementsystem.API.ApiResponse;
    import com.example.bankmanagementsystem.DTO.AccountDTO;
    import com.example.bankmanagementsystem.DTO.AmountDTO;
    import com.example.bankmanagementsystem.DTO.TransferDTO;
    import com.example.bankmanagementsystem.Model.Customer;
    import com.example.bankmanagementsystem.Model.User;
    import com.example.bankmanagementsystem.Service.AccountService;
    import jakarta.validation.Valid;
    import lombok.RequiredArgsConstructor;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.core.annotation.AuthenticationPrincipal;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/v1/account")
    @RequiredArgsConstructor
    public class AccountController {



        private final AccountService accountService;


        @PostMapping("/create")
        public ResponseEntity<?> create(@AuthenticationPrincipal Customer customer, @RequestBody @Valid AccountDTO dto){
            accountService.createForCustomer(customer.getId(), dto);
            return ResponseEntity.status(200).body(new ApiResponse("Account created"));
        }


        @GetMapping("/getMyAccounts")
        public ResponseEntity<?> myAccounts(@AuthenticationPrincipal Customer customer){
            return ResponseEntity.status(200).body(accountService.findAllByUserId(customer.getId()));
        }


        @GetMapping("/getOneAccount/{id}")
        public ResponseEntity<?> getOne(@AuthenticationPrincipal Customer customer, @PathVariable Integer id){

            return ResponseEntity.status(200).body(accountService.findReadable(customer.getId(), id));
        }


        @PutMapping("/activate/{id}")
        public ResponseEntity<?> activate(@PathVariable Integer id){
            accountService.setActive(id);
            return ResponseEntity.status(200).body(new ApiResponse("Account activated"));
        }


        @PutMapping("/block/{id}")
        public ResponseEntity<?> block(@PathVariable Integer id){
            accountService.setNotActive(id);
            return ResponseEntity.status(200).body(new ApiResponse("Account blocked"));
        }


        @PutMapping("/deposit")
        public ResponseEntity<?> deposit(@RequestBody @Valid AmountDTO dto){
            accountService.deposit(dto.getAccountId(), dto.getAmount());
            return ResponseEntity.status(200).body(new ApiResponse("Deposited"));
        }


        @PutMapping("/withdraw")
        public ResponseEntity<?> withdraw(@RequestBody @Valid AmountDTO dto){
            accountService.withdraw( dto.getAccountId(), dto.getAmount());
            return ResponseEntity.status(200).body(new ApiResponse("Withdrawn"));
        }


        @PostMapping("/transfer")
        public ResponseEntity<?> transfer(@RequestBody @Valid TransferDTO dto){
            accountService.transfer(dto.getFromAccountId(), dto.getToAccountId(), dto.getAmount());
            return ResponseEntity.status(200).body(new ApiResponse("Transferred"));
        }


    }
