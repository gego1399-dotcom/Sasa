package e5;

import a5.C1127c;
import android.content.Context;
import j5.j;
import j5.l;
import java.util.List;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final j f43985a;

    /* renamed from: b, reason: collision with root package name */
    public final List f43986b;

    /* renamed from: c, reason: collision with root package name */
    public final int f43987c;

    /* renamed from: d, reason: collision with root package name */
    public final j f43988d;

    /* renamed from: e, reason: collision with root package name */
    public final k5.f f43989e;

    /* renamed from: f, reason: collision with root package name */
    public final C1127c f43990f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f43991g;

    public i(j jVar, List list, int i10, j jVar2, k5.f fVar, C1127c c1127c, boolean z5) {
        this.f43985a = jVar;
        this.f43986b = list;
        this.f43987c = i10;
        this.f43988d = jVar2;
        this.f43989e = fVar;
        this.f43990f = c1127c;
        this.f43991g = z5;
    }

    public final void a(j jVar, g gVar) {
        Context context = jVar.f49877a;
        j jVar2 = this.f43985a;
        if (context != jVar2.f49877a) {
            throw new IllegalStateException(("Interceptor '" + gVar + "' cannot modify the request's context.").toString());
        }
        if (jVar.f49878b == l.f49900b) {
            throw new IllegalStateException(("Interceptor '" + gVar + "' cannot set the request's data to null.").toString());
        }
        if (jVar.f49879c != jVar2.f49879c) {
            throw new IllegalStateException(("Interceptor '" + gVar + "' cannot modify the request's target.").toString());
        }
        if (jVar.f49892r != jVar2.f49892r) {
            throw new IllegalStateException(("Interceptor '" + gVar + "' cannot modify the request's lifecycle.").toString());
        }
        if (jVar.f49893s == jVar2.f49893s) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + gVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(j5.j r13, Cj.c r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof e5.h
            if (r0 == 0) goto L13
            r0 = r14
            e5.h r0 = (e5.h) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            e5.h r0 = new e5.h
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f43984l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            e5.g r13 = r0.f43983k
            e5.i r0 = r0.f43982j
            kotlin.ResultKt.a(r14)
            goto L72
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            kotlin.ResultKt.a(r14)
            java.util.List r14 = r12.f43986b
            int r2 = r12.f43987c
            if (r2 <= 0) goto L49
            int r4 = r2 + (-1)
            java.lang.Object r4 = r14.get(r4)
            e5.g r4 = (e5.g) r4
            r12.a(r13, r4)
        L49:
            java.lang.Object r14 = r14.get(r2)
            e5.g r14 = (e5.g) r14
            int r7 = r2 + 1
            e5.i r4 = new e5.i
            a5.c r10 = r12.f43990f
            boolean r11 = r12.f43991g
            j5.j r5 = r12.f43985a
            java.util.List r6 = r12.f43986b
            k5.f r9 = r12.f43989e
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r0.f43982j = r12
            r0.f43983k = r14
            r0.n = r3
            java.lang.Object r13 = r14.d(r4, r0)
            if (r13 != r1) goto L6e
            return r1
        L6e:
            r0 = r14
            r14 = r13
            r13 = r0
            r0 = r12
        L72:
            j5.k r14 = (j5.k) r14
            j5.j r1 = r14.a()
            r0.a(r1, r13)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.i.b(j5.j, Cj.c):java.lang.Object");
    }
}
