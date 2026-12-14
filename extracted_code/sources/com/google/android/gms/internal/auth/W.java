package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    public static final V f29389a = new V();

    /* renamed from: b, reason: collision with root package name */
    public static final V f29390b;

    static {
        V v10 = null;
        try {
            v10 = (V) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f29390b = v10;
    }
}
