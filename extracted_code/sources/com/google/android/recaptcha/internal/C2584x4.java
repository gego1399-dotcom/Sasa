package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* renamed from: com.google.android.recaptcha.internal.x4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2584x4 {

    /* renamed from: a, reason: collision with root package name */
    public final C2477l4 f32807a;

    /* renamed from: b, reason: collision with root package name */
    public final P f32808b;

    /* renamed from: c, reason: collision with root package name */
    public final C2566v4 f32809c;

    /* renamed from: d, reason: collision with root package name */
    public final String f32810d = UUID.randomUUID().toString();

    public C2584x4(C2477l4 c2477l4, P p10, C2566v4 c2566v4) {
        this.f32807a = c2477l4;
        this.f32808b = p10;
        this.f32809c = c2566v4;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.google.android.recaptcha.internal.C2548t4 r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.C2575w4
            if (r0 == 0) goto L13
            r0 = r6
            com.google.android.recaptcha.internal.w4 r0 = (com.google.android.recaptcha.internal.C2575w4) r0
            int r1 = r0.f32719l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32719l = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.w4 r0 = new com.google.android.recaptcha.internal.w4
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f32717j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f32719l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Exception -> L40
            goto L3d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r6)
            r0.f32719l = r3     // Catch: java.lang.Exception -> L40
            java.lang.Object r5 = r5.a(r4, r0)     // Catch: java.lang.Exception -> L40
            if (r5 != r1) goto L3d
            return r1
        L3d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L40:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2584x4.a(com.google.android.recaptcha.internal.t4, Cj.c):java.lang.Object");
    }

    public final void b(C2375a1 c2375a1, W0 w02) {
        String str = this.f32809c.f32697c;
        if (w02 != null) {
            c2375a1.b();
            ((C2384b1) c2375a1.f31925b).G(w02);
        }
        C2477l4 c2477l4 = this.f32807a;
        Iterator it = c2477l4.f32489c.f31584a.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            c2375a1.b();
            ((C2384b1) c2375a1.f31925b).J(0);
        }
        Continuation continuation = null;
        if (((C2384b1) c2375a1.f31925b).y()) {
            ConcurrentHashMap concurrentHashMap = A3.f31518a;
            int z5 = ((C2384b1) c2375a1.f31925b).z();
            L w6 = ((C2384b1) c2375a1.f31925b).w();
            L0.a(w6);
            A3.a(z5 + 20000, Math.addExact(Math.multiplyExact(w6.w(), 1000L), w6.x() / 1000000) * 1000);
        } else {
            ConcurrentHashMap concurrentHashMap2 = A3.f31518a;
            int L10 = ((C2384b1) c2375a1.f31925b).L();
            L w10 = ((C2384b1) c2375a1.f31925b).w();
            L0.a(w10);
            long addExact = Math.addExact(Math.multiplyExact(w10.w(), 1000L), w10.x() / 1000000) * 1000;
            if (L10 == 1) {
                AbstractC2374a0.a();
                throw null;
            }
            A3.a(L10 + 9998, addExact);
        }
        C2438h1 a2 = c2477l4.f32488b.a(str);
        c2375a1.b();
        ((C2384b1) c2375a1.f31925b).H(a2);
        C2475l2 z6 = C2484m2.z();
        z6.b();
        ((C2484m2) z6.f31925b).A((C2384b1) c2375a1.e());
        C2484m2 c2484m2 = (C2484m2) z6.e();
        com.google.android.gms.auth.api.signin.internal.i iVar = c2477l4.f32487a;
        dl.J.x(((E3) iVar.f28679d).f31632b, null, null, new Qg.g(iVar, c2484m2, continuation, 11), 3);
    }
}
