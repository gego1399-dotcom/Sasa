package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u2 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final n9 f41221b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f41222c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f41223a;

        public a(String ticketId) {
            Intrinsics.d(ticketId, "ticketId");
            this.f41223a = ticketId;
        }

        public final String a() {
            return this.f41223a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f41223a, ((a) obj).f41223a);
        }

        public int hashCode() {
            return this.f41223a.hashCode();
        }

        public String toString() {
            return Rh.C.s(new StringBuilder("Params(ticketId="), this.f41223a, ')');
        }
    }

    public static final class b implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f41224a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f41225b;

        public static final class a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f41226a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f41227b;

            /* renamed from: com.shakebugs.shake.internal.u2$b$a$a, reason: collision with other inner class name */
            public static final class C0029a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f41228a;

                /* renamed from: b, reason: collision with root package name */
                int f41229b;

                public C0029a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f41228a = obj;
                    this.f41229b |= LinearLayoutManager.INVALID_OFFSET;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3448j interfaceC3448j, String str) {
                this.f41226a = interfaceC3448j;
                this.f41227b = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.shakebugs.shake.internal.u2.b.a.C0029a
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.shakebugs.shake.internal.u2$b$a$a r0 = (com.shakebugs.shake.internal.u2.b.a.C0029a) r0
                    int r1 = r0.f41229b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41229b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.u2$b$a$a r0 = new com.shakebugs.shake.internal.u2$b$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f41228a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f41229b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r9)
                    goto L91
                L29:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L31:
                    kotlin.ResultKt.a(r9)
                    gl.j r9 = r7.f41226a
                    java.util.List r8 = (java.util.List) r8
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.Iterator r8 = r8.iterator()
                L41:
                    boolean r4 = r8.hasNext()
                    if (r4 == 0) goto L5e
                    java.lang.Object r4 = r8.next()
                    r5 = r4
                    com.shakebugs.shake.internal.domain.models.ChatMessage r5 = (com.shakebugs.shake.internal.domain.models.ChatMessage) r5
                    java.lang.String r5 = r5.getTicketId()
                    java.lang.String r6 = r7.f41227b
                    boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
                    if (r5 != 0) goto L41
                    r2.add(r4)
                    goto L41
                L5e:
                    boolean r8 = r2.isEmpty()
                    if (r8 == 0) goto L65
                    goto L83
                L65:
                    java.util.Iterator r8 = r2.iterator()
                L69:
                    boolean r2 = r8.hasNext()
                    if (r2 == 0) goto L83
                    java.lang.Object r2 = r8.next()
                    com.shakebugs.shake.internal.domain.models.ChatMessage r2 = (com.shakebugs.shake.internal.domain.models.ChatMessage) r2
                    java.lang.Boolean r2 = r2.getRead()
                    java.lang.Boolean r4 = java.lang.Boolean.FALSE
                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                    if (r2 == 0) goto L69
                    r8 = r3
                    goto L84
                L83:
                    r8 = 0
                L84:
                    java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
                    r0.f41229b = r3
                    java.lang.Object r8 = r9.emit(r8, r0)
                    if (r8 != r1) goto L91
                    return r1
                L91:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.u2.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(InterfaceC3447i interfaceC3447i, String str) {
            this.f41224a = interfaceC3447i;
            this.f41225b = str;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f41224a.collect(new a(interfaceC3448j, this.f41225b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public u2(n9 ticketRepository, ia userRepository) {
        Intrinsics.d(ticketRepository, "ticketRepository");
        Intrinsics.d(userRepository, "userRepository");
        this.f41221b = ticketRepository;
        this.f41222c = userRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.u2.a r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.shakebugs.shake.internal.X1
            if (r0 == 0) goto L13
            r0 = r6
            com.shakebugs.shake.internal.X1 r0 = (com.shakebugs.shake.internal.X1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.X1 r0 = new com.shakebugs.shake.internal.X1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f40259l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.String r5 = r0.f40258k
            com.shakebugs.shake.internal.u2 r0 = r0.f40257j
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
            com.shakebugs.shake.internal.ia r6 = r4.f41222c
            r0.f40257j = r4
            r0.f40258k = r5
            r0.n = r3
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r0 = r4
        L52:
            com.shakebugs.shake.internal.domain.models.User r6 = (com.shakebugs.shake.internal.domain.models.User) r6
            if (r6 == 0) goto L5b
            java.lang.String r6 = r6.getUserId()
            goto L5c
        L5b:
            r6 = 0
        L5c:
            if (r6 == 0) goto L71
            int r6 = r6.length()
            if (r6 != 0) goto L65
            goto L71
        L65:
            com.shakebugs.shake.internal.n9 r6 = r0.f41221b
            gl.i r6 = r6.c()
            com.shakebugs.shake.internal.u2$b r0 = new com.shakebugs.shake.internal.u2$b
            r0.<init>(r6, r5)
            return r0
        L71:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            O9.g r6 = new O9.g
            r0 = 1
            r6.<init>(r0, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.u2.a(com.shakebugs.shake.internal.u2$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
