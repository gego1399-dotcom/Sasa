package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i5 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final n9 f40668b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f40669c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f40670a;

        public a(String ticketId) {
            Intrinsics.d(ticketId, "ticketId");
            this.f40670a = ticketId;
        }

        public final String a() {
            return this.f40670a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f40670a, ((a) obj).f40670a);
        }

        public int hashCode() {
            return this.f40670a.hashCode();
        }

        public String toString() {
            return Rh.C.s(new StringBuilder("Params(ticketId="), this.f40670a, ')');
        }
    }

    public i5(n9 ticketRepository, ia userRepository) {
        Intrinsics.d(ticketRepository, "ticketRepository");
        Intrinsics.d(userRepository, "userRepository");
        this.f40668b = ticketRepository;
        this.f40669c = userRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.i5.a r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.shakebugs.shake.internal.O0
            if (r0 == 0) goto L13
            r0 = r6
            com.shakebugs.shake.internal.O0 r0 = (com.shakebugs.shake.internal.O0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.O0 r0 = new com.shakebugs.shake.internal.O0
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f40172l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.String r5 = r0.f40171k
            com.shakebugs.shake.internal.i5 r0 = r0.f40170j
            kotlin.ResultKt.a(r6)
            goto L52
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            if (r5 == 0) goto L40
            java.lang.String r5 = r5.a()
            if (r5 != 0) goto L42
        L40:
            java.lang.String r5 = ""
        L42:
            com.shakebugs.shake.internal.ia r6 = r4.f40669c
            r0.f40170j = r4
            r0.f40171k = r5
            r0.n = r3
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r0 = r4
        L52:
            com.shakebugs.shake.internal.domain.models.User r6 = (com.shakebugs.shake.internal.domain.models.User) r6
            r1 = 0
            if (r6 == 0) goto L5c
            java.lang.String r6 = r6.getUserId()
            goto L5d
        L5c:
            r6 = r1
        L5d:
            if (r6 == 0) goto L6d
            int r6 = r6.length()
            if (r6 != 0) goto L66
            goto L6d
        L66:
            com.shakebugs.shake.internal.n9 r6 = r0.f40668b
            gl.i r5 = r6.a(r5)
            return r5
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.i5.a(com.shakebugs.shake.internal.i5$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
