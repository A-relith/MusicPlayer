public class TUI {

    private static final String RESET   = "\u001B[0m";
    private static final String BOLD    = "\u001B[1m";
    private static final String DIM     = "\u001B[2m";
    private static final String CYAN    = "\u001B[36m";
    private static final String GREEN   = "\u001B[32m";
    private static final String YELLOW  = "\u001B[33m";
    private static final String RED     = "\u001B[31m";
    private static final String WHITE   = "\u001B[97m";
    private static final String MAGENTA = "\u001B[35m";
    private static final String BLUE    = "\u001B[34m";

    private static final int WIDTH = 50;

    private static int visualWidth(String s) {
        int width = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= 0x1100 && c <= 0x115F) ||
                (c >= 0x2E80 && c <= 0x303E) ||
                (c >= 0x3041 && c <= 0x33BF) ||
                (c >= 0x33FF && c <= 0xA4CF) ||
                (c >= 0xA960 && c <= 0xA97F) ||
                (c >= 0xAC00 && c <= 0xD7FF) ||
                (c >= 0xF900 && c <= 0xFAFF) ||
                (c >= 0xFE10 && c <= 0xFE1F) ||
                (c >= 0xFE30 && c <= 0xFE6F) ||
                (c >= 0xFF01 && c <= 0xFF60) ||
                (c >= 0xFFE0 && c <= 0xFFE6)) {
                width += 2;
            } else {
                width += 1;
            }
        }
        return width;
    }

    private static String pad(String s, int targetWidth) {
        int vw = visualWidth(s);
        int p = targetWidth - vw;
        if (p < 0) p = 0;
        return s + " ".repeat(p);
    }

    private static void line() {
        System.out.println(DIM + "  " + "\u2500".repeat(WIDTH) + RESET);
    }

    private static void row(String left, String right) {
        System.out.println("  " + left + right);
    }

    private static String key(String ansiColor, String k) {
        return ansiColor + BOLD + "[" + k + "]" + RESET;
    }

    public static void drawUI(String songTitle, String status, boolean isLooping, int amountOfTracks) {
        boolean isPlaying = status.contains("Playing");

        // truncate title if too long
        String title = songTitle;
        while (visualWidth(title) > WIDTH - 2) {
            title = title.substring(0, title.length() - 1);
        }

        System.out.println();
        line();

        // header
        String headerText = "\u266A  AI Made This TUI  \u266A";
        int headerPad = (WIDTH - visualWidth(headerText)) / 2;
        System.out.println("  " + " ".repeat(Math.max(0, headerPad)) + DIM + headerText + RESET);

        line();

        // now playing
        System.out.println("  " + DIM + "now playing" + RESET);
        System.out.println("  " + WHITE + BOLD + title + RESET);

        // status + loop on same line
        String playIcon   = isPlaying ? (GREEN  + BOLD + "\u25B6 playing" + RESET) : (RED + BOLD + "\u25A0 stopped" + RESET);
        String loopStr    = isLooping  ? (MAGENTA + BOLD + "\u21BA loop on"  + RESET) : (RED + "\u21BA loop off" + RESET);
        System.out.println("  " + playIcon + "    " + loopStr);

        line();

        // playback controls
        System.out.println("  " + DIM + "playback" + RESET);
        System.out.println("  "
            + key(GREEN,  "P") + " play    "
            + key(RED,    "S") + " stop    "
            + key(YELLOW, "R") + " restart"
        );
        System.out.println("  "
            + key(BLUE, "<<") + " -5s    "
            + key(BLUE, ">>") + " +5s    "
            + key(BLUE, "+") + " vol+   "
            + key(BLUE, "-") + " vol-"
        );

        line();

        // navigation controls
        System.out.println("  " + DIM + "navigation" + RESET);
        System.out.println("  "
            + key(CYAN, "|<") + " prev    "
            + key(CYAN, ">|") + " next    "
            + key(MAGENTA, "?") + " random track"
        );
        System.out.println("  "
            + key(MAGENTA, "L") + " loop    "
            + key(DIM,     "1-" + amountOfTracks) + " jump to track"
        );

        line();

        // quit
        System.out.println("  " + key(RED, "Q") + " quit");

        line();
        System.out.println();
        System.out.print("  " + DIM + "\u25B8 " + RESET + "command: ");
    }
}