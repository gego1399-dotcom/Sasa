package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class M {
    protected transient int zza;

    public final byte[] a() {
        try {
            AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) this;
            int l10 = abstractC2245n0.l();
            byte[] bArr = new byte[l10];
            boolean z5 = AbstractC2135c0.f30164b;
            Z z6 = new Z(l10, bArr);
            abstractC2245n0.d(z6);
            z6.p0();
            return bArr;
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException(Rh.C.u(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e10);
        }
    }

    public abstract int b(T0 t02);
}
