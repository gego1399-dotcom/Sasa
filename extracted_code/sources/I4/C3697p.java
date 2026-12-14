package i4;

import androidx.room.Q;
import androidx.room.S;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;

/* renamed from: i4.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3697p implements S, InterfaceC3681F {

    /* renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.i f46907a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4643a f46908b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicInteger f46909c;

    /* renamed from: d, reason: collision with root package name */
    public Q f46910d;

    /* JADX WARN: Multi-variable type inference failed */
    public C3697p(Function2 function2, InterfaceC4643a delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f46907a = (kotlin.jvm.internal.i) function2;
        this.f46908b = delegate;
        this.f46909c = new AtomicInteger(0);
    }

    @Override // androidx.room.S
    public final Boolean a(Continuation continuation) {
        return Boolean.valueOf(this.f46910d != null || this.f46908b.G());
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x004f, code lost:
    
        if (r8 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.i] */
    @Override // androidx.room.InterfaceC1417w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r6, kotlin.jvm.functions.Function1 r7, Cj.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof i4.C3694m
            if (r0 == 0) goto L13
            r0 = r8
            i4.m r0 = (i4.C3694m) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            i4.m r0 = new i4.m
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f46900l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r8)
            return r8
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.jvm.functions.Function1 r6 = r0.f46899k
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.String r6 = r0.f46898j
            kotlin.ResultKt.a(r8)
            goto L52
        L3f:
            kotlin.ResultKt.a(r8)
            r0.f46898j = r6
            r8 = r7
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r0.f46899k = r8
            r0.n = r4
            java.lang.Boolean r8 = r5.a(r0)
            if (r8 != r1) goto L52
            goto L6e
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r2 = 0
            if (r8 == 0) goto L70
            i4.n r8 = new i4.n
            r8.<init>(r5, r6, r7, r2)
            r0.f46898j = r2
            r0.f46899k = r2
            r0.n = r3
            kotlin.jvm.internal.i r6 = r5.f46907a
            java.lang.Object r6 = r6.invoke(r8, r0)
            if (r6 != r1) goto L6f
        L6e:
            return r1
        L6f:
            return r6
        L70:
            q4.a r8 = r5.f46908b
            q4.c r6 = r8.p2(r6)
            java.lang.Object r7 = r7.invoke(r6)     // Catch: java.lang.Throwable -> L7e
            Rd.A0.n(r6, r2)
            return r7
        L7e:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L80
        L80:
            r8 = move-exception
            Rd.A0.n(r6, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.C3697p.b(java.lang.String, kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    @Override // i4.InterfaceC3681F
    public final InterfaceC4643a c() {
        return this.f46908b;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.i] */
    @Override // androidx.room.S
    public final Object d(Q q5, Function2 function2, Cj.i iVar) {
        Object invoke = this.f46907a.invoke(new C3696o(this, q5, function2, null), iVar);
        Bj.h.getCOROUTINE_SUSPENDED();
        return invoke;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(androidx.room.Q r9, kotlin.jvm.functions.Function2 r10, Cj.c r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof i4.C3693l
            if (r0 == 0) goto L13
            r0 = r11
            i4.l r0 = (i4.C3693l) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            i4.l r0 = new i4.l
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f46896k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            java.lang.String r3 = "ROLLBACK TRANSACTION"
            r4 = 0
            java.util.concurrent.atomic.AtomicInteger r5 = r8.f46909c
            r6 = 1
            q4.a r7 = r8.f46908b
            if (r2 == 0) goto L3c
            if (r2 != r6) goto L34
            int r6 = r0.f46895j
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Throwable -> L32
            goto L79
        L32:
            r9 = move-exception
            goto L8d
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            kotlin.ResultKt.a(r11)
            int r11 = r9.ordinal()
            if (r11 == 0) goto L5c
            if (r11 == r6) goto L56
            r2 = 2
            if (r11 != r2) goto L50
            java.lang.String r11 = "BEGIN EXCLUSIVE TRANSACTION"
            P4.y.S(r11, r7)
            goto L61
        L50:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L56:
            java.lang.String r11 = "BEGIN IMMEDIATE TRANSACTION"
            P4.y.S(r11, r7)
            goto L61
        L5c:
            java.lang.String r11 = "BEGIN DEFERRED TRANSACTION"
            P4.y.S(r11, r7)
        L61:
            int r11 = r5.incrementAndGet()
            if (r11 <= 0) goto L69
            r8.f46910d = r9
        L69:
            i4.k r9 = new i4.k     // Catch: java.lang.Throwable -> L32
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L32
            r0.f46895j = r6     // Catch: java.lang.Throwable -> L32
            r0.m = r6     // Catch: java.lang.Throwable -> L32
            java.lang.Object r11 = r10.invoke(r9, r0)     // Catch: java.lang.Throwable -> L32
            if (r11 != r1) goto L79
            return r1
        L79:
            int r9 = r5.decrementAndGet()
            if (r9 != 0) goto L81
            r8.f46910d = r4
        L81:
            if (r6 == 0) goto L89
            java.lang.String r9 = "END TRANSACTION"
            P4.y.S(r9, r7)
            return r11
        L89:
            P4.y.S(r3, r7)
            return r11
        L8d:
            throw r9     // Catch: java.lang.Throwable -> L8e
        L8e:
            r10 = move-exception
            int r11 = r5.decrementAndGet()     // Catch: android.database.SQLException -> L98
            if (r11 != 0) goto L9a
            r8.f46910d = r4     // Catch: android.database.SQLException -> L98
            goto L9a
        L98:
            r11 = move-exception
            goto L9e
        L9a:
            P4.y.S(r3, r7)     // Catch: android.database.SQLException -> L98
            goto La1
        L9e:
            kotlin.jvm.internal.k.i(r9, r11)
        La1:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.C3697p.e(androidx.room.Q, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }
}
