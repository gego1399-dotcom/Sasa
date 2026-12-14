package com.google.crypto.tink.shaded.protobuf;

/* loaded from: classes3.dex */
public class g0 extends RuntimeException {
    public g0() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final F a() {
        return new F(getMessage());
    }
}
