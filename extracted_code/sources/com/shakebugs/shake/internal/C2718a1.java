package com.shakebugs.shake.internal;

import java.lang.Thread;

/* renamed from: com.shakebugs.shake.internal.a1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2718a1 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC2726c1 f40281a;

    /* renamed from: b, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f40282b;

    public void a(InterfaceC2726c1 interfaceC2726c1) {
        this.f40281a = interfaceC2726c1;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        InterfaceC2726c1 interfaceC2726c1 = this.f40281a;
        if (interfaceC2726c1 != null) {
            interfaceC2726c1.a(thread, th2);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f40282b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }

    public void a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f40282b = uncaughtExceptionHandler;
    }
}
