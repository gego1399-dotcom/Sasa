package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.data.db.models.DbUser;
import com.shakebugs.shake.internal.domain.models.User;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import java.util.Map;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ja implements ia {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2758k1 f40741a;

    /* renamed from: b, reason: collision with root package name */
    private final v7 f40742b;

    /* renamed from: c, reason: collision with root package name */
    private final ha f40743c;

    /* renamed from: d, reason: collision with root package name */
    private final C2786r2 f40744d;

    public static final class a implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f40745a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ja f40746b;

        /* renamed from: com.shakebugs.shake.internal.ja$a$a, reason: collision with other inner class name */
        public static final class C0016a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f40747a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ja f40748b;

            /* renamed from: com.shakebugs.shake.internal.ja$a$a$a, reason: collision with other inner class name */
            public static final class C0017a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f40749a;

                /* renamed from: b, reason: collision with root package name */
                int f40750b;

                public C0017a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f40749a = obj;
                    this.f40750b |= LinearLayoutManager.INVALID_OFFSET;
                    return C0016a.this.emit(null, this);
                }
            }

            public C0016a(InterfaceC3448j interfaceC3448j, ja jaVar) {
                this.f40747a = interfaceC3448j;
                this.f40748b = jaVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.shakebugs.shake.internal.ja.a.C0016a.C0017a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.shakebugs.shake.internal.ja$a$a$a r0 = (com.shakebugs.shake.internal.ja.a.C0016a.C0017a) r0
                    int r1 = r0.f40750b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40750b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.ja$a$a$a r0 = new com.shakebugs.shake.internal.ja$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f40749a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f40750b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.a(r6)
                    gl.j r6 = r4.f40747a
                    com.shakebugs.shake.internal.data.db.models.DbUser r5 = (com.shakebugs.shake.internal.data.db.models.DbUser) r5
                    com.shakebugs.shake.internal.ja r2 = r4.f40748b
                    com.shakebugs.shake.internal.ha r2 = com.shakebugs.shake.internal.ja.a(r2)
                    com.shakebugs.shake.internal.domain.models.User r5 = r2.a(r5)
                    r0.f40750b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.ja.a.C0016a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC3447i interfaceC3447i, ja jaVar) {
            this.f40745a = interfaceC3447i;
            this.f40746b = jaVar;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f40745a.collect(new C0016a(interfaceC3448j, this.f40746b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public ja(InterfaceC2758k1 db2, v7 api, ha mapper, C2786r2 firebaseTokenStorage) {
        Intrinsics.d(db2, "db");
        Intrinsics.d(api, "api");
        Intrinsics.d(mapper, "mapper");
        Intrinsics.d(firebaseTokenStorage, "firebaseTokenStorage");
        this.f40741a = db2;
        this.f40742b = api;
        this.f40743c = mapper;
        this.f40744d = firebaseTokenStorage;
    }

    @Override // com.shakebugs.shake.internal.ia
    public User b() {
        DbUser f6 = this.f40741a.f();
        if (f6 == null) {
            return null;
        }
        return this.f40743c.a(f6);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(2:24|(1:26)))|11|12|13))|28|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.shakebugs.shake.internal.ia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.shakebugs.shake.internal.T0
            if (r0 == 0) goto L13
            r0 = r5
            com.shakebugs.shake.internal.T0 r0 = (com.shakebugs.shake.internal.T0) r0
            int r1 = r0.f40226l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40226l = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.T0 r0 = new com.shakebugs.shake.internal.T0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f40224j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f40226l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)     // Catch: java.lang.Exception -> L53
            goto L53
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.shakebugs.shake.internal.k1 r5 = r4.f40741a
            r5.p()
            com.shakebugs.shake.internal.r2 r5 = r4.f40744d     // Catch: java.lang.Exception -> L53
            java.lang.String r5 = r5.b()     // Catch: java.lang.Exception -> L53
            if (r5 == 0) goto L53
            boolean r2 = kotlin.text.StringsKt.G1(r5)     // Catch: java.lang.Exception -> L53
            if (r2 == 0) goto L48
            goto L53
        L48:
            com.shakebugs.shake.internal.v7 r2 = r4.f40742b     // Catch: java.lang.Exception -> L53
            r0.f40226l = r3     // Catch: java.lang.Exception -> L53
            java.lang.Object r5 = r2.a(r5, r0)     // Catch: java.lang.Exception -> L53
            if (r5 != r1) goto L53
            return r1
        L53:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.ja.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.shakebugs.shake.internal.ia
    public Object d(Continuation continuation) {
        DbUser f6 = this.f40741a.f();
        if (f6 == null) {
            return null;
        }
        return this.f40743c.a(f6);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.shakebugs.shake.internal.ia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.shakebugs.shake.internal.U0
            if (r0 == 0) goto L13
            r0 = r8
            com.shakebugs.shake.internal.U0 r0 = (com.shakebugs.shake.internal.U0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.U0 r0 = new com.shakebugs.shake.internal.U0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f40239l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            com.shakebugs.shake.internal.data.db.models.DbUser r1 = r0.f40238k
            com.shakebugs.shake.internal.ja r0 = r0.f40237j
            kotlin.ResultKt.a(r8)
            goto L67
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L35:
            kotlin.ResultKt.a(r8)
            com.shakebugs.shake.internal.k1 r8 = r7.f40741a
            com.shakebugs.shake.internal.data.db.models.DbUser r8 = r8.f()
            com.shakebugs.shake.internal.r2 r2 = r7.f40744d
            java.lang.String r2 = r2.b()
            com.shakebugs.shake.internal.data.api.models.UpdateUserRequest r4 = new com.shakebugs.shake.internal.data.api.models.UpdateUserRequest
            java.lang.String r5 = r8.getEndUserId()
            java.util.Map r6 = r8.getMetadata()
            r4.<init>(r5, r6, r2)
            com.shakebugs.shake.internal.v7 r2 = r7.f40742b
            java.lang.String r5 = r8.getUserId()
            r0.f40237j = r7
            r0.f40238k = r8
            r0.n = r3
            java.lang.Object r0 = r2.a(r5, r4, r0)
            if (r0 != r1) goto L64
            return r1
        L64:
            r1 = r8
            r8 = r0
            r0 = r7
        L67:
            Em.V r8 = (Em.V) r8
            Gl.I r2 = r8.f4411a
            java.lang.Object r4 = r8.f4412b
            boolean r2 = r2.b()
            if (r2 == 0) goto La0
            if (r4 == 0) goto La0
            com.shakebugs.shake.internal.data.api.models.UpdateUserResponse r4 = (com.shakebugs.shake.internal.data.api.models.UpdateUserResponse) r4
            java.lang.String r8 = r4.getId()
            r1.setUserId(r8)
            java.lang.String r8 = r4.getEndUserId()
            if (r8 != 0) goto L86
            java.lang.String r8 = ""
        L86:
            r1.setEndUserId(r8)
            java.util.Map r8 = r4.getMetadata()
            if (r8 != 0) goto L94
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
        L94:
            r1.setMetadata(r8)
            r1.setSynced(r3)
            com.shakebugs.shake.internal.k1 r8 = r0.f40741a
            r8.a(r1)
            goto Lb5
        La0:
            Gl.I r8 = r8.f4411a
            int r8 = r8.f5855d
            r2 = 403(0x193, float:5.65E-43)
            if (r8 != r2) goto Lb5
            java.lang.String r8 = "Cannot update user, username already exists. Marking user as synced..."
            com.shakebugs.shake.internal.d4.c(r8)
            r1.setSynced(r3)
            com.shakebugs.shake.internal.k1 r8 = r0.f40741a
            r8.a(r1)
        Lb5:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.ja.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.shakebugs.shake.internal.ia
    public InterfaceC3447i a() {
        InterfaceC3447i a2 = this.f40741a.a();
        Intrinsics.c(a2, "db.observeUser()");
        a aVar = new a(a2, this);
        C4061e c4061e = dl.W.f42970a;
        return gl.a0.p(aVar, ExecutorC4060d.f50774b);
    }

    @Override // com.shakebugs.shake.internal.ia
    public Object b(String str, Continuation continuation) {
        DbUser f6 = this.f40741a.f();
        f6.setEndUserId(str);
        f6.setSynced(false);
        this.f40741a.a(f6);
        return Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.ia
    public Object a(String str, Continuation continuation) {
        DbUser dbUser = new DbUser(0, null, null, null, false, 31, null);
        dbUser.setEndUserId(str);
        dbUser.setSynced(false);
        this.f40741a.a(dbUser);
        return Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.ia
    public Object b(Continuation continuation) {
        String userId;
        DbUser f6 = this.f40741a.f();
        return Boolean.valueOf((f6 == null || (userId = f6.getUserId()) == null || userId.length() <= 0) ? false : true);
    }

    @Override // com.shakebugs.shake.internal.ia
    public Object a(Map map, Continuation continuation) {
        DbUser f6 = this.f40741a.f();
        f6.setMetadata(map);
        f6.setSynced(false);
        this.f40741a.a(f6);
        return Unit.INSTANCE;
    }

    @Override // com.shakebugs.shake.internal.ia
    public Object a(boolean z5, Continuation continuation) {
        DbUser f6 = this.f40741a.f();
        f6.setSynced(z5);
        this.f40741a.a(f6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.shakebugs.shake.internal.ia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.shakebugs.shake.internal.S0
            if (r0 == 0) goto L13
            r0 = r8
            com.shakebugs.shake.internal.S0 r0 = (com.shakebugs.shake.internal.S0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.S0 r0 = new com.shakebugs.shake.internal.S0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f40217l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            com.shakebugs.shake.internal.data.db.models.DbUser r1 = r0.f40216k
            com.shakebugs.shake.internal.ja r0 = r0.f40215j
            kotlin.ResultKt.a(r8)
            goto L63
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L35:
            kotlin.ResultKt.a(r8)
            com.shakebugs.shake.internal.k1 r8 = r7.f40741a
            com.shakebugs.shake.internal.data.db.models.DbUser r8 = r8.f()
            com.shakebugs.shake.internal.r2 r2 = r7.f40744d
            java.lang.String r2 = r2.b()
            com.shakebugs.shake.internal.data.api.models.RegisterUserRequest r4 = new com.shakebugs.shake.internal.data.api.models.RegisterUserRequest
            java.lang.String r5 = r8.getEndUserId()
            java.util.Map r6 = r8.getMetadata()
            r4.<init>(r5, r6, r2)
            com.shakebugs.shake.internal.v7 r2 = r7.f40742b
            r0.f40215j = r7
            r0.f40216k = r8
            r0.n = r3
            java.lang.Object r0 = r2.a(r4, r0)
            if (r0 != r1) goto L60
            return r1
        L60:
            r1 = r8
            r8 = r0
            r0 = r7
        L63:
            com.shakebugs.shake.internal.data.api.models.RegisterUserResponse r8 = (com.shakebugs.shake.internal.data.api.models.RegisterUserResponse) r8
            java.lang.String r2 = r8.getId()
            r1.setUserId(r2)
            java.lang.String r2 = r8.getEndUserId()
            if (r2 != 0) goto L74
            java.lang.String r2 = ""
        L74:
            r1.setEndUserId(r2)
            java.util.Map r8 = r8.getMetadata()
            if (r8 != 0) goto L82
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
        L82:
            r1.setMetadata(r8)
            r1.setSynced(r3)
            com.shakebugs.shake.internal.k1 r8 = r0.f40741a
            r8.a(r1)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.ja.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
