package model;

import res.Strings;

public class RejectedLine
{
    private final String line;
    private final String reason;

    public RejectedLine (final String line,
                         final String reason)
    {
        this.line   = line;
        this.reason = reason;
    }

    @Override
    public String toString()
    {
        return String.format(Strings.CONSOLE_OUTPUT_REJECTEDLINE_FORMAT, this.line, this.reason);
    }

    /*----------- Getter -----------*/

    public String getLine()
    {
        return this.line;
    }

    public String getReason()
    {
        return this.reason;
    }
}