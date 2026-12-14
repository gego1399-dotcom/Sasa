package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public abstract class f0 {
    public abstract g0 a(Object obj);

    public final boolean b(int i10, C1277k c1277k, Object obj) {
        int i11 = c1277k.f21296b;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            c1277k.w(0);
            ((g0) obj).c(i12 << 3, Long.valueOf(c1277k.f21295a.n()));
            return true;
        }
        if (i13 == 1) {
            c1277k.w(1);
            ((g0) obj).c((i12 << 3) | 1, Long.valueOf(c1277k.f21295a.k()));
            return true;
        }
        if (i13 == 2) {
            ((g0) obj).c((i12 << 3) | 2, c1277k.e());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                return false;
            }
            if (i13 != 5) {
                throw C.b();
            }
            c1277k.w(5);
            ((g0) obj).c(5 | (i12 << 3), Integer.valueOf(c1277k.f21295a.j()));
            return true;
        }
        g0 g0Var = new g0(0, new int[8], new Object[8], true);
        int i14 = i12 << 3;
        int i15 = i14 | 4;
        int i16 = i10 + 1;
        if (i16 >= 100) {
            throw new C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c1277k.a() != Integer.MAX_VALUE && b(i16, c1277k, g0Var)) {
        }
        if (i15 != c1277k.f21296b) {
            throw new C("Protocol message end-group tag did not match expected tag.");
        }
        if (g0Var.f21279e) {
            g0Var.f21279e = false;
        }
        ((g0) obj).c(i14 | 3, g0Var);
        return true;
    }
}
