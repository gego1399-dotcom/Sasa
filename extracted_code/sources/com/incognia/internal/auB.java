package com.incognia.internal;

/* loaded from: classes4.dex */
public abstract class auB extends Exception {

    /* renamed from: b, reason: collision with root package name */
    public final String f36916b;

    public auB(String str) {
        super(str);
        this.f36916b = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f36916b;
    }
}
