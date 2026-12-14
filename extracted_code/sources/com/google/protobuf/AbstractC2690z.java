package com.google.protobuf;

/* renamed from: com.google.protobuf.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2690z {

    /* renamed from: a, reason: collision with root package name */
    public static final C2689y f33541a = new C2689y();

    /* renamed from: b, reason: collision with root package name */
    public static final C2689y f33542b;

    static {
        C2689y c2689y = null;
        try {
            c2689y = (C2689y) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f33542b = c2689y;
    }
}
