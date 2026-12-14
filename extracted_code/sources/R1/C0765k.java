package R1;

import java.util.Objects;

/* renamed from: R1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0765k {

    /* renamed from: a, reason: collision with root package name */
    public final C0763j f13177a;

    static {
        new C0765k("", 0, 0);
    }

    public C0765k(String str, int i10, int i11) {
        this.f13177a = new C0763j(str, i10, i11);
    }

    public static C0765k a(int i10, int i11, boolean z5, int i12, int i13, int i14, int i15) {
        String sb2;
        if (z5) {
            int i16 = i10 / 2;
            int i17 = i11 / 2;
            StringBuilder k10 = j0.f.k(i17, i16, "M0,", " A", ",");
            A.B.w(k10, i17, " 0 1,1 ", i10, ",");
            A.B.w(k10, i17, " A", i16, ",");
            k10.append(i17);
            k10.append(" 0 1,1 0,");
            k10.append(i17);
            k10.append(" Z");
            sb2 = k10.toString();
        } else {
            StringBuilder sb3 = new StringBuilder("M ");
            int min = Math.min(i10 / 2, i11 / 2);
            int min2 = Math.min(min, i12);
            int min3 = Math.min(min, i13);
            int min4 = Math.min(min, i14);
            int min5 = Math.min(min, i15);
            sb3.append(min2);
            sb3.append(",0 L ");
            sb3.append(i10 - min3);
            sb3.append(",0");
            if (min3 > 0) {
                A.B.x(sb3, " A ", min3, ",", min3);
                A.B.x(sb3, " 0 0,1 ", i10, ",", min3);
            }
            sb3.append(" L ");
            sb3.append(i10);
            sb3.append(",");
            sb3.append(i11 - min4);
            if (min4 > 0) {
                A.B.x(sb3, " A ", min4, ",", min4);
                sb3.append(" 0 0,1 ");
                sb3.append(i10 - min4);
                sb3.append(",");
                sb3.append(i11);
            }
            A.B.x(sb3, " L ", min5, ",", i11);
            if (min5 > 0) {
                A.B.x(sb3, " A ", min5, ",", min5);
                sb3.append(" 0 0,1 0,");
                sb3.append(i11 - min5);
            }
            if (min2 > 0) {
                A.B.x(sb3, " L 0,", min2, " A ", min2);
                A.B.x(sb3, ",", min2, " 0 0,1 ", min2);
                sb3.append(",0");
            }
            sb3.append(" Z");
            sb2 = sb3.toString();
        }
        return new C0765k(sb2, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0765k) {
            return Objects.equals(this.f13177a, ((C0765k) obj).f13177a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f13177a);
    }

    public final String toString() {
        return this.f13177a.toString();
    }
}
