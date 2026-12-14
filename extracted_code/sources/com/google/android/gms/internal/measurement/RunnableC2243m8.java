package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import md.AbstractC4242s;

/* renamed from: com.google.android.gms.internal.measurement.m8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2243m8 implements Runnable, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC2312t8 f30321a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f30322b = AbstractC2280q5.c(Thread.currentThread());

    /* renamed from: c, reason: collision with root package name */
    public boolean f30323c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f30324d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f30325e;

    public RunnableC2243m8(InterfaceC2312t8 interfaceC2312t8, boolean z5) {
        this.f30325e = false;
        this.f30321a = interfaceC2312t8;
        this.f30325e = z5;
    }

    public final void a(AbstractC4242s abstractC4242s) {
        if (this.f30323c) {
            throw new IllegalStateException("Span was already closed. Did you attach it to a future after calling Tracer.endSpan()?");
        }
        if (this.f30324d) {
            throw new IllegalStateException("Signal is already attached to future");
        }
        this.f30324d = true;
        abstractC4242s.z(this, md.D.f51784a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InterfaceC2312t8 interfaceC2312t8 = this.f30321a;
        try {
            this.f30321a = null;
            boolean z5 = this.f30324d;
            if (!z5) {
                if (this.f30323c) {
                    throw new IllegalStateException("Span was already closed!");
                }
                this.f30323c = true;
                if (this.f30322b && !z5) {
                    AbstractC2280q5.c(Thread.currentThread());
                }
            }
            if (interfaceC2312t8 != null) {
                interfaceC2312t8.close();
            }
            if (this.f30325e) {
                AbstractC2173f8.b(AbstractC2173f8.c(), C2233l8.f30304g);
            }
        } catch (Throwable th2) {
            if (interfaceC2312t8 != null) {
                try {
                    interfaceC2312t8.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        if (this.f30323c || !(z5 = this.f30324d)) {
            AbstractC2280q5.d().post(O6.f29852c);
            return;
        }
        this.f30323c = true;
        if (!this.f30322b || z5) {
            return;
        }
        AbstractC2280q5.c(Thread.currentThread());
    }
}
