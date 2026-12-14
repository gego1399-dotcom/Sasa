package i4;

import androidx.room.Q;
import androidx.room.S;
import de.C2960k;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;

/* renamed from: i4.E, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3680E implements S, InterfaceC3681F {

    /* renamed from: a, reason: collision with root package name */
    public final C2960k f46854a;

    /* renamed from: b, reason: collision with root package name */
    public final C3689h f46855b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f46856c;

    /* renamed from: d, reason: collision with root package name */
    public final kotlin.collections.m f46857d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f46858e;

    public C3680E(C2960k connectionElementKey, C3689h c3689h, boolean z5) {
        Intrinsics.d(connectionElementKey, "connectionElementKey");
        this.f46854a = connectionElementKey;
        this.f46855b = c3689h;
        this.f46856c = z5;
        this.f46857d = new kotlin.collections.m();
    }

    @Override // androidx.room.S
    public final Boolean a(Continuation continuation) {
        if (this.f46858e) {
            P4.y.J0(21, "Connection is recycled");
            throw null;
        }
        C3682a c3682a = (C3682a) continuation.getContext().get(this.f46854a);
        if (c3682a != null && c3682a.f46860b == this) {
            return Boolean.valueOf(!this.f46857d.isEmpty() || this.f46855b.f46883a.G());
        }
        P4.y.J0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // androidx.room.InterfaceC1417w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r7, kotlin.jvm.functions.Function1 r8, Cj.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof i4.C3679D
            if (r0 == 0) goto L13
            r0 = r9
            i4.D r0 = (i4.C3679D) r0
            int r1 = r0.f46853o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46853o = r1
            goto L18
        L13:
            i4.D r0 = new i4.D
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f46853o
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            i4.h r7 = r0.f46852l
            kotlin.jvm.functions.Function1 r8 = r0.f46851k
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.String r0 = r0.f46850j
            kotlin.ResultKt.a(r9)
            r9 = r7
            r7 = r0
            goto L6d
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.a(r9)
            boolean r9 = r6.f46858e
            r2 = 21
            if (r9 != 0) goto L96
            Aj.k r9 = r0.getContext()
            de.k r5 = r6.f46854a
            Aj.i r9 = r9.get(r5)
            i4.a r9 = (i4.C3682a) r9
            if (r9 == 0) goto L90
            i4.E r9 = r9.f46860b
            if (r9 != r6) goto L90
            i4.h r9 = r6.f46855b
            r0.f46850j = r7
            r2 = r8
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r0.f46851k = r2
            r0.f46852l = r9
            r0.f46853o = r3
            nl.a r2 = r9.f46884b
            java.lang.Object r0 = r2.a(r0)
            if (r0 != r1) goto L6d
            return r1
        L6d:
            i4.x r0 = new i4.x     // Catch: java.lang.Throwable -> L83
            i4.h r1 = r6.f46855b     // Catch: java.lang.Throwable -> L83
            q4.c r7 = r1.p2(r7)     // Catch: java.lang.Throwable -> L83
            r0.<init>(r6, r7)     // Catch: java.lang.Throwable -> L83
            java.lang.Object r7 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L85
            Rd.A0.n(r0, r4)     // Catch: java.lang.Throwable -> L83
            r9.c(r4)
            return r7
        L83:
            r7 = move-exception
            goto L8c
        L85:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L87
        L87:
            r8 = move-exception
            Rd.A0.n(r0, r7)     // Catch: java.lang.Throwable -> L83
            throw r8     // Catch: java.lang.Throwable -> L83
        L8c:
            r9.c(r4)
            throw r7
        L90:
            java.lang.String r7 = "Attempted to use connection on a different coroutine"
            P4.y.J0(r2, r7)
            throw r4
        L96:
            java.lang.String r7 = "Connection is recycled"
            P4.y.J0(r2, r7)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.C3680E.b(java.lang.String, kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    @Override // i4.InterfaceC3681F
    public final InterfaceC4643a c() {
        return this.f46855b;
    }

    @Override // androidx.room.S
    public final Object d(Q q5, Function2 function2, Cj.i iVar) {
        if (this.f46858e) {
            P4.y.J0(21, "Connection is recycled");
            throw null;
        }
        C3682a c3682a = (C3682a) iVar.getContext().get(this.f46854a);
        if (c3682a != null && c3682a.f46860b == this) {
            return g(q5, function2, iVar);
        }
        P4.y.J0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059 A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:12:0x0051, B:14:0x0059, B:19:0x0064, B:20:0x0092, B:24:0x006c, B:25:0x0071, B:26:0x0072, B:27:0x0078, B:28:0x007e), top: B:11:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:12:0x0051, B:14:0x0059, B:19:0x0064, B:20:0x0092, B:24:0x006c, B:25:0x0071, B:26:0x0072, B:27:0x0078, B:28:0x007e), top: B:11:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(androidx.room.Q r8, Cj.c r9) {
        /*
            r7 = this;
            kotlin.collections.m r0 = r7.f46857d
            java.lang.String r1 = "SAVEPOINT '"
            boolean r2 = r9 instanceof i4.C3676A
            if (r2 == 0) goto L17
            r2 = r9
            i4.A r2 = (i4.C3676A) r2
            int r3 = r2.n
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.n = r3
            goto L1c
        L17:
            i4.A r2 = new i4.A
            r2.<init>(r7, r9)
        L1c:
            java.lang.Object r9 = r2.f46842l
            java.lang.Object r3 = Bj.h.getCOROUTINE_SUSPENDED()
            int r4 = r2.n
            r5 = 1
            i4.h r6 = r7.f46855b
            if (r4 == 0) goto L3d
            if (r4 != r5) goto L35
            i4.h r8 = r2.f46841k
            androidx.room.Q r2 = r2.f46840j
            kotlin.ResultKt.a(r9)
            r9 = r8
            r8 = r2
            goto L50
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            kotlin.ResultKt.a(r9)
            r2.f46840j = r8
            r2.f46841k = r6
            r2.n = r5
            nl.a r9 = r6.f46884b
            java.lang.Object r9 = r9.a(r2)
            if (r9 != r3) goto L4f
            return r3
        L4f:
            r9 = r6
        L50:
            r2 = 0
            int r3 = r0.f50849c     // Catch: java.lang.Throwable -> L6a
            boolean r4 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6a
            if (r4 == 0) goto L7e
            int r8 = r8.ordinal()     // Catch: java.lang.Throwable -> L6a
            if (r8 == 0) goto L78
            if (r8 == r5) goto L72
            r1 = 2
            if (r8 != r1) goto L6c
            java.lang.String r8 = "BEGIN EXCLUSIVE TRANSACTION"
            P4.y.S(r8, r6)     // Catch: java.lang.Throwable -> L6a
            goto L92
        L6a:
            r8 = move-exception
            goto La0
        L6c:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L6a
            r8.<init>()     // Catch: java.lang.Throwable -> L6a
            throw r8     // Catch: java.lang.Throwable -> L6a
        L72:
            java.lang.String r8 = "BEGIN IMMEDIATE TRANSACTION"
            P4.y.S(r8, r6)     // Catch: java.lang.Throwable -> L6a
            goto L92
        L78:
            java.lang.String r8 = "BEGIN DEFERRED TRANSACTION"
            P4.y.S(r8, r6)     // Catch: java.lang.Throwable -> L6a
            goto L92
        L7e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6a
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L6a
            r8.append(r3)     // Catch: java.lang.Throwable -> L6a
            r1 = 39
            r8.append(r1)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L6a
            P4.y.S(r8, r6)     // Catch: java.lang.Throwable -> L6a
        L92:
            i4.z r8 = new i4.z     // Catch: java.lang.Throwable -> L6a
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L6a
            r0.addLast(r8)     // Catch: java.lang.Throwable -> L6a
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6a
            r9.c(r2)
            return r8
        La0:
            r9.c(r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.C3680E.e(androidx.room.Q, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:12:0x0051, B:14:0x0057, B:16:0x0061, B:18:0x006a, B:19:0x00a7, B:23:0x0072, B:24:0x0087, B:26:0x008d, B:27:0x0093, B:28:0x00ad, B:29:0x00b4), top: B:11:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad A[Catch: all -> 0x0070, TRY_ENTER, TryCatch #0 {all -> 0x0070, blocks: (B:12:0x0051, B:14:0x0057, B:16:0x0061, B:18:0x006a, B:19:0x00a7, B:23:0x0072, B:24:0x0087, B:26:0x008d, B:27:0x0093, B:28:0x00ad, B:29:0x00b4), top: B:11:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(boolean r9, Cj.c r10) {
        /*
            r8 = this;
            kotlin.collections.m r0 = r8.f46857d
            java.lang.String r1 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            java.lang.String r2 = "RELEASE SAVEPOINT '"
            boolean r3 = r10 instanceof i4.C3677B
            if (r3 == 0) goto L19
            r3 = r10
            i4.B r3 = (i4.C3677B) r3
            int r4 = r3.n
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.n = r4
            goto L1e
        L19:
            i4.B r3 = new i4.B
            r3.<init>(r8, r10)
        L1e:
            java.lang.Object r10 = r3.f46845l
            java.lang.Object r4 = Bj.h.getCOROUTINE_SUSPENDED()
            int r5 = r3.n
            r6 = 1
            i4.h r7 = r8.f46855b
            if (r5 == 0) goto L3d
            if (r5 != r6) goto L35
            boolean r9 = r3.f46843j
            i4.h r3 = r3.f46844k
            kotlin.ResultKt.a(r10)
            goto L50
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.a(r10)
            r3.f46844k = r7
            r3.f46843j = r9
            r3.n = r6
            nl.a r10 = r7.f46884b
            java.lang.Object r10 = r10.a(r3)
            if (r10 != r4) goto L4f
            return r4
        L4f:
            r3 = r7
        L50:
            r10 = 0
            boolean r4 = r0.isEmpty()     // Catch: java.lang.Throwable -> L70
            if (r4 != 0) goto Lad
            java.lang.Object r4 = kotlin.collections.CollectionsKt.m0(r0)     // Catch: java.lang.Throwable -> L70
            i4.z r4 = (i4.z) r4     // Catch: java.lang.Throwable -> L70
            r5 = 39
            if (r9 == 0) goto L87
            r4.getClass()     // Catch: java.lang.Throwable -> L70
            boolean r9 = r0.isEmpty()     // Catch: java.lang.Throwable -> L70
            if (r9 == 0) goto L72
            java.lang.String r9 = "END TRANSACTION"
            P4.y.S(r9, r7)     // Catch: java.lang.Throwable -> L70
            goto La7
        L70:
            r9 = move-exception
            goto Lb5
        L72:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L70
            int r0 = r4.f46941a     // Catch: java.lang.Throwable -> L70
            r9.append(r0)     // Catch: java.lang.Throwable -> L70
            r9.append(r5)     // Catch: java.lang.Throwable -> L70
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L70
            P4.y.S(r9, r7)     // Catch: java.lang.Throwable -> L70
            goto La7
        L87:
            boolean r9 = r0.isEmpty()     // Catch: java.lang.Throwable -> L70
            if (r9 == 0) goto L93
            java.lang.String r9 = "ROLLBACK TRANSACTION"
            P4.y.S(r9, r7)     // Catch: java.lang.Throwable -> L70
            goto La7
        L93:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r9.<init>(r1)     // Catch: java.lang.Throwable -> L70
            int r0 = r4.f46941a     // Catch: java.lang.Throwable -> L70
            r9.append(r0)     // Catch: java.lang.Throwable -> L70
            r9.append(r5)     // Catch: java.lang.Throwable -> L70
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L70
            P4.y.S(r9, r7)     // Catch: java.lang.Throwable -> L70
        La7:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L70
            r3.c(r10)
            return r9
        Lad:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "Not in a transaction"
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L70
            throw r9     // Catch: java.lang.Throwable -> L70
        Lb5:
            r3.c(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.C3680E.f(boolean, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(1:(2:21|22)(1:(2:15|16)(3:18|19|20)))(5:23|24|(1:26)|27|(1:30)(1:29)))(1:32))(3:36|(1:38)|39)|33|(4:35|(0)|27|(0))|30))|53|6|7|(0)(0)|33|(0)|30|(3:(0)|(1:49)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006e, code lost:
    
        if (e(r9, r0) == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0045, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a3, code lost:
    
        if (r10 != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a5, code lost:
    
        kotlin.jvm.internal.k.i(r10, r11);
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        throw r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a0, code lost:
    
        if (f(false, r0) != r1) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [i4.E] */
    /* JADX WARN: Type inference failed for: r9v13, types: [int] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(androidx.room.Q r9, kotlin.jvm.functions.Function2 r10, Cj.c r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof i4.C3678C
            if (r0 == 0) goto L13
            r0 = r11
            i4.C r0 = (i4.C3678C) r0
            int r1 = r0.f46849o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46849o = r1
            goto L18
        L13:
            i4.C r0 = new i4.C
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f46849o
            r3 = 0
            r4 = 5
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L5f
            if (r2 == r7) goto L56
            if (r2 == r6) goto L4d
            if (r2 == r5) goto L47
            r9 = 4
            if (r2 == r9) goto L47
            if (r2 == r4) goto L3a
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            java.lang.Throwable r9 = r0.f46847k
            java.lang.Object r10 = r0.f46846j
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            kotlin.ResultKt.a(r11)     // Catch: android.database.SQLException -> L45
            goto La8
        L45:
            r11 = move-exception
            goto La3
        L47:
            java.lang.Object r9 = r0.f46846j
            kotlin.ResultKt.a(r11)
            return r9
        L4d:
            int r9 = r0.f46848l
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Throwable -> L53
            goto L85
        L53:
            r9 = move-exception
            r10 = r9
            goto L94
        L56:
            java.lang.Object r9 = r0.f46846j
            r10 = r9
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            kotlin.ResultKt.a(r11)
            goto L71
        L5f:
            kotlin.ResultKt.a(r11)
            if (r9 != 0) goto L66
            androidx.room.Q r9 = androidx.room.Q.f22388a
        L66:
            r0.f46846j = r10
            r0.f46849o = r7
            java.lang.Object r9 = r8.e(r9, r0)
            if (r9 != r1) goto L71
            goto La2
        L71:
            i4.y r9 = new i4.y     // Catch: java.lang.Throwable -> L53
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L53
            r11 = 0
            r0.f46846j = r11     // Catch: java.lang.Throwable -> L53
            r0.f46848l = r7     // Catch: java.lang.Throwable -> L53
            r0.f46849o = r6     // Catch: java.lang.Throwable -> L53
            java.lang.Object r11 = r10.invoke(r9, r0)     // Catch: java.lang.Throwable -> L53
            if (r11 != r1) goto L84
            goto La2
        L84:
            r9 = r7
        L85:
            if (r9 == 0) goto L88
            r3 = r7
        L88:
            r0.f46846j = r11
            r0.f46849o = r5
            java.lang.Object r9 = r8.f(r3, r0)
            if (r9 != r1) goto L93
            goto La2
        L93:
            return r11
        L94:
            throw r10     // Catch: java.lang.Throwable -> L95
        L95:
            r9 = move-exception
            r0.f46846j = r10     // Catch: android.database.SQLException -> L45
            r0.f46847k = r9     // Catch: android.database.SQLException -> L45
            r0.f46849o = r4     // Catch: android.database.SQLException -> L45
            java.lang.Object r10 = r8.f(r3, r0)     // Catch: android.database.SQLException -> L45
            if (r10 != r1) goto La8
        La2:
            return r1
        La3:
            if (r10 == 0) goto La9
            kotlin.jvm.internal.k.i(r10, r11)
        La8:
            throw r9
        La9:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.C3680E.g(androidx.room.Q, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }
}
