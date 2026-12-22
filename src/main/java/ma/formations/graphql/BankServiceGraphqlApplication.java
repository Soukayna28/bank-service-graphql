package ma.formations.graphql;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ma.formations.graphql.service.*;
import ma.formations.graphql.dtos.customer.*;
import ma.formations.graphql.dtos.bankaccount.*;
import ma.formations.graphql.dtos.transaction.*;
@SpringBootApplication
public class BankServiceGraphqlApplication {public static void main(String[] args){SpringApplication.run(BankServiceGraphqlApplication.class,args);}
@Bean
CommandLineRunner initDataBase(ICustomerService customerService,
                               IBankAccountService bankAccountService,
                               ITransactionService transactionService) {

    return args -> {
        customerService.createCustomer(AddCustomerRequest.builder().
                username("user1").
                identityRef("A100").
                firstname("FIRST_NAME1").
                lastname("LAST_NAME1").
                build());

        bankAccountService.saveBankAccount(AddBankAccountRequest.builder().
                rib("RIB_1").
                amount(1000000d).
                customerIdentityRef("A100").
                build());
        bankAccountService.saveBankAccount(AddBankAccountRequest.builder().
                rib("RIB_11").
                amount(2000000d).
                customerIdentityRef("A100").
                build());

        customerService.createCustomer(AddCustomerRequest.builder().
                username("user2").
                identityRef("A200").
                firstname("FIRST_NAME2").
                lastname("LAST_NAME2").
                build());

        bankAccountService.saveBankAccount(AddBankAccountRequest.builder().
                rib("RIB_2").
                amount(2000000d).
                customerIdentityRef("A200").
                build());


        customerService.createCustomer(AddCustomerRequest.builder().
                username("user3").
                identityRef("A900").
                firstname("FIRST_NAME9").
                lastname("LAST_NAME9").
                build());

        bankAccountService.saveBankAccount(AddBankAccountRequest.builder().
                rib("RIB_9").
                amount(-25000d).
                customerIdentityRef("A900").
                build());


        customerService.createCustomer(AddCustomerRequest.builder().
                username("user4").
                identityRef("A800").
                firstname("FIRST_NAME8").
                lastname("LAST_NAME8").
                build());

        bankAccountService.saveBankAccount(AddBankAccountRequest.builder().
                rib("RIB_8").
                amount(0.0).
                customerIdentityRef("A800").
                build());

        transactionService.wiredTransfer(AddWirerTransferRequest.builder().
                ribFrom("RIB_1").
                ribTo("RIB_2").
                amount(10000.0).
                username("user1").
                build());

        transactionService.wiredTransfer(AddWirerTransferRequest.builder().
                ribFrom("RIB_1").
                ribTo("RIB_9").
                amount(20000.0).
                username("user1").
                build());

        transactionService.wiredTransfer(AddWirerTransferRequest.builder().
                ribFrom("RIB_1").
                ribTo("RIB_8").
                amount(500.0).
                username("user1").
                build());


        transactionService.wiredTransfer(AddWirerTransferRequest.builder().
                ribFrom("RIB_2").
                ribTo("RIB_11").
                amount(300.0).
                username("user2").
                build());
    };
}
}
