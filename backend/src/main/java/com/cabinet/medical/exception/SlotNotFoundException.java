package com.cabinet.medical.exception;

public class SlotNotFoundException extends RuntimeException {

    public SlotNotFoundException(Long id) {
        super("Time slot not found with id : " + id);
    }
}
