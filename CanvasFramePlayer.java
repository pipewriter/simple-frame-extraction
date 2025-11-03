import org.bytedeco.javacv.*;
import org.bytedeco.javacv.FrameGrabber;
import javax.swing.*;
import java.util.concurrent.TimeUnit;

public class CanvasFramePlayer {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) { System.err.println("Usage: CanvasFramePlayer <video.mp4>"); return; }

        try (FFmpegFrameGrabber g = new FFmpegFrameGrabber(args[0])) {
            g.start();
            CanvasFrame cf = new CanvasFrame("JavaCV CanvasFrame — " + args[0]);
            cf.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            if (g.getImageWidth() > 0 && g.getImageHeight() > 0) {
                cf.setCanvasSize(g.getImageWidth(), g.getImageHeight());
            }

            long firstUs = Long.MIN_VALUE, startNs = System.nanoTime();
            long winStart = startNs, shown = 0, total = 0;
            long fallback = g.getVideoFrameRate() > 0 ? (long)(1_000_000_000.0 / g.getVideoFrameRate()) : 0;
            Frame f;

            while (cf.isVisible() && (f = g.grabImage()) != null) {
                long tsUs = g.getTimestamp();
                if (firstUs == Long.MIN_VALUE) firstUs = tsUs;
                long target = (tsUs > 0 ? startNs + (tsUs - firstUs) * 1000L
                                        : System.nanoTime() + fallback);
                long sleep = target - System.nanoTime();
                if (sleep > 0) TimeUnit.NANOSECONDS.sleep(sleep);

                cf.showImage(f);
                long now = System.nanoTime();
                shown++; total++;
                if (now - winStart >= 1_000_000_000L) {
                    System.out.printf("FPS (last 1s): %.2f%n", shown * 1e9 / (now - winStart));
                    winStart = now; shown = 0;
                }
            }
            System.out.println("Done.");
            cf.dispose();
            g.stop();
        }
    }
}
