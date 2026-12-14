package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class X0 extends RuntimeException {
    public X0() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final C2364z0 a() {
        return new C2364z0(getMessage());
    }
}
