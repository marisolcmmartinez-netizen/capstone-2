package com.pluralsight;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    public void saveReceipt(Order finishedOrder) {
        LocalDateTime orderTime = LocalDateTime.now();
        DateTimeFormatter fileNameFormat = DateTimeFormatter.ofPattern("MM-dd-yyyy_hh-mm-ss_a");
        String receiptFileName = "src/main/resources/receipts/" + orderTime.format(fileNameFormat) + ".txt";

        try {
            FileWriter receiptFileWriter = new FileWriter(receiptFileName);
            BufferedWriter receiptLineWriter = new BufferedWriter(receiptFileWriter);

            DateTimeFormatter receiptDateFormat =DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
            receiptLineWriter.write("==== Taqueria El Sol =====\n");
            receiptLineWriter.write("Date: " + orderTime.format(receiptDateFormat) + "\n");

            for (OrderItem currentItem : finishedOrder.getItemsOnOrder()) {
                String receiptLine = String.format("+ %s - $%.2f\n",
                currentItem.getDescription(),
                currentItem.getPrice());
                receiptLineWriter.write(receiptLine);
            }
            receiptLineWriter.write(String.format("TOTAL: $%.2f\n" , finishedOrder.getTotal()));
            receiptLineWriter.close();
            System.out.println("Receipt saved: " + receiptFileName);
        } catch (IOException e) {
            System.out.println("Could not save receipt.");
        }
    }


}
