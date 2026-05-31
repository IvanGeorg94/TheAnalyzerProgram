import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Очереди для трёх анализаторов (символы a, b, c)
        BlockingQueue<String> queueA = new ArrayBlockingQueue<>(100);
        BlockingQueue<String> queueB = new ArrayBlockingQueue<>(100);
        BlockingQueue<String> queueC = new ArrayBlockingQueue<>(100);

        // Создаём анализаторы
        AnalyzerTask analyzerA = new AnalyzerTask(queueA, 'a');
        AnalyzerTask analyzerB = new AnalyzerTask(queueB, 'b');
        AnalyzerTask analyzerC = new AnalyzerTask(queueC, 'c');

        // Запускаем потоки анализаторов
        Thread threadA = new Thread(analyzerA);
        Thread threadB = new Thread(analyzerB);
        Thread threadC = new Thread(analyzerC);
        threadA.start();
        threadB.start();
        threadC.start();

        // Запускаем генератор
        GeneratorTask generator = new GeneratorTask(queueA, queueB, queueC);
        Thread generatorThread = new Thread(generator);
        generatorThread.start();

        // Ждём завершения генератора
        generatorThread.join();

        // Ждём завершения анализаторов (после получения poison pill)
        threadA.join();
        threadB.join();
        threadC.join();

        // Выводим результаты
        System.out.println("Строка с максимальным количеством 'a':");
        System.out.println(analyzerA.getBestString());
        System.out.println("Количество 'a': " + analyzerA.getMaxCount());

        System.out.println("\nСтрока с максимальным количеством 'b':");
        System.out.println(analyzerB.getBestString());
        System.out.println("Количество 'b': " + analyzerB.getMaxCount());

        System.out.println("\nСтрока с максимальным количеством 'c':");
        System.out.println(analyzerC.getBestString());
        System.out.println("Количество 'c': " + analyzerC.getMaxCount());
    }
}