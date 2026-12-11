package tugas11.util;

import java.util.Locale;

public final class FormatUtil {

    private FormatUtil() {
    }

    /** 700000 -> "700.000" */
    public static String ribuan(long angka) {
        return String.format(Locale.US, "%,d", angka).replace(',', '.');
    }

    /** 700000 -> "Rp 700.000" */
    public static String rupiah(long angka) {
        return "Rp " + ribuan(angka);
    }
}
