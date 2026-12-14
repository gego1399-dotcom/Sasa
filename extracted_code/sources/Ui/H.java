package ui;

import kotlin.jvm.internal.Intrinsics;
import oi.C4526b;
import pi.C4595f;

/* loaded from: classes4.dex */
public final class H implements U {

    /* renamed from: a, reason: collision with root package name */
    public final C4526b f55862a;

    /* renamed from: b, reason: collision with root package name */
    public int f55863b;

    /* renamed from: c, reason: collision with root package name */
    public C4595f f55864c;

    public H(C4526b client) {
        Intrinsics.d(client, "client");
        this.f55862a = client;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // ui.U
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Bi.c r6, Cj.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ui.G
            if (r0 == 0) goto L13
            r0 = r7
            ui.G r0 = (ui.G) r0
            int r1 = r0.f55861l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f55861l = r1
            goto L18
        L13:
            ui.G r0 = new ui.G
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f55859j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f55861l
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.a(r7)
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.a(r7)
            pi.f r7 = r5.f55864c
            if (r7 == 0) goto L3c
            dl.J.h(r7, r3)
        L3c:
            int r7 = r5.f55863b
            r2 = 20
            if (r7 >= r2) goto L78
            int r7 = r7 + r4
            r5.f55863b = r7
            oi.b r7 = r5.f55862a
            Bi.f r7 = r7.f53546f
            java.lang.Object r2 = r6.f2040d
            r0.f55861l = r4
            java.lang.Object r7 = r7.a(r6, r2, r0)
            if (r7 != r1) goto L54
            return r1
        L54:
            boolean r6 = r7 instanceof pi.C4595f
            if (r6 == 0) goto L5b
            r3 = r7
            pi.f r3 = (pi.C4595f) r3
        L5b:
            if (r3 == 0) goto L60
            r5.f55864c = r3
            return r3
        L60:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to execute send pipeline. Expected [HttpClientCall], but received "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L78:
            ui.T r6 = new ui.T
            java.lang.String r7 = "Max send count 20 exceeded. Consider increasing the property maxSendCount if more is required."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ui.H.a(Bi.c, Cj.c):java.lang.Object");
    }
}
