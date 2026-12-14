package com.shakebugs.shake.internal;

import java.lang.Thread;

/* loaded from: classes4.dex */
public final class F1 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f40083a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m3 f40084b;

    public F1(m3 m3Var, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f40084b = m3Var;
        this.f40083a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        boolean a2;
        l3 l3Var;
        m3 m3Var = this.f40084b;
        try {
            d4.c("Crash", th2);
            a2 = m3Var.a(th2);
            if (a2) {
                l3Var = m3Var.f40837b;
                l3Var.a("Crash");
            }
        } catch (Exception unused) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f40083a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }
}
