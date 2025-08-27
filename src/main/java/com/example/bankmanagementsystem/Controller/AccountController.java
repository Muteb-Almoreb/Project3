    package com.example.bankmanagementsystem.Controller;


    import com.example.bankmanagementsystem.API.ApiResponse;
    import com.example.bankmanagementsystem.DTO.AccountDTO;
    import com.example.bankmanagementsystem.DTO.AmountDTO;
    import com.example.bankmanagementsystem.DTO.TransferDTO;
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
        public ResponseEntity<?> create(@AuthenticationPrincipal User user, @RequestBody @Valid AccountDTO dto){
            accountService.createForCustomer(user.getId(), dto);
            return ResponseEntity.status(200).body(new ApiResponse("Account created"));
        }


        @GetMapping("/getMyAccounts")
        public ResponseEntity<?> myAccounts(@AuthenticationPrincipal User user){
            return ResponseEntity.status(200).body(accountService.findAllByUserId(user.getId()));
        }


        @GetMapping("/getOneAccount/{id}")
        public ResponseEntity<?> getOne(@AuthenticationPrincipal User user, @PathVariable Integer id){

            return ResponseEntity.status(200).body(accountService.findReadable(user.getId(), id));
        }


        @PutMapping("/activate/{id}")
        public ResponseEntity<?> activate(@PathVariable Integer id){
            accountService.setActive(id, true);
            return ResponseEntity.status(200).body(new ApiResponse("Account activated"));
        }


        @PutMapping("/block/{id}")
        public ResponseEntity<?> block(@PathVariable Integer id){
            accountService.setActive(id, false);
            return ResponseEntity.status(200).body(new ApiResponse("Account blocked"));
        }


        @PutMapping("/deposit")
        public ResponseEntity<?> deposit(@AuthenticationPrincipal User user, @RequestBody @Valid AmountDTO dto){
            accountService.deposit(user, dto.getAccountId(), dto.getAmount());
            return ResponseEntity.status(200).body(new ApiResponse("Deposited"));
        }


        @PutMapping("/withdraw")
        public ResponseEntity<?> withdraw(@AuthenticationPrincipal User user, @RequestBody @Valid AmountDTO dto){
            accountService.withdraw(user, dto.getAccountId(), dto.getAmount());
            return ResponseEntity.status(200).body(new ApiResponse("Withdrawn"));
        }


        @PostMapping("/transfer")
        public ResponseEntity<?> transfer(@AuthenticationPrincipal User user, @RequestBody @Valid TransferDTO dto){
            accountService.transfer(user, dto.getFromAccountId(), dto.getToAccountId(), dto.getAmount());
            return ResponseEntity.status(200).body(new ApiResponse("Transferred"));
        }


    }
