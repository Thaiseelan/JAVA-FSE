
class Logger {
    private static Logger log;
    private Logger() {
        System.out.println("Logger object created");
    }
    public static Logger getLogger() {
        if(log == null) {
            log = new Logger();
        }
        return log;
    }
    public void log(String message) {
        System.out.println(message);
    }
}


public class SingletonPattern {

    public static void main(String[] args) {
        Logger log1 = Logger.getLogger();
        Logger log2 = Logger.getLogger();
        log1.log("First Log message");
        log2.log("Second Log message");
        if(log1 == log2) {
            System.out.println("Both instances are the same");
        } else {
            System.out.println("Both instances are different");
        }
    }
}