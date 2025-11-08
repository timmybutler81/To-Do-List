package com.butlert.todolistmanager.utils;

import com.butlert.todolistmanager.entity.Task;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Validator {

    public Validator() {

    }

    public boolean validateTask(Task task) {

        if (!stringValidator(task.getTaskName())) {
            return false;
        }

        if (task.getTaskName() == null) {
            return false;
        }

        LocalDate localDate = task.getDueDate();

        if (localDate == null) {
            return false;
        }

        return true;
    }

    public boolean stringValidator(String string) {
        if (string == null) {
            System.out.println("Name cannot be empty");
            return false;
        }

        if (!string.matches("[a-zA-Z. ]+")) {
            System.out.println("Name can only contain letters, spaces and periods.");
            return false;
        }

        return true;
    }

    public boolean validateIdFormat(String id) {

        try {
            Integer.parseInt(id);
        } catch (NumberFormatException numberFormatException) {
            System.out.println("You can only enter numbers. Please try again.");
            return false;
        }
        return true;
    }

    public boolean dateValidator(String dateString) {
        if (dateString == null) {
            System.out.println("Date cannot be null");
            return false;
        }
        try {
            LocalDate date = LocalDate.parse(dateString);
            if (date.isBefore(LocalDate.now())) {
                System.out.println("Date cannot be in the past\n");
                return false;
            }
            return true;
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd.\n");
            return false;
        }
    }


}

