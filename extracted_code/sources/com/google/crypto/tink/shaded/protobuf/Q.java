package com.google.crypto.tink.shaded.protobuf;

/* loaded from: classes.dex */
public abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final P f32890a;

    /* renamed from: b, reason: collision with root package name */
    public static final P f32891b;

    static {
        P p10 = null;
        try {
            p10 = (P) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f32890a = p10;
        f32891b = new P();
    }
}
