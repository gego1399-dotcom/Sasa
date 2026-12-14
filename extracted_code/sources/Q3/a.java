package Q3;

import C2.y;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f12713c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f12714d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a, reason: collision with root package name */
    public final y f12715a = new y();

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f12716b = new StringBuilder();

    public static String a(y yVar, StringBuilder sb2) {
        boolean z5 = false;
        sb2.setLength(0);
        int i10 = yVar.f2400b;
        int i11 = yVar.f2401c;
        while (i10 < i11 && !z5) {
            char c2 = (char) yVar.f2399a[i10];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z5 = true;
            } else {
                i10++;
                sb2.append(c2);
            }
        }
        yVar.N(i10 - yVar.f2400b);
        return sb2.toString();
    }

    public static String b(y yVar, StringBuilder sb2) {
        c(yVar);
        if (yVar.a() == 0) {
            return null;
        }
        String a2 = a(yVar, sb2);
        if (!a2.isEmpty()) {
            return a2;
        }
        return "" + ((char) yVar.z());
    }

    public static void c(y yVar) {
        while (true) {
            for (boolean z5 = true; yVar.a() > 0 && z5; z5 = false) {
                int i10 = yVar.f2400b;
                byte[] bArr = yVar.f2399a;
                byte b7 = bArr[i10];
                char c2 = (char) b7;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    yVar.N(1);
                } else {
                    int i11 = yVar.f2401c;
                    int i12 = i10 + 2;
                    if (i12 <= i11) {
                        int i13 = i10 + 1;
                        if (b7 == 47 && bArr[i13] == 42) {
                            while (true) {
                                int i14 = i12 + 1;
                                if (i14 >= i11) {
                                    break;
                                }
                                if (((char) bArr[i12]) == '*' && ((char) bArr[i14]) == '/') {
                                    i12 += 2;
                                    i11 = i12;
                                } else {
                                    i12 = i14;
                                }
                            }
                            yVar.N(i11 - yVar.f2400b);
                        }
                    }
                }
            }
            return;
        }
    }
}
