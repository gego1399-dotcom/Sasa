package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w8 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final n9 f41378b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f41379c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f41380a;

        public a(String messageId) {
            Intrinsics.d(messageId, "messageId");
            this.f41380a = messageId;
        }

        public final String a() {
            return this.f41380a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f41380a, ((a) obj).f41380a);
        }

        public int hashCode() {
            return this.f41380a.hashCode();
        }

        public String toString() {
            return Rh.C.s(new StringBuilder("Params(messageId="), this.f41380a, ')');
        }
    }

    public w8(n9 ticketRepository, ia userRepository) {
        Intrinsics.d(ticketRepository, "ticketRepository");
        Intrinsics.d(userRepository, "userRepository");
        this.f41378b = ticketRepository;
        this.f41379c = userRepository;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (r2.b(r8, r7, r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.w8.a r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.shakebugs.shake.internal.G2
            if (r0 == 0) goto L13
            r0 = r8
            com.shakebugs.shake.internal.G2 r0 = (com.shakebugs.shake.internal.G2) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.G2 r0 = new com.shakebugs.shake.internal.G2
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f40095l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r8)
            goto L7c
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.String r7 = r0.f40094k
            com.shakebugs.shake.internal.w8 r2 = r0.f40093j
            kotlin.ResultKt.a(r8)
            goto L59
        L3c:
            kotlin.ResultKt.a(r8)
            if (r7 == 0) goto L47
            java.lang.String r7 = r7.a()
            if (r7 != 0) goto L49
        L47:
            java.lang.String r7 = ""
        L49:
            com.shakebugs.shake.internal.ia r8 = r6.f41379c
            r0.f40093j = r6
            r0.f40094k = r7
            r0.n = r4
            java.lang.Object r8 = r8.d(r0)
            if (r8 != r1) goto L58
            goto L7b
        L58:
            r2 = r6
        L59:
            com.shakebugs.shake.internal.domain.models.User r8 = (com.shakebugs.shake.internal.domain.models.User) r8
            r4 = 0
            if (r8 == 0) goto L63
            java.lang.String r8 = r8.getUserId()
            goto L64
        L63:
            r8 = r4
        L64:
            if (r8 == 0) goto L7f
            int r5 = r8.length()
            if (r5 != 0) goto L6d
            goto L7f
        L6d:
            com.shakebugs.shake.internal.n9 r2 = r2.f41378b
            r0.f40093j = r4
            r0.f40094k = r4
            r0.n = r3
            java.lang.Object r7 = r2.b(r8, r7, r0)
            if (r7 != r1) goto L7c
        L7b:
            return r1
        L7c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L7f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.w8.a(com.shakebugs.shake.internal.w8$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
