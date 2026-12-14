package com.google.crypto.tink.shaded.protobuf;

/* loaded from: classes.dex */
public abstract class h0 {
    public final boolean a(Object obj, d0 d0Var) {
        int tag = d0Var.getTag();
        int i10 = tag >>> 3;
        int i11 = tag & 7;
        if (i11 == 0) {
            ((i0) obj).c(i10 << 3, Long.valueOf(d0Var.J()));
            return true;
        }
        if (i11 == 1) {
            ((i0) obj).c((i10 << 3) | 1, Long.valueOf(d0Var.a()));
            return true;
        }
        if (i11 == 2) {
            ((i0) obj).c((i10 << 3) | 2, d0Var.o());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw F.b();
            }
            ((i0) obj).c((i10 << 3) | 5, Integer.valueOf(d0Var.v()));
            return true;
        }
        i0 b7 = i0.b();
        int i12 = i10 << 3;
        int i13 = i12 | 4;
        while (d0Var.C() != Integer.MAX_VALUE && a(b7, d0Var)) {
        }
        if (i13 != d0Var.getTag()) {
            throw new F("Protocol message end-group tag did not match expected tag.");
        }
        b7.f32939e = false;
        ((i0) obj).c(i12 | 3, b7);
        return true;
    }
}
