package view;

import model.RejectedLine;
import res.Strings;

import java.util.Objects;

public class ExceptionReporter
{
    public void report(final RejectedLine rejectedLine)
    {
        Objects.requireNonNull(rejectedLine, Strings.MESSAGE_REJECTEDLINE_MUST_NOT_BE_NULL);
        System.out.println(rejectedLine);
    }
}
