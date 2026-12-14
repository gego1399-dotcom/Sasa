package B;

import D.C0229b;
import F.C0335h;
import F.InterfaceC0327d;
import V3.C0983m;
import am.C1213b;
import android.content.Context;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import androidx.lifecycle.EnumC1343q;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.wallet.WalletComponent;
import com.google.android.recaptcha.internal.B2;
import com.google.android.recaptcha.internal.C2386b3;
import com.google.android.recaptcha.internal.C2448i2;
import com.google.android.recaptcha.internal.C2449i3;
import com.google.android.recaptcha.internal.C2501o1;
import com.google.android.recaptcha.internal.C2504o4;
import com.google.android.recaptcha.internal.C2554u1;
import com.google.android.recaptcha.internal.C2565v3;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.L6;
import com.google.android.recaptcha.internal.O2;
import com.google.android.recaptcha.internal.R4;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.shakebugs.shake.internal.data.db.models.DbTicket;
import com.shakebugs.shake.internal.o9;
import dl.C3056n;
import gl.InterfaceC3447i;
import h0.InterfaceC3475b0;
import io.ktor.utils.io.C3790m;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import nl.C4452c;

/* renamed from: B.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0134f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1171j;

    /* renamed from: k, reason: collision with root package name */
    public int f1172k;

    /* renamed from: l, reason: collision with root package name */
    public Object f1173l;
    public Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1174o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0134f(gl.e0 e0Var, InterfaceC3447i interfaceC3447i, gl.l0 l0Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f1171j = 24;
        this.n = e0Var;
        this.m = interfaceC3447i;
        this.f1174o = l0Var;
        this.f1173l = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object d(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f1173l
            com.shakebugs.shake.internal.o9 r0 = (com.shakebugs.shake.internal.o9) r0
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r13.f1172k
            r3 = 1
            if (r2 == 0) goto L1c
            if (r2 != r3) goto L14
            kotlin.ResultKt.a(r14)     // Catch: java.lang.Exception -> L9c
            goto L9c
        L14:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1c:
            kotlin.ResultKt.a(r14)
            com.shakebugs.shake.internal.k1 r14 = com.shakebugs.shake.internal.o9.b(r0)     // Catch: java.lang.Exception -> L9c
            java.util.List r14 = r14.i()     // Catch: java.lang.Exception -> L9c
            java.lang.String r2 = "participants"
            kotlin.jvm.internal.Intrinsics.c(r14, r2)     // Catch: java.lang.Exception -> L9c
            java.util.Iterator r14 = r14.iterator()     // Catch: java.lang.Exception -> L9c
        L30:
            boolean r2 = r14.hasNext()     // Catch: java.lang.Exception -> L9c
            if (r2 == 0) goto L4a
            java.lang.Object r2 = r14.next()     // Catch: java.lang.Exception -> L9c
            r4 = r2
            com.shakebugs.shake.internal.data.db.models.DbChatParticipant r4 = (com.shakebugs.shake.internal.data.db.models.DbChatParticipant) r4     // Catch: java.lang.Exception -> L9c
            java.lang.String r4 = r4.getRole()     // Catch: java.lang.Exception -> L9c
            java.lang.String r5 = "MOBILE_SDK"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)     // Catch: java.lang.Exception -> L9c
            if (r4 == 0) goto L30
            goto L4b
        L4a:
            r2 = 0
        L4b:
            com.shakebugs.shake.internal.data.db.models.DbChatParticipant r2 = (com.shakebugs.shake.internal.data.db.models.DbChatParticipant) r2     // Catch: java.lang.Exception -> L9c
            if (r2 == 0) goto L58
            java.lang.String r14 = r2.getId()     // Catch: java.lang.Exception -> L9c
            if (r14 != 0) goto L56
            goto L58
        L56:
            r12 = r14
            goto L5b
        L58:
            java.lang.String r14 = ""
            goto L56
        L5b:
            java.util.UUID r14 = java.util.UUID.randomUUID()     // Catch: java.lang.Exception -> L9c
            java.lang.String r5 = r14.toString()     // Catch: java.lang.Exception -> L9c
            java.lang.String r14 = "randomUUID().toString()"
            kotlin.jvm.internal.Intrinsics.c(r5, r14)     // Catch: java.lang.Exception -> L9c
            java.lang.String r11 = com.shakebugs.shake.internal.C2762l1.a()     // Catch: java.lang.Exception -> L9c
            com.shakebugs.shake.internal.data.db.models.DbChatMessage r4 = new com.shakebugs.shake.internal.data.db.models.DbChatMessage     // Catch: java.lang.Exception -> L9c
            java.lang.Object r14 = r13.n     // Catch: java.lang.Exception -> L9c
            r6 = r14
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L9c
            java.lang.Object r14 = r13.m     // Catch: java.lang.Exception -> L9c
            r10 = r14
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L9c
            r7 = 0
            r8 = 0
            r9 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L9c
            com.shakebugs.shake.internal.o9.a(r0, r4)     // Catch: java.lang.Exception -> L9c
            com.shakebugs.shake.internal.k1 r14 = com.shakebugs.shake.internal.o9.b(r0)     // Catch: java.lang.Exception -> L9c
            r14.a(r4)     // Catch: java.lang.Exception -> L9c
            java.lang.Object r14 = r13.m     // Catch: java.lang.Exception -> L9c
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L9c
            com.shakebugs.shake.internal.o9.a(r0, r14)     // Catch: java.lang.Exception -> L9c
            java.lang.Object r14 = r13.f1174o     // Catch: java.lang.Exception -> L9c
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L9c
            r13.f1172k = r3     // Catch: java.lang.Exception -> L9c
            java.lang.Object r14 = r0.b(r14, r5, r13)     // Catch: java.lang.Exception -> L9c
            if (r14 != r1) goto L9c
            return r1
        L9c:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0134f.d(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0061, code lost:
    
        if (r2.collect(r3, r8) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r2.collect(r3, r8) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (gl.a0.m(r9, r1, r8) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        if (r9 == r0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.m
            r2 = r0
            gl.i r2 = (gl.InterfaceC3447i) r2
            java.lang.Object r0 = r8.f1174o
            r3 = r0
            gl.l0 r3 = (gl.l0) r3
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f1172k
            r7 = 4
            r4 = 3
            r5 = 1
            r6 = 2
            if (r1 == 0) goto L30
            if (r1 == r5) goto L2b
            if (r1 == r6) goto L27
            if (r1 == r4) goto L2b
            if (r1 != r7) goto L1f
            goto L2b
        L1f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L27:
            kotlin.ResultKt.a(r9)
            goto L5b
        L2b:
            kotlin.ResultKt.a(r9)
            goto L9f
        L30:
            kotlin.ResultKt.a(r9)
            java.lang.Object r9 = r8.n
            gl.e0 r9 = (gl.e0) r9
            gl.f0 r1 = gl.d0.f45603a
            if (r9 != r1) goto L44
            r8.f1172k = r5
            java.lang.Object r9 = r2.collect(r3, r8)
            if (r9 != r0) goto L9f
            goto L9e
        L44:
            gl.f0 r1 = gl.d0.f45604b
            r5 = 0
            if (r9 != r1) goto L64
            hl.C r9 = r3.g()
            gl.N r1 = new gl.N
            r1.<init>(r6, r5)
            r8.f1172k = r6
            java.lang.Object r9 = gl.a0.m(r9, r1, r8)
            if (r9 != r0) goto L5b
            goto L9e
        L5b:
            r8.f1172k = r4
            java.lang.Object r9 = r2.collect(r3, r8)
            if (r9 != r0) goto L9f
            goto L9e
        L64:
            hl.C r1 = r3.g()
            gl.i r9 = r9.a(r1)
            gl.i r9 = gl.a0.j(r9)
            B.f r1 = new B.f
            java.lang.Object r4 = r8.f1173l
            r6 = 23
            r1.<init>(r2, r3, r4, r5, r6)
            r8.f1172k = r7
            hl.k r9 = gl.AbstractC3418E.a(r9, r1)
            r1 = 0
            gl.i r9 = gl.a0.g(r9, r1)
            hl.v r1 = hl.v.f46479a
            java.lang.Object r9 = r9.collect(r1, r8)
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r9 != r1) goto L91
            goto L93
        L91:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L93:
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r9 != r1) goto L9a
            goto L9c
        L9a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L9c:
            if (r9 != r0) goto L9f
        L9e:
            return r0
        L9f:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0134f.e(java.lang.Object):java.lang.Object");
    }

    private final Object f(Object obj) {
        gl.l0 l0Var = (gl.l0) this.m;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1172k;
        if (i10 == 0) {
            ResultKt.a(obj);
            int ordinal = ((gl.c0) this.f1173l).ordinal();
            if (ordinal == 0) {
                InterfaceC3447i interfaceC3447i = (InterfaceC3447i) this.n;
                this.f1172k = 1;
                if (interfaceC3447i.collect(l0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                Od.w wVar = gl.a0.f45587a;
                Object obj2 = this.f1174o;
                if (obj2 == wVar) {
                    l0Var.getClass();
                    throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                }
                l0Var.i(obj2);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:62|63|(2:65|20)|43|44|45|(1:47)|49) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c7, code lost:
    
        if (r9.p(r8) != r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b7, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b8, code lost:
    
        r2 = r9;
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e9, code lost:
    
        r2.b(kotlin.jvm.internal.k.a("Exception thrown while writing to channel", r9));
        r0.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f8, code lost:
    
        r8.n = r4;
        r8.f1173l = null;
        r8.f1172k = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0105, code lost:
    
        if (r2.p(r8) != r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x011c, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011d, code lost:
    
        r8.n = r4;
        r8.f1173l = r9;
        r8.f1172k = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012a, code lost:
    
        if (r2.p(r8) != r1) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #2 {all -> 0x00b7, blocks: (B:45:0x0099, B:47:0x00a7), top: B:44:0x0099 }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v24, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object l(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0134f.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x005b, code lost:
    
        if (dl.J.i(r9, r8) == r1) goto L21;
     */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object m(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.m
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r8.f1172k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L2d
            if (r2 == r5) goto L25
            if (r2 != r4) goto L1d
            java.lang.Object r1 = r8.f1173l
            t0.u r1 = (t0.C4840u) r1
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Throwable -> L1b
            goto L70
        L1b:
            r9 = move-exception
            goto L80
        L1d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L25:
            java.lang.Object r2 = r8.f1173l
            t0.u r2 = (t0.C4840u) r2
            kotlin.ResultKt.a(r9)
            goto L5e
        L2d:
            kotlin.ResultKt.a(r9)
            java.lang.Object r9 = r8.f1173l
            dl.G r9 = (dl.G) r9
            t0.u r2 = new t0.u
            Aj.k r6 = r9.getCoroutineContext()
            dl.p0 r6 = dl.J.q(r6)
            java.lang.Object r7 = r8.n
            kotlin.jvm.internal.Lambda r7 = (kotlin.jvm.internal.Lambda) r7
            java.lang.Object r9 = r7.invoke(r9)
            r2.<init>(r6, r9)
            java.lang.Object r9 = r0.getAndSet(r2)
            t0.u r9 = (t0.C4840u) r9
            if (r9 == 0) goto L5e
            dl.p0 r9 = r9.f55010a
            r8.f1173l = r2
            r8.f1172k = r5
            java.lang.Object r9 = dl.J.i(r9, r8)
            if (r9 != r1) goto L5e
            goto L6e
        L5e:
            java.lang.Object r9 = r8.f1174o     // Catch: java.lang.Throwable -> L7e
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r5 = r2.f55011b     // Catch: java.lang.Throwable -> L7e
            r8.f1173l = r2     // Catch: java.lang.Throwable -> L7e
            r8.f1172k = r4     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r9 = r9.invoke(r5, r8)     // Catch: java.lang.Throwable -> L7e
            if (r9 != r1) goto L6f
        L6e:
            return r1
        L6f:
            r1 = r2
        L70:
            boolean r2 = r0.compareAndSet(r1, r3)
            if (r2 == 0) goto L77
            goto L7d
        L77:
            java.lang.Object r2 = r0.get()
            if (r2 == r1) goto L70
        L7d:
            return r9
        L7e:
            r9 = move-exception
            r1 = r2
        L80:
            boolean r2 = r0.compareAndSet(r1, r3)
            if (r2 != 0) goto L8d
            java.lang.Object r2 = r0.get()
            if (r2 != r1) goto L8d
            goto L80
        L8d:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0134f.m(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r0v14, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v4, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f1171j) {
            case 0:
                return new C0134f(this.f1173l, (C0128c) this.n, (InterfaceC3475b0) this.m, (InterfaceC3475b0) this.f1174o, continuation, 0);
            case 1:
                C0134f c0134f = new C0134f((InterfaceC3475b0) this.m, (K) this.f1174o, continuation, 1);
                c0134f.f1173l = obj;
                return c0134f;
            case 2:
                C0134f c0134f2 = new C0134f((C0335h) this.n, (F.V0) this.m, (InterfaceC0327d) this.f1174o, continuation, 2);
                c0134f2.f1173l = obj;
                return c0134f2;
            case 3:
                return new C0134f((W7.k) this.f1173l, (WalletComponent) this.n, (G8.o) this.m, (String) this.f1174o, continuation, 3);
            case 4:
                C0134f c0134f3 = new C0134f((Function1) this.n, (O0) this.m, (CheckoutErrorCode) this.f1174o, continuation);
                c0134f3.f1173l = obj;
                return c0134f3;
            case 5:
                C0134f c0134f4 = new C0134f((C0143j0) this.n, (C0983m) this.m, (I0) this.f1174o, continuation, 5);
                c0134f4.f1173l = obj;
                return c0134f4;
            case 6:
                return new C0134f((O4.x) this.f1173l, (W4.o) this.n, (X4.p) this.m, (Context) this.f1174o, continuation, 6);
            case 7:
                C0134f c0134f5 = new C0134f((Function1) this.n, (Y.b) this.m, (Y.j) this.f1174o, continuation, 7);
                c0134f5.f1173l = obj;
                return c0134f5;
            case 8:
                return new C0134f((Z0.d) this.f1173l, (ScrollCaptureSession) this.n, (Rect) this.m, (Consumer) this.f1174o, continuation, 8);
            case 9:
                C0134f c0134f6 = new C0134f((C1213b) this.n, (am.n) this.m, (am.t) this.f1174o, continuation, 9);
                c0134f6.f1173l = obj;
                return c0134f6;
            case 10:
                C0134f c0134f7 = new C0134f((am.y) this.n, (ArrayList) this.m, (am.t) this.f1174o, continuation, 10);
                c0134f7.f1173l = obj;
                return c0134f7;
            case 11:
                return new C0134f((C4452c) this.m, (C2565v3) this.f1174o, continuation, 11);
            case 12:
                C0134f c0134f8 = new C0134f((androidx.lifecycle.r) this.n, (EnumC1343q) this.m, (C2565v3) this.f1174o, continuation, 12);
                c0134f8.f1173l = obj;
                return c0134f8;
            case 13:
                C0134f c0134f9 = new C0134f((androidx.room.H) this.n, (C3056n) this.m, (C0229b) this.f1174o, continuation, 13);
                c0134f9.f1173l = obj;
                return c0134f9;
            case 14:
                return new C0134f((C2504o4) this.n, (B2) this.m, (C2554u1) this.f1174o, continuation, 14);
            case 15:
                C0134f c0134f10 = new C0134f((L6) this.n, (String) this.m, (C2501o1) this.f1174o, continuation, 15);
                c0134f10.f1173l = obj;
                return c0134f10;
            case 16:
                C0134f c0134f11 = new C0134f((O2) this.n, (String) this.m, (C2501o1) this.f1174o, continuation, 16);
                c0134f11.f1173l = obj;
                return c0134f11;
            case 17:
                return new C0134f((C2501o1) this.n, (C2584x4) this.m, (C2386b3) this.f1174o, continuation, 17);
            case 18:
                C0134f c0134f12 = new C0134f((C2449i3) this.f1174o, continuation, 18);
                c0134f12.f1173l = obj;
                return c0134f12;
            case 19:
                return new C0134f((C2504o4) this.n, (L6) this.m, (C2448i2) this.f1174o, continuation, 19);
            case 20:
                C0134f c0134f13 = new C0134f((R4) this.f1174o, continuation, 20);
                c0134f13.f1173l = obj;
                return c0134f13;
            case 21:
                return new C0134f((o9) this.f1173l, (String) this.n, (String) this.m, (String) this.f1174o, continuation, 21);
            case 22:
                return new C0134f((DbTicket) this.n, (o9) this.m, (String) this.f1174o, continuation, 22);
            case 23:
                C0134f c0134f14 = new C0134f((InterfaceC3447i) this.n, (gl.l0) this.m, this.f1174o, continuation, 23);
                c0134f14.f1173l = obj;
                return c0134f14;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new C0134f((gl.e0) this.n, (InterfaceC3447i) this.m, (gl.l0) this.f1174o, this.f1173l, continuation);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                C0134f c0134f15 = new C0134f((Function2) this.m, (C3790m) this.f1174o, continuation);
                c0134f15.n = obj;
                return c0134f15;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                C0134f c0134f16 = new C0134f((Function1) this.n, (AtomicReference) this.m, (Function2) this.f1174o, continuation);
                c0134f16.f1173l = obj;
                return c0134f16;
            default:
                return new C0134f((F9.g) this.f1173l, (String) this.n, (String) this.m, (String) this.f1174o, continuation, 27);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1171j) {
        }
        return ((C0134f) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:315:0x066c, code lost:
    
        if (r6 == r2) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0a33, code lost:
    
        if (h0.C3474b.m(getContext()).k(r10, r27) == r0) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x0a55, code lost:
    
        if (gl.a0.m(r1, r2, r27) == r0) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x0a57, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0130, code lost:
    
        if (r2 != r0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x011b, code lost:
    
        if (r2.a(r27) != r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0227, code lost:
    
        if (r1 != r0) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [Cj.i, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v158, types: [int] */
    /* JADX WARN: Type inference failed for: r1v159, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r1v165, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r1v174 */
    /* JADX WARN: Type inference failed for: r1v175 */
    /* JADX WARN: Type inference failed for: r1v91, types: [Aj.g] */
    /* JADX WARN: Type inference failed for: r2v75, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v83, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v86, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v92, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v42, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v48, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r3v54, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:419:0x0a3b -> B:414:0x0a07). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:421:0x0a55 -> B:414:0x0a07). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 2798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0134f.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0134f(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1171j = i10;
        this.f1173l = obj;
        this.n = obj2;
        this.m = obj3;
        this.f1174o = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0134f(Object obj, Object obj2, Object obj3, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1171j = i10;
        this.n = obj;
        this.m = obj2;
        this.f1174o = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0134f(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1171j = i10;
        this.m = obj;
        this.f1174o = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0134f(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1171j = i10;
        this.f1174o = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0134f(Function1 function1, AtomicReference atomicReference, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f1171j = 26;
        this.n = (Lambda) function1;
        this.m = atomicReference;
        this.f1174o = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0134f(Function2 function2, C3790m c3790m, Continuation continuation) {
        super(2, continuation);
        this.f1171j = 25;
        this.m = (Cj.i) function2;
        this.f1174o = c3790m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0134f(Function1 function1, O0 o02, CheckoutErrorCode checkoutErrorCode, Continuation continuation) {
        super(2, continuation);
        this.f1171j = 4;
        this.n = (Cj.i) function1;
        this.m = o02;
        this.f1174o = checkoutErrorCode;
    }
}
