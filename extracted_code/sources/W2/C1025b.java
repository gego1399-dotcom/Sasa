package W2;

import C2.P;
import java.util.regex.Pattern;

/* renamed from: W2.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1025b {

    /* renamed from: a, reason: collision with root package name */
    public final int f17316a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17317b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17318c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17319d;

    public C1025b(int i10, int i11, int i12, String str) {
        this.f17316a = i10;
        this.f17317b = str;
        this.f17318c = i11;
        this.f17319d = i12;
    }

    public static C1025b a(String str) {
        String str2 = P.f2293a;
        String[] split = str.split(" ", 2);
        P4.y.k(split.length == 2);
        String str3 = split[0];
        Pattern pattern = B.f17254a;
        try {
            int parseInt = Integer.parseInt(str3);
            int i10 = -1;
            String[] split2 = split[1].trim().split("/", -1);
            P4.y.k(split2.length >= 2);
            String str4 = split2[1];
            try {
                int parseInt2 = Integer.parseInt(str4);
                if (split2.length == 3) {
                    String str5 = split2[2];
                    try {
                        i10 = Integer.parseInt(str5);
                    } catch (NumberFormatException e10) {
                        throw z2.F.b(str5, e10);
                    }
                }
                return new C1025b(parseInt, parseInt2, i10, split2[0]);
            } catch (NumberFormatException e11) {
                throw z2.F.b(str4, e11);
            }
        } catch (NumberFormatException e12) {
            throw z2.F.b(str3, e12);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1025b.class == obj.getClass()) {
            C1025b c1025b = (C1025b) obj;
            if (this.f17316a == c1025b.f17316a && this.f17317b.equals(c1025b.f17317b) && this.f17318c == c1025b.f17318c && this.f17319d == c1025b.f17319d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Rh.C.e((217 + this.f17316a) * 31, 31, this.f17317b) + this.f17318c) * 31) + this.f17319d;
    }
}
