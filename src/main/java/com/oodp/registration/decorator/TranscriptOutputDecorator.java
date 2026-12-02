package com.oodp.registration.decorator;

import com.oodp.registration.view.TranscriptOutput;

import java.util.Objects;

public abstract class TranscriptOutputDecorator implements TranscriptOutput {
    protected final TranscriptOutput wrappedOutput;

    protected TranscriptOutputDecorator(TranscriptOutput wrappedOutput) {
        this.wrappedOutput = Objects.requireNonNull(wrappedOutput, "wrappedOutput cannot be null");
    }
}
