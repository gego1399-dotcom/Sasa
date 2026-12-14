package z2;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final Object f58774a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58775b;

    /* renamed from: c, reason: collision with root package name */
    public final C5398y f58776c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f58777d;

    /* renamed from: e, reason: collision with root package name */
    public final int f58778e;

    /* renamed from: f, reason: collision with root package name */
    public final long f58779f;

    /* renamed from: g, reason: collision with root package name */
    public final long f58780g;

    /* renamed from: h, reason: collision with root package name */
    public final int f58781h;

    /* renamed from: i, reason: collision with root package name */
    public final int f58782i;

    static {
        j0.f.q(0, 1, 2, 3, 4);
        C2.P.L(5);
        C2.P.L(6);
    }

    public L(Object obj, int i10, C5398y c5398y, Object obj2, int i11, long j10, long j11, int i12, int i13) {
        P4.y.k(i10 >= 0);
        P4.y.k(i11 >= 0);
        this.f58774a = obj;
        this.f58775b = i10;
        this.f58776c = c5398y;
        this.f58777d = obj2;
        this.f58778e = i11;
        this.f58779f = j10;
        this.f58780g = j11;
        this.f58781h = i12;
        this.f58782i = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && L.class == obj.getClass()) {
            L l10 = (L) obj;
            if (this.f58775b == l10.f58775b && this.f58778e == l10.f58778e && this.f58779f == l10.f58779f && this.f58780g == l10.f58780g && this.f58781h == l10.f58781h && this.f58782i == l10.f58782i && Objects.equals(this.f58776c, l10.f58776c) && Objects.equals(this.f58774a, l10.f58774a) && Objects.equals(this.f58777d, l10.f58777d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f58774a, Integer.valueOf(this.f58775b), this.f58776c, this.f58777d, Integer.valueOf(this.f58778e), Long.valueOf(this.f58779f), Long.valueOf(this.f58780g), Integer.valueOf(this.f58781h), Integer.valueOf(this.f58782i));
    }

    public final String toString() {
        String str = "mediaItem=" + this.f58775b + ", period=" + this.f58778e + ", pos=" + this.f58779f;
        int i10 = this.f58781h;
        if (i10 == -1) {
            return str;
        }
        StringBuilder o3 = j0.f.o(str, ", contentPos=");
        o3.append(this.f58780g);
        o3.append(", adGroup=");
        o3.append(i10);
        o3.append(", ad=");
        o3.append(this.f58782i);
        return o3.toString();
    }
}
