package c3;

import C2.AbstractC0209b;

/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f23488d = new n0(new z2.S[0]);

    /* renamed from: a, reason: collision with root package name */
    public final int f23489a;

    /* renamed from: b, reason: collision with root package name */
    public final hd.l0 f23490b;

    /* renamed from: c, reason: collision with root package name */
    public int f23491c;

    static {
        C2.P.L(0);
    }

    public n0(z2.S... sArr) {
        hd.l0 E10 = hd.J.E(sArr);
        this.f23490b = E10;
        this.f23489a = sArr.length;
        int i10 = 0;
        while (i10 < E10.f46304d) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < E10.f46304d; i12++) {
                if (((z2.S) E10.get(i10)).equals(E10.get(i12))) {
                    AbstractC0209b.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public final z2.S a(int i10) {
        return (z2.S) this.f23490b.get(i10);
    }

    public final int b(z2.S s6) {
        int indexOf = this.f23490b.indexOf(s6);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f23489a == n0Var.f23489a && this.f23490b.equals(n0Var.f23490b);
    }

    public final int hashCode() {
        if (this.f23491c == 0) {
            this.f23491c = this.f23490b.hashCode();
        }
        return this.f23491c;
    }

    public final String toString() {
        return this.f23490b.toString();
    }
}
