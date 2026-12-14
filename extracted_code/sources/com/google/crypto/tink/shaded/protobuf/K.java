package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* loaded from: classes.dex */
public final class K extends L {
    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final void a(long j10, Object obj) {
        ((AbstractC2607b) ((D) q0.f32967c.i(j10, obj))).f32914a = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final void b(long j10, Object obj, Object obj2) {
        p0 p0Var = q0.f32967c;
        D d7 = (D) p0Var.i(j10, obj);
        D d8 = (D) p0Var.i(j10, obj2);
        int size = d7.size();
        int size2 = d8.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC2607b) d7).f32914a) {
                d7 = d7.i(size2 + size);
            }
            d7.addAll(d8);
        }
        if (size > 0) {
            d8 = d7;
        }
        q0.p(j10, obj, d8);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final List c(long j10, Object obj) {
        D d7 = (D) q0.f32967c.i(j10, obj);
        if (((AbstractC2607b) d7).f32914a) {
            return d7;
        }
        int size = d7.size();
        D i10 = d7.i(size == 0 ? 10 : size * 2);
        q0.p(j10, obj, i10);
        return i10;
    }
}
