package com.oodp.registration.decorator;

import com.oodp.registration.domain.Student;
import com.oodp.registration.view.TranscriptOutput;

public final class HonorStudentTranscriptDecorator extends TranscriptOutputDecorator {
    public HonorStudentTranscriptDecorator(TranscriptOutput wrappedOutput) {
        super(wrappedOutput);
    }

    @Override
    public String render(Student student) {
        return "*** HONOR STUDENT ***\n" + wrappedOutput.render(student);
    }
}
