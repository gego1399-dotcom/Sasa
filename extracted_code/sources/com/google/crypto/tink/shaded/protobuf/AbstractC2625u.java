package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2625u {

    /* renamed from: a, reason: collision with root package name */
    public static final C2624t f32976a = new C2624t();

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC2623s f32977b;

    static {
        AbstractC2623s abstractC2623s = null;
        try {
            abstractC2623s = (AbstractC2623s) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f32977b = abstractC2623s;
    }

    public static AbstractC2623s a() {
        AbstractC2623s abstractC2623s = f32977b;
        if (abstractC2623s != null) {
            return abstractC2623s;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
