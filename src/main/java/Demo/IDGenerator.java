package Demo;

import java.io.IOException;
import java.util.Locale;

import temps.TemperatureSeries;

public class IDGenerator {
    private static int id = 0;
    private static final IDGenerator idg = new IDGenerator();

    private IDGenerator() { } // private, ei siis voi käyttää luokan ulkopuolelta

    public static IDGenerator getIDGenerator() { // tällä pyydetään viittaus ainokaiseen
        return idg;
    }

    public int nextID() {
        return ++id;
    }

    public int getLastId() {
        return id;
    }

}
//ROW Label apumetodi rivin otsikolle
public static String rowLabel(int checked) {
    if(checked >= 1_000_000) {
        return String.format(Locale.ROOT, "%.1fM", checked / 1_000_000);
    }   
    if (checked > 1_000) {
        return (checked / 1_000) + "k";
    }
    return Integer.toString(Math.max(checked, 0));
}
//Apumetodi prosentin kirjoittamiseen
public static int percent(int checked, int total) {
    //Nolla tai sata, jos on väliltä otetaan arvio vain kokonaislukuma
    // Ja truncate desimaalit pois eli ei pyöristystä
    if(total <= 0 || checked <= 0) {
        return 0;
    }
    if(checked >= total) {
        return 100;
    }
    return (int)((long)checked * 100 / total);
}
//Apumetodi rivin kirjoittamiseen
private static String line(String city, int checked, int total, double average) {
    int filled = checked <= 0 ? 0 : temperatureBarLength(average);
    String bar = "#". repeat(filled) + "-".repeat(BAD_WIDTH - filled);
    return String.format(Locale, ROOT, "x-10s |%s|%5.1f°C %4s %3%%", 
    city, bar, average, rowLabel(checked), 100);

}

/**
     * Runs the full live chart. Both cities process
     * {@link TemperatureSeries#LIVE_ROWS} readings, which takes about fifteen
     * seconds of wall-clock time.
     *
     * @param redrawDelayMillis pause between frames, in milliseconds
     * @param feedDelayMillis   pause between readings handed to the workers, in
     *                          milliseconds. {@code 0} does not add a feeder delay
     * @return the final frame, drawn after both workers have been joined
     * @throws IOException          if a temperature file cannot be read
     * @throws InterruptedException if the sleep or a join is interrupted
     */
    public static String runChart(long redrawDelayMillis, long feedDelayMillis)
            throws IOException, InterruptedException {
        return runChart(redrawDelayMillis, feedDelayMillis, TemperatureSeries.LIVE_ROWS);
    }
 /**
     * Builds one frame with two temperature bars.
     *
     * <p>
     * The bar length is the running average on the scale
     * {@link #SCALE_MIN}…{@link #SCALE_MAX}, not how many readings are done.
     * Until the first reading ({@code checked == 0}) the bar is empty. The row
     * number and the percent processed are printed after the temperature. The
     * main thread is the only caller; workers do not print.
     *
     * <p>
     * Each line is exactly 80 characters when the city name fits in 10
     * characters and the average fits in five:
     *
     * <pre>
     * Las Palmas |--------------------------------------------------|  0.0°C    0   0%
     * Helsinki   |#####################################-------------| 19.3°C 120k   8%
     * </pre>
     *
     * The city name is padded to 10 characters. The bar is {@link #BAR_WIDTH}
     * characters between two {@code |} marks. Row counts from 1000 upward are
     * printed in thousands ({@code 120k}) and from one million upward with one
     * decimal ({@code 1.5M}). The percent is {@code checked * 100 / total}.
     * A total of {@code 0} is 0%. The average uses one decimal and a dot
     * ({@link java.util.Locale#ROOT}).
     *
     * @param firstCity     label of the first bar
     * @param firstChecked  readings the first worker has processed
     * @param firstTotal    readings the first worker will process
     * @param firstAverage  running average of the first city, in degrees Celsius
     * @param secondCity    label of the second bar
     * @param secondChecked readings the second worker has processed
     * @param secondTotal   readings the second worker will process
     * @param secondAverage running average of the second city, in degrees Celsius
     * @return the two lines separated by {@code \n}, without a trailing newline
     *         and without terminal control codes
     */
    public static String showProgress(
            String firstCity, int firstChecked, int firstTotal, double firstAverage,
            String secondCity, int secondChecked, int secondTotal, double secondAverage) {
        // TODO: build the two-line frame described in the readme and above.
        // An empty bar (checked == 0) is not the same as a 0 °C average.
        return "";
    }
/**
     * Loads both cities, runs one worker thread for each, and returns the final
     * frame.
     *
     * <p>
     * {@code rows} is the series length. The tests pass a few thousand so they
     * stay fast. {@code feedDelayMillis} is the pause between readings in the
     * feeder (not in the worker). {@code redrawDelayMillis} is how long the main
     * thread sleeps between frames.
     *
     * @param redrawDelayMillis pause between frames, in milliseconds
     * @param feedDelayMillis   pause between readings handed to the workers, in
     *                          milliseconds
     * @param rows              readings each worker processes
     * @return the final frame, drawn after both workers have been joined
     * @throws IOException          if a temperature file cannot be read
     * @throws InterruptedException if the sleep or a join is interrupted
     */
    public static String runChart(long redrawDelayMillis, long feedDelayMillis, int rows)
            throws IOException, InterruptedException {
        /*
         * TODO: open both files with TemperatureData.open(file, feedDelayMillis, rows).
         * Start one TemperatureWorker("Las Palmas", ...) and one
         * TemperatureWorker("Helsinki", ...).
         *
         * While either worker is alive, print a frame from showProgress and call
         * Thread.sleep(redrawDelayMillis). In that loop, read each worker's
         * volatile checked counter and runningAverage. Workers must not print
         * or sleep.
         *
         * When both workers have finished, call join() on both. Then read
         * average() and return the final frame from showProgress.
         */
        return "";
    }

