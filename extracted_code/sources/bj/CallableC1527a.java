package bj;

import Zi.c;
import java.util.concurrent.Callable;

/* renamed from: bj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class CallableC1527a implements Callable, c, Zi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23155a;

    public CallableC1527a(Throwable th2) {
        this.f23155a = th2;
    }

    @Override // Zi.b
    public final Object apply(Object obj) {
        return this.f23155a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f23155a;
    }

    @Override // Zi.c
    public final Object get() {
        return this.f23155a;
    }
}
