package io.ktor.utils.io;

import java.io.IOException;
import pl.C4601a;

/* loaded from: classes4.dex */
public final class V implements InterfaceC3796t {

    /* renamed from: b, reason: collision with root package name */
    public final C4601a f47664b;
    private volatile L closed;

    public V(C4601a c4601a) {
        this.f47664b = c4601a;
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final void a(Throwable th2) {
        if (this.closed != null) {
            return;
        }
        String message = th2.getMessage();
        if (message == null) {
            message = "Channel was cancelled";
        }
        this.closed = new L(new IOException(message, th2));
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final Throwable b() {
        L l10 = this.closed;
        if (l10 != null) {
            return l10.a(K.f47651a);
        }
        return null;
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final Object c(int i10, Cj.c cVar) {
        Throwable b7 = b();
        if (b7 == null) {
            return Boolean.valueOf(this.f47664b.request(i10));
        }
        throw b7;
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final C4601a d() {
        Throwable b7 = b();
        if (b7 == null) {
            return this.f47664b;
        }
        throw b7;
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final boolean e() {
        return this.f47664b.n1();
    }
}
