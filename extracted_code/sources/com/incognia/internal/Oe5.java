package com.incognia.internal;

/* loaded from: classes.dex */
public abstract class Oe5 extends Exception {

    /* renamed from: b, reason: collision with root package name */
    public final String f36113b;

    public Oe5(String str) {
        super(str);
        this.f36113b = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f36113b;
    }
}
