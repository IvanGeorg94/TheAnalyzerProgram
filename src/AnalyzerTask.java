import java.util.concurrent.BlockingQueue;

public class AnalyzerTask implements Runnable {
    private final BlockingQueue<String> queue;
    private final char targetChar;
    private int maxCount = 0;
    private String bestString = "";
    private static final String STOP_SIGNAL = "STOP";

    public AnalyzerTask(BlockingQueue<String> queue, char targetChar) {
        this.queue = queue;
        this.targetChar = targetChar;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String text = queue.take();
                if (STOP_SIGNAL.equals(text)) {
                    break;
                }
                int count = countChar(text, targetChar);
                if (count > maxCount) {
                    maxCount = count;
                    bestString = text;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private int countChar(String s, char c) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                count++;
            }
        }
        return count;
    }

    public int getMaxCount() {
        return maxCount;
    }

    public String getBestString() {
        return bestString;
    }
}