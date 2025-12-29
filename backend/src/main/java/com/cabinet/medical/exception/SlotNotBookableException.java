package com.cabinet.medical.exception;

public class SlotNotBookableException extends RuntimeException {

    public SlotNotBookableException() {
        super("The selected time slot is not bookable");
    }

    public SlotNotBookableException(String message) {
        super(message);
    }
}
