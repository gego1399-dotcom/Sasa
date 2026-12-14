package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import pl.C4601a;

/* loaded from: classes4.dex */
public final class S implements InterfaceC3796t {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3796t f47656b;

    /* renamed from: c, reason: collision with root package name */
    public final C4601a f47657c;

    /* renamed from: d, reason: collision with root package name */
    public long f47658d;

    /* renamed from: e, reason: collision with root package name */
    public long f47659e;

    public S(InterfaceC3796t delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f47656b = delegate;
        this.f47657c = new C4601a();
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final void a(Throwable th2) {
        this.f47656b.a(th2);
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final Throwable b() {
        return this.f47656b.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // io.ktor.utils.io.InterfaceC3796t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(int r9, Cj.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.Q
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.Q r0 = (io.ktor.utils.io.Q) r0
            int r1 = r0.f47655l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47655l = r1
            goto L18
        L13:
            io.ktor.utils.io.Q r0 = new io.ktor.utils.io.Q
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f47653j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f47655l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r10)
            goto L4e
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.a(r10)
            r8.f()
            pl.a r10 = r8.f47657c
            long r4 = r10.f54034c
            long r6 = (long) r9
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 < 0) goto L43
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L43:
            r0.f47655l = r3
            io.ktor.utils.io.t r10 = r8.f47656b
            java.lang.Object r10 = r10.c(r9, r0)
            if (r10 != r1) goto L4e
            return r1
        L4e:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 == 0) goto L5c
            r8.f()
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L5c:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.S.c(int, Cj.c):java.lang.Object");
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final C4601a d() {
        f();
        return this.f47657c;
    }

    @Override // io.ktor.utils.io.InterfaceC3796t
    public final boolean e() {
        return this.f47657c.n1() && this.f47656b.e();
    }

    public final void f() {
        g();
        this.f47658d += this.f47657c.e(this.f47656b.d());
    }

    public final void g() {
        long j10 = this.f47659e;
        long j11 = this.f47658d;
        long j12 = this.f47657c.f54034c;
        this.f47659e = (j11 - j12) + j10;
        this.f47658d = j12;
    }
}
