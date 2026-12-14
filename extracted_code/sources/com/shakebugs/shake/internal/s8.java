package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.ShakeReport;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class s8 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final n9 f41095b;

    /* renamed from: c, reason: collision with root package name */
    private final p7 f41096c;

    /* renamed from: d, reason: collision with root package name */
    private final C2806x1 f41097d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final ShakeReport f41098a;

        /* renamed from: b, reason: collision with root package name */
        private final String f41099b;

        public a(ShakeReport shakeReport, String message) {
            Intrinsics.d(shakeReport, "shakeReport");
            Intrinsics.d(message, "message");
            this.f41098a = shakeReport;
            this.f41099b = message;
        }

        public final String a() {
            return this.f41099b;
        }

        public final ShakeReport b() {
            return this.f41098a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f41098a, aVar.f41098a) && Intrinsics.areEqual(this.f41099b, aVar.f41099b);
        }

        public int hashCode() {
            return this.f41099b.hashCode() + (this.f41098a.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Params(shakeReport=");
            sb2.append(this.f41098a);
            sb2.append(", message=");
            return Rh.C.s(sb2, this.f41099b, ')');
        }
    }

    public s8(n9 ticketRepository, p7 sendShakeReportUseCase, C2806x1 fetchTicketsUseCase) {
        Intrinsics.d(ticketRepository, "ticketRepository");
        Intrinsics.d(sendShakeReportUseCase, "sendShakeReportUseCase");
        Intrinsics.d(fetchTicketsUseCase, "fetchTicketsUseCase");
        this.f41095b = ticketRepository;
        this.f41096c = sendShakeReportUseCase;
        this.f41097d = fetchTicketsUseCase;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b1, code lost:
    
        if (r11 != r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.s8.a r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.shakebugs.shake.internal.V1
            if (r0 == 0) goto L13
            r0 = r11
            com.shakebugs.shake.internal.V1 r0 = (com.shakebugs.shake.internal.V1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.V1 r0 = new com.shakebugs.shake.internal.V1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f40247l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4f
            if (r2 == r5) goto L46
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r10 = r0.f40245j
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.a(r11)
            goto Lb4
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3c:
            java.lang.String r10 = r0.f40246k
            java.lang.Object r2 = r0.f40245j
            com.shakebugs.shake.internal.s8 r2 = (com.shakebugs.shake.internal.s8) r2
            kotlin.ResultKt.a(r11)
            goto La4
        L46:
            java.lang.Object r10 = r0.f40245j
            com.shakebugs.shake.internal.s8 r10 = (com.shakebugs.shake.internal.s8) r10
            kotlin.ResultKt.a(r11)
            r2 = r10
            goto L92
        L4f:
            kotlin.ResultKt.a(r11)
            if (r10 == 0) goto Lc1
            com.shakebugs.shake.internal.domain.models.ShakeReport r11 = r10.b()
            com.shakebugs.shake.internal.domain.models.CustomField r2 = new com.shakebugs.shake.internal.domain.models.CustomField
            java.lang.String r6 = r10.a()
            java.lang.String r7 = "title"
            java.lang.String r8 = "Title"
            r2.<init>(r7, r8, r6)
            r11.setUserReported(r5)
            java.util.List r2 = kotlin.collections.o.h(r2)
            r11.setCustomFields(r2)
            java.lang.String r10 = r10.a()
            r11.setChatMessage(r10)
            java.util.ArrayList r10 = r11.getTags()
            java.lang.String r2 = "chat"
            r10.add(r2)
            com.shakebugs.shake.internal.p7$a r10 = new com.shakebugs.shake.internal.p7$a
            r10.<init>(r11)
            com.shakebugs.shake.internal.p7 r11 = r9.f41096c
            r0.f40245j = r9
            r0.n = r5
            java.lang.Object r11 = r11.a(r10, r0)
            if (r11 != r1) goto L91
            goto Lb3
        L91:
            r2 = r9
        L92:
            java.lang.String r11 = (java.lang.String) r11
            com.shakebugs.shake.internal.x1 r10 = r2.f41097d
            r0.f40245j = r2
            r0.f40246k = r11
            r0.n = r4
            java.lang.Object r10 = r10.a(r0)
            if (r10 != r1) goto La3
            goto Lb3
        La3:
            r10 = r11
        La4:
            com.shakebugs.shake.internal.n9 r11 = r2.f41095b
            r0.f40245j = r10
            r2 = 0
            r0.f40246k = r2
            r0.n = r3
            java.lang.Object r11 = r11.a(r10, r0)
            if (r11 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            com.shakebugs.shake.internal.domain.models.Ticket r11 = (com.shakebugs.shake.internal.domain.models.Ticket) r11
            if (r11 == 0) goto Lb9
            return r10
        Lb9:
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = "Ticket not fetched"
            r10.<init>(r11)
            throw r10
        Lc1:
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = "Params not provided"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.s8.a(com.shakebugs.shake.internal.s8$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
