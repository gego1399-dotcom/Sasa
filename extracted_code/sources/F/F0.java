package F;

import D.C0240m;
import S0.AbstractC0880o;
import S0.AbstractC0882q;
import android.view.ViewTreeObserver;
import androidx.compose.ui.platform.AndroidComposeView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class F0 {

    /* renamed from: a, reason: collision with root package name */
    public z0 f4515a;

    /* renamed from: b, reason: collision with root package name */
    public C0240m f4516b;

    /* renamed from: c, reason: collision with root package name */
    public C0343l f4517c;

    /* renamed from: d, reason: collision with root package name */
    public EnumC0338i0 f4518d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4519e;

    /* renamed from: f, reason: collision with root package name */
    public L0.d f4520f;

    /* renamed from: g, reason: collision with root package name */
    public final y0 f4521g;

    /* renamed from: h, reason: collision with root package name */
    public final B.I f4522h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4523i;

    /* renamed from: j, reason: collision with root package name */
    public int f4524j = 1;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0346m0 f4525k = androidx.compose.foundation.gestures.a.f20713b;

    /* renamed from: l, reason: collision with root package name */
    public final D0 f4526l = new D0(this);
    public final B9.e m = new B9.e(9, this);

    public F0(z0 z0Var, C0240m c0240m, C0343l c0343l, EnumC0338i0 enumC0338i0, boolean z5, L0.d dVar, y0 y0Var, B.I i10) {
        this.f4515a = z0Var;
        this.f4516b = c0240m;
        this.f4517c = c0343l;
        this.f4518d = enumC0338i0;
        this.f4519e = z5;
        this.f4520f = dVar;
        this.f4521g = y0Var;
        this.f4522h = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r12, Cj.c r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof F.A0
            if (r0 == 0) goto L13
            r0 = r14
            F.A0 r0 = (F.A0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            F.A0 r0 = new F.A0
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f4481k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            kotlin.jvm.internal.v r12 = r0.f4480j
            kotlin.ResultKt.a(r14)     // Catch: java.lang.Throwable -> L2d
            r6 = r11
            goto L5b
        L2d:
            r0 = move-exception
            r12 = r0
            r6 = r11
            goto L6b
        L31:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L39:
            kotlin.ResultKt.a(r14)
            kotlin.jvm.internal.v r7 = new kotlin.jvm.internal.v
            r7.<init>()
            r7.f50901a = r12
            r11.f4523i = r4
            D.f0 r14 = D.f0.f2907a     // Catch: java.lang.Throwable -> L68
            F.C0 r5 = new F.C0     // Catch: java.lang.Throwable -> L68
            r10 = 0
            r6 = r11
            r8 = r12
            r5.<init>(r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L65
            r0.f4480j = r7     // Catch: java.lang.Throwable -> L65
            r0.m = r4     // Catch: java.lang.Throwable -> L65
            java.lang.Object r12 = r11.f(r14, r5, r0)     // Catch: java.lang.Throwable -> L65
            if (r12 != r1) goto L5a
            return r1
        L5a:
            r12 = r7
        L5b:
            r6.f4523i = r3
            long r12 = r12.f50901a
            q1.y r14 = new q1.y
            r14.<init>(r12)
            return r14
        L65:
            r0 = move-exception
        L66:
            r12 = r0
            goto L6b
        L68:
            r0 = move-exception
            r6 = r11
            goto L66
        L6b:
            r6.f4523i = r3
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: F.F0.a(long, Cj.c):java.lang.Object");
    }

    public final Object b(long j10, boolean z5, Cj.i iVar) {
        if (z5) {
            C0343l c0343l = this.f4517c;
            Z z6 = androidx.compose.foundation.gestures.a.f20712a;
            if (c0343l != null) {
                return Unit.INSTANCE;
            }
        }
        long a2 = q1.y.a(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, this.f4518d == EnumC0338i0.f4685b ? 1 : 2, j10);
        E0 e02 = new E0(this, null);
        C0240m c0240m = this.f4516b;
        if (c0240m != null && (this.f4515a.d() || this.f4515a.c())) {
            Object b7 = c0240m.b(a2, e02, iVar);
            return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
        }
        E0 e03 = new E0(e02.m, iVar);
        e03.f4511l = a2;
        Object invokeSuspend = e03.invokeSuspend(Unit.INSTANCE);
        return invokeSuspend == Bj.h.getCOROUTINE_SUSPENDED() ? invokeSuspend : Unit.INSTANCE;
    }

    public final long c(InterfaceC0346m0 interfaceC0346m0, long j10, int i10) {
        L0.g gVar = this.f4520f.f9520a;
        L0.g gVar2 = null;
        L0.g gVar3 = (gVar == null || !gVar.n) ? null : (L0.g) AbstractC0882q.f(gVar);
        long t9 = gVar3 != null ? gVar3.t(i10, j10) : 0L;
        long e10 = C5364b.e(j10, t9);
        long e11 = e(h(interfaceC0346m0.a(g(e(this.f4518d == EnumC0338i0.f4685b ? C5364b.a(e10, BitmapDescriptorFactory.HUE_RED, 1) : C5364b.a(e10, BitmapDescriptorFactory.HUE_RED, 2))))));
        y0 y0Var = this.f4521g;
        if (y0Var.n) {
            ViewTreeObserver viewTreeObserver = ((AndroidComposeView) AbstractC0880o.h(y0Var)).getViewTreeObserver();
            try {
                if (AndroidComposeView.f21015B1 == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    AndroidComposeView.f21015B1 = declaredMethod;
                }
                Method method = AndroidComposeView.f21015B1;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
        long e12 = C5364b.e(e10, e11);
        L0.g gVar4 = this.f4520f.f9520a;
        if (gVar4 != null && gVar4.n) {
            gVar2 = (L0.g) AbstractC0882q.f(gVar4);
        }
        L0.g gVar5 = gVar2;
        return C5364b.f(C5364b.f(t9, e11), gVar5 != null ? gVar5.E(i10, e11, e12) : 0L);
    }

    public final float d(float f6) {
        return this.f4519e ? f6 * (-1) : f6;
    }

    public final long e(long j10) {
        return this.f4519e ? C5364b.g(-1.0f, j10) : j10;
    }

    public final Object f(D.f0 f0Var, Function2 function2, Cj.c cVar) {
        Object a2 = this.f4515a.a(f0Var, new A.F(this, function2, (Continuation) null, 8), cVar);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }

    public final float g(long j10) {
        return Float.intBitsToFloat((int) (this.f4518d == EnumC0338i0.f4685b ? j10 >> 32 : j10 & 4294967295L));
    }

    public final long h(float f6) {
        long floatToRawIntBits;
        long j10;
        if (f6 == BitmapDescriptorFactory.HUE_RED) {
            return 0L;
        }
        if (this.f4518d == EnumC0338i0.f4685b) {
            long floatToRawIntBits2 = Float.floatToRawIntBits(f6);
            floatToRawIntBits = Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED);
            j10 = floatToRawIntBits2 << 32;
        } else {
            long floatToRawIntBits3 = Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED);
            floatToRawIntBits = Float.floatToRawIntBits(f6);
            j10 = floatToRawIntBits3 << 32;
        }
        return j10 | (floatToRawIntBits & 4294967295L);
    }
}
