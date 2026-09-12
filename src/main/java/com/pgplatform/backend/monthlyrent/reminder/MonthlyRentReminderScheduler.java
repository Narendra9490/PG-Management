package com.pgplatform.backend.monthlyrent.reminder;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.pgplatform.backend.monthlyrent.entity.MonthlyRent;
import com.pgplatform.backend.monthlyrent.enums.MonthlyRentStatus;
import com.pgplatform.backend.monthlyrent.repository.MonthlyRentRepository;
import com.pgplatform.backend.whatsapp.service.WhatsAppService;

@Component
public class MonthlyRentReminderScheduler {

    @Autowired
    private MonthlyRentRepository monthlyRentRepository;

    @Autowired
    private WhatsAppService whatsAppService;


    // =========================================================
    // CHECK RENT DUE IN 3 DAYS
    // Runs every day at 9:00 AM
    // =========================================================

    @Scheduled(cron = "0 0 9 * * *")
    public void checkRentDueInThreeDays() {

        LocalDate today = LocalDate.now();

        LocalDate reminderDate = today.plusDays(3);

        List<MonthlyRent> rents =
                monthlyRentRepository
                        .findByStatusIn(
                                Arrays.asList(
                                        MonthlyRentStatus.PENDING,
                                        MonthlyRentStatus.PARTIAL
                                )
                        );

        for (MonthlyRent rent : rents) {

            if (rent.getDueDate() == null) {
                continue;
            }

            if (rent.getDueDate().equals(reminderDate)) {

                sendWhatsAppReminder(rent);
            }
        }
    }
    
 // =========================================================
 // TEMPORARY TEST METHOD
 // Runs every minute
 // =========================================================

 @Scheduled(fixedRate = 60000)
 public void testRentReminder() {

     System.out.println(
             "=============================================="
     );

     System.out.println(
             "Testing monthly rent reminder scheduler..."
     );

     checkRentDueInThreeDays();

     System.out.println(
             "=============================================="
     );
 }


    // =========================================================
    // SEND WHATSAPP REMINDER
    // =========================================================

    private void sendWhatsAppReminder(
            MonthlyRent rent
    ) {

        String customerName =
                rent.getCustomer().getFullName();

        String mobileNumber =
                rent.getCustomer().getPhoneNumber();

        Double remainingAmount =
                rent.getRentAmount()
                        - rent.getAmountPaid();

        String dueDate =
                rent.getDueDate().toString();

        String pgName =
                rent.getPg().getName();


        whatsAppService.sendRentDueReminder(
                customerName,
                mobileNumber,
                dueDate,
                remainingAmount,
                pgName
        );
    }
}