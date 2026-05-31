import java.util.Objects;
import java.util.Random;
import java.util.concurrent.BlockingQueue;

public class GeneratorTask implements Runnable {
    private static final int TEXT_COUNT = 10_000;
    private static final int TEXT_LENGTH = 100_000;
    private static final String LETTERS = "abc";
    private static final String STOP_SIGNAL = "STOP";

    private final BlockingQueue<String> queueA;
    private final BlockingQueue<String> queueB;
    private final BlockingQueue<String> queueC;

    public GeneratorTask(BlockingQueue<String> queueA,
                         BlockingQueue<String> queueB,
                         BlockingQueue<String> queueC) {
        this.queueA = Objects.requireNonNull(queueA, "queueA не может быть null");
        this.queueB = Objects.requireNonNull(queueB, "queueB не может быть null");
        this.queueC = Objects.requireNonNull(queueC, "queueC не может быть null");
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < TEXT_COUNT; i++) {
                String text = generateText(LETTERS, TEXT_LENGTH);
                queueA.put(text);
                queueB.put(text);
                queueC.put(text);
            }
            // Сигнал остановки (не null!)
            queueA.put(STOP_SIGNAL);
            queueB.put(STOP_SIGNAL);
            queueC.put(STOP_SIGNAL);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }
}