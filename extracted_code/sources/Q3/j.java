package Q3;

import C2.P;
import C2.y;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import z2.F;

/* loaded from: classes3.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f12761a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(y yVar) {
        yVar.getClass();
        String n = yVar.n(StandardCharsets.UTF_8);
        return n != null && n.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String str2 = P.f2293a;
        String[] split = str.split("\\.", 2);
        long j10 = 0;
        for (String str3 : split[0].split(":", -1)) {
            j10 = (j10 * 60) + Long.parseLong(str3);
        }
        long j11 = j10 * 1000;
        if (split.length == 2) {
            String trim = split[1].trim();
            if (trim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(trim));
            }
            j11 += Long.parseLong(trim);
        }
        return j11 * 1000;
    }

    public static void d(y yVar) {
        int i10 = yVar.f2400b;
        if (a(yVar)) {
            return;
        }
        yVar.M(i10);
        throw F.a(null, "Expected WEBVTT. Got " + yVar.n(StandardCharsets.UTF_8));
    }
}
