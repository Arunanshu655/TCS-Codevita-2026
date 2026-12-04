
import java.io.*;
import java.util.*;

class BrokenClock {

    static int[][] mp = {
        {0, 1, 2, 9, 4, 5, 6, 7, 3, 0},
        {8, 7, 3, 5, 6, 9, 4, 1, 0, 2},
        {6, 1, 5, 3, 0, 8, 2, 9, 4, 7}
    };

    static String[] seg = {
        "abcdef", "bc", "abdeg", "abcdg", "bcfg",
        "acdfg", "acdefg", "abc", "abcdefg", "abcdfg"
    };

    static boolean[] faulty = new boolean[10];

    // Precomputed final digit and substitution count
    static int[][] result = new int[3][10];
    static int[][] cnt = new int[3][10];

    static void precompute() {
        for (int mode = 0; mode < 3; mode++) {
            for (int d = 0; d < 10; d++) {
                int x = d;
                int c = 0;
                boolean[] seen = new boolean[10];

                while (faulty[x] && !seen[x]) {
                    seen[x] = true;
                    x = mp[mode][x];
                    c++;
                }

                result[mode][d] = x;
                cnt[mode][d] = c;
            }
        }
    }

    static int adjust(int d, int pos) {
        if (pos == 0 && d == 2) return 3;
        if (pos == 1 && d == 7) return 1;
        if (pos == 2 && d == 4) return 6;
        if (pos == 3 && d == 9) return 0;
        return d;
    }

    // Pack the complete simulation state into one long key
    static long makeKey(int minute, int kmod,
                        boolean recoveryNext, int prev) {
        long key = minute;
        key = key * 60 + kmod;
        key = key * 2 + (recoveryNext ? 1 : 0);
        key = key * 10001 + prev + 1;
        return key;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String time = br.readLine().trim();
        long T = Long.parseLong(br.readLine().trim());

        String line = br.readLine().trim();

        if (!line.equals("-")) {
            String[] broken = line.split("\\s+");

            for (String s : broken) {
                for (int d = 0; d < 10; d++) {
                    if (seg[d].contains(s))
                        faulty[d] = true;
                }
            }
        }

        precompute();

        int h = Integer.parseInt(time.substring(0, 2));
        int m = Integer.parseInt(time.substring(3, 5));

        int minute = h * 60 + m;

        // Previous and final displayed time as HHMM integer
        int prev = -1;
        int last = 0;

        boolean recoveryNext = false;

        long total = 0;
        long k = 0;

        // key -> {step number, total substitutions}
        HashMap<Long, long[]> seen = new HashMap<>();

        while (k < T) {

            int kmod = (int)(k % 60);
            long key = makeKey(minute, kmod, recoveryNext, prev);

            long[] old = seen.get(key);

            // If the same state appeared before, skip full cycles
            if (old != null) {
                long cycleLen = k - old[0];
                long cycleCnt = total - old[1];

                if (cycleLen > 0) {
                    long cycles = (T - k) / cycleLen;

                    if (cycles > 0) {
                        k += cycles * cycleLen;
                        total += cycles * cycleCnt;

                        // Avoid repeatedly detecting the same cycle
                        seen.clear();

                        if (k >= T) break;
                    }
                }
            } else {
                seen.put(key, new long[]{k, total});
            }

            // Advance clock by one minute
            minute++;

            if (minute == 1440)
                minute = 0;

            k++;

            // Normal / Alternate mode toggles every 10 minutes
            int base = (int)((k / 10) % 2);

            // Recovery mode every 30 minutes or when triggered
            boolean recovery = (k % 30 == 0) || recoveryNext;
            recoveryNext = false;

            // Extract actual time digits without String.format
            int hour = minute / 60;
            int mins = minute % 60;

            int[] digits = {
                hour / 10,
                hour % 10,
                mins / 10,
                mins % 10
            };

            int display = 0;
            int prevCnt = 0;

            for (int i = 0; i < 4; i++) {
                int d = digits[i];

                int mode;

                if (recovery) {
                    mode = 2;
                } else {
                    mode = (i == 0 || prevCnt == 0)
                            ? base : 1 - base;
                }

                d = result[mode][d];
                prevCnt = cnt[mode][digits[i]];

                total += prevCnt;

                d = adjust(d, i);

                display = display * 10 + d;
            }

            last = display;

            // Repeated display triggers Recovery next minute
            if (prev != -1 && last == prev)
                recoveryNext = true;

            prev = last;
        }

        int d1 = last / 1000;
        int d2 = (last / 100) % 10;
        int d3 = (last / 10) % 10;
        int d4 = last % 10;

        System.out.println(total);
        System.out.println("" + d1 + d2 + ":" + d3 + d4);
    }
}
