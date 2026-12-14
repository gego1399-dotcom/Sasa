package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class N8 extends Exception {
    public N8(Throwable th2, W8 w82, StackTraceElement[] stackTraceElementArr) {
        super(w82.toString(), th2);
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
