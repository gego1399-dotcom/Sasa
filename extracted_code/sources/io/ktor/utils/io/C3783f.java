package io.ktor.utils.io;

import dl.C3056n;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.ktor.utils.io.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3783f implements InterfaceC3782e {

    /* renamed from: b, reason: collision with root package name */
    public final C3056n f47674b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f47675c;

    public C3783f(C3056n c3056n) {
        this.f47674b = c3056n;
        String property = System.getProperty("io.ktor.development");
        if (property == null || !Boolean.parseBoolean(property)) {
            return;
        }
        int hashCode = c3056n.hashCode();
        androidx.room.I.P(16);
        String num = Integer.toString(hashCode, 16);
        Intrinsics.c(num, "toString(...)");
        Throwable th2 = new Throwable("WriteTask 0x".concat(num));
        kotlin.jvm.internal.k.X(th2);
        this.f47675c = th2;
    }

    @Override // io.ktor.utils.io.InterfaceC3782e
    public final void a(Throwable th2) {
        Object obj;
        Continuation c2 = c();
        if (th2 != null) {
            Result.Companion companion = Result.INSTANCE;
            obj = Result.m66constructorimpl(ResultKt.createFailure(th2));
        } else {
            InterfaceC3784g.f47676a.getClass();
            obj = C3779b.f47670c;
        }
        ((C3056n) c2).resumeWith(obj);
    }

    @Override // io.ktor.utils.io.InterfaceC3782e
    public final Throwable b() {
        return this.f47675c;
    }

    public final Continuation c() {
        return this.f47674b;
    }

    @Override // io.ktor.utils.io.InterfaceC3782e
    public final void resume() {
        Continuation c2 = c();
        InterfaceC3784g.f47676a.getClass();
        ((C3056n) c2).resumeWith(C3779b.f47670c);
    }
}
