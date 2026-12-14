package W2;

import C2.P;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class D {

    /* renamed from: c, reason: collision with root package name */
    public static final D f17266c = new D(0, -9223372036854775807L);

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f17267d = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* renamed from: a, reason: collision with root package name */
    public final long f17268a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17269b;

    public D(long j10, long j11) {
        this.f17268a = j10;
        this.f17269b = j11;
    }

    public static D a(String str) {
        long parseFloat;
        Matcher matcher = f17267d.matcher(str);
        boolean matches = matcher.matches();
        Pattern pattern = B.f17254a;
        if (!matches) {
            throw z2.F.b(str, null);
        }
        String group = matcher.group(1);
        if (group == null) {
            throw z2.F.b(str, null);
        }
        String str2 = P.f2293a;
        long parseFloat2 = group.equals("now") ? 0L : (long) (Float.parseFloat(group) * 1000.0f);
        String group2 = matcher.group(2);
        if (group2 != null) {
            try {
                parseFloat = (long) (Float.parseFloat(group2) * 1000.0f);
                if (parseFloat < parseFloat2) {
                    throw z2.F.b(str, null);
                }
            } catch (NumberFormatException e10) {
                throw z2.F.b(group2, e10);
            }
        } else {
            parseFloat = -9223372036854775807L;
        }
        return new D(parseFloat2, parseFloat);
    }
}
