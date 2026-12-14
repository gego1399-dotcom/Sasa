package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n7 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final n9 f40874b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f40875c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f40876a;

        /* renamed from: b, reason: collision with root package name */
        private final String f40877b;

        public a(String ticketId, String message) {
            Intrinsics.d(ticketId, "ticketId");
            Intrinsics.d(message, "message");
            this.f40876a = ticketId;
            this.f40877b = message;
        }

        public final String a() {
            return this.f40877b;
        }

        public final String b() {
            return this.f40876a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f40876a, aVar.f40876a) && Intrinsics.areEqual(this.f40877b, aVar.f40877b);
        }

        public int hashCode() {
            return this.f40877b.hashCode() + (this.f40876a.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Params(ticketId=");
            sb2.append(this.f40876a);
            sb2.append(", message=");
            return Rh.C.s(sb2, this.f40877b, ')');
        }
    }

    public n7(n9 ticketRepository, ia userRepository) {
        Intrinsics.d(ticketRepository, "ticketRepository");
        Intrinsics.d(userRepository, "userRepository");
        this.f40874b = ticketRepository;
        this.f40875c = userRepository;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        if (r4.a(r9, r2, r8, r0) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.n7.a r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.shakebugs.shake.internal.H1
            if (r0 == 0) goto L13
            r0 = r9
            com.shakebugs.shake.internal.H1 r0 = (com.shakebugs.shake.internal.H1) r0
            int r1 = r0.f40104o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40104o = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.H1 r0 = new com.shakebugs.shake.internal.H1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f40104o
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.a(r9)
            goto L9d
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            java.lang.String r8 = r0.f40103l
            java.lang.String r2 = r0.f40102k
            com.shakebugs.shake.internal.n7 r4 = r0.f40101j
            kotlin.ResultKt.a(r9)
            goto L68
        L3f:
            kotlin.ResultKt.a(r9)
            java.lang.String r9 = ""
            if (r8 == 0) goto L4c
            java.lang.String r2 = r8.b()
            if (r2 != 0) goto L4d
        L4c:
            r2 = r9
        L4d:
            if (r8 == 0) goto L55
            java.lang.String r8 = r8.a()
            if (r8 != 0) goto L56
        L55:
            r8 = r9
        L56:
            com.shakebugs.shake.internal.ia r9 = r7.f40875c
            r0.f40101j = r7
            r0.f40102k = r2
            r0.f40103l = r8
            r0.f40104o = r4
            java.lang.Object r9 = r9.d(r0)
            if (r9 != r1) goto L67
            goto L9c
        L67:
            r4 = r7
        L68:
            com.shakebugs.shake.internal.domain.models.User r9 = (com.shakebugs.shake.internal.domain.models.User) r9
            r5 = 0
            if (r9 == 0) goto L72
            java.lang.String r9 = r9.getUserId()
            goto L73
        L72:
            r9 = r5
        L73:
            if (r9 == 0) goto La0
            int r6 = r9.length()
            if (r6 != 0) goto L7c
            goto La0
        L7c:
            java.lang.CharSequence r8 = kotlin.text.StringsKt.i2(r8)
            java.lang.String r8 = r8.toString()
            java.lang.CharSequence r8 = kotlin.text.StringsKt.j2(r8)
            java.lang.String r8 = r8.toString()
            com.shakebugs.shake.internal.n9 r4 = r4.f40874b
            r0.f40101j = r5
            r0.f40102k = r5
            r0.f40103l = r5
            r0.f40104o = r3
            java.lang.Object r8 = r4.a(r9, r2, r8, r0)
            if (r8 != r1) goto L9d
        L9c:
            return r1
        L9d:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        La0:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.n7.a(com.shakebugs.shake.internal.n7$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
