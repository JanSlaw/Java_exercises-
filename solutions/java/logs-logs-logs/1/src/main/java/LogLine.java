public class LogLine {
String logLine;
    public LogLine(String logLine) {
    this.logLine = logLine;
    }

    public LogLevel getLogLevel() {
        String[] myArray = logLine.split("[\\[\\]:]");
        switch (myArray[1]) {
            case "TRC":
                return LogLevel.TRACE;
            case "DBG":
                return LogLevel.DEBUG;
            case "INF":
                return LogLevel.INFO;
            case "WRN":
                return LogLevel.WARNING;
            case "ERR":
                return LogLevel.ERROR;
            case "FTL": 
                return LogLevel.FATAL;
            default:
                    return LogLevel.UNKNOWN;
         
        }
    }

    public String getOutputForShortLog() {
        String[] myArray = logLine.split(":\\s*");
        return getLogLevel().getNumberOfLine() + ":"+ myArray[1];
        
    }
}
