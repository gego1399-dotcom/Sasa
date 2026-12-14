package com.google.protobuf;

/* loaded from: classes.dex */
public abstract class E0 {
    public abstract F0 a(Object obj);

    public final boolean b(Object obj, C2673p c2673p) {
        int i10 = c2673p.f33493b;
        int T7 = B0.T(i10);
        int U10 = B0.U(i10);
        if (U10 == 0) {
            c2673p.w(0);
            ((F0) obj).f(B0.W(T7, 0), Long.valueOf(c2673p.f33492a.r()));
            return true;
        }
        if (U10 == 1) {
            c2673p.w(1);
            ((F0) obj).f(B0.W(T7, 1), Long.valueOf(c2673p.f33492a.o()));
            return true;
        }
        if (U10 == 2) {
            ((F0) obj).f(B0.W(T7, 2), c2673p.e());
            return true;
        }
        if (U10 != 3) {
            if (U10 == 4) {
                return false;
            }
            if (U10 != 5) {
                throw W.c();
            }
            c2673p.w(5);
            ((F0) obj).f(B0.W(T7, 5), Integer.valueOf(c2673p.f33492a.n()));
            return true;
        }
        F0 f02 = new F0();
        int W5 = B0.W(T7, 4);
        while (c2673p.a() != Integer.MAX_VALUE && b(f02, c2673p)) {
        }
        if (W5 != c2673p.f33493b) {
            throw new W("Protocol message end-group tag did not match expected tag.");
        }
        f02.f33378e = false;
        ((F0) obj).f(B0.W(T7, 3), f02);
        return true;
    }
}
