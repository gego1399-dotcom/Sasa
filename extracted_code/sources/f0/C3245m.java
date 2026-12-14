package f0;

import B.InterfaceC0148m;
import Uj.o0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e0.u1;
import h0.C0;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.W;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f0.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3245m {

    /* renamed from: a, reason: collision with root package name */
    public final com.shakebugs.shake.internal.D f44358a;

    /* renamed from: b, reason: collision with root package name */
    public final o0 f44359b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0148m f44360c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f44361d;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC3475b0 f44364g;

    /* renamed from: k, reason: collision with root package name */
    public final C0 f44368k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC3475b0 f44369l;
    public final InterfaceC3475b0 m;
    public final C3242j n;

    /* renamed from: e, reason: collision with root package name */
    public final u f44362e = new u();

    /* renamed from: f, reason: collision with root package name */
    public final C3244l f44363f = new C3244l(this);

    /* renamed from: h, reason: collision with root package name */
    public final h0.F f44365h = androidx.compose.runtime.d.e(new C3240h(this, 4));

    /* renamed from: i, reason: collision with root package name */
    public final h0.F f44366i = androidx.compose.runtime.d.e(new C3240h(this, 2));

    /* renamed from: j, reason: collision with root package name */
    public final C0 f44367j = androidx.compose.runtime.d.f(Float.NaN);

    public C3245m(u1 u1Var, com.shakebugs.shake.internal.D d7, o0 o0Var, InterfaceC0148m interfaceC0148m, Function1 function1) {
        this.f44358a = d7;
        this.f44359b = o0Var;
        this.f44360c = interfaceC0148m;
        this.f44361d = function1;
        this.f44364g = androidx.compose.runtime.d.j(u1Var);
        androidx.compose.runtime.d.d(W.f45776f, new C3240h(this, 3));
        this.f44368k = androidx.compose.runtime.d.f(BitmapDescriptorFactory.HUE_RED);
        this.f44369l = androidx.compose.runtime.d.j(null);
        this.m = androidx.compose.runtime.d.j(new v(kotlin.collections.t.f50853a));
        this.n = new C3242j(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(D.f0 r8, f0.C3243k r9, Cj.c r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof f0.C3239g
            if (r0 == 0) goto L13
            r0 = r10
            f0.g r0 = (f0.C3239g) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            f0.g r0 = new f0.g
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f44345k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            f0.m r8 = r0.f44344j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L2d
            goto L57
        L2d:
            r9 = move-exception
            goto L96
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.a(r10)
            f0.u r10 = r7.f44362e     // Catch: java.lang.Throwable -> L94
            U.f r2 = new U.f     // Catch: java.lang.Throwable -> L94
            r5 = 7
            r6 = 0
            r2.<init>(r7, r9, r6, r5)     // Catch: java.lang.Throwable -> L94
            r0.f44344j = r7     // Catch: java.lang.Throwable -> L94
            r0.m = r4     // Catch: java.lang.Throwable -> L94
            r10.getClass()     // Catch: java.lang.Throwable -> L90
            T0.m1 r9 = new T0.m1     // Catch: java.lang.Throwable -> L90
            r9.<init>(r8, r10, r2, r6)     // Catch: java.lang.Throwable -> L90
            java.lang.Object r8 = dl.J.k(r9, r0)     // Catch: java.lang.Throwable -> L90
            if (r8 != r1) goto L56
            return r1
        L56:
            r8 = r7
        L57:
            f0.v r9 = r8.d()
            float r10 = r8.e()
            java.lang.Object r9 = r9.a(r10)
            if (r9 == 0) goto L8b
            float r10 = r8.e()
            f0.v r0 = r8.d()
            float r0 = r0.c(r9)
            float r10 = r10 - r0
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r10 > 0) goto L8b
            kotlin.jvm.functions.Function1 r10 = r8.f44361d
            java.lang.Object r10 = r10.invoke(r9)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L8b
            r8.h(r9)
        L8b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8e:
            r9 = r8
            goto L92
        L90:
            r8 = move-exception
            goto L8e
        L92:
            r8 = r7
            goto L96
        L94:
            r9 = move-exception
            goto L92
        L96:
            f0.v r10 = r8.d()
            float r0 = r8.e()
            java.lang.Object r10 = r10.a(r0)
            if (r10 == 0) goto Lca
            float r0 = r8.e()
            f0.v r1 = r8.d()
            float r1 = r1.c(r10)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto Lca
            kotlin.jvm.functions.Function1 r0 = r8.f44361d
            java.lang.Object r0 = r0.invoke(r10)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lca
            r8.h(r10)
        Lca:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C3245m.a(D.f0, f0.k, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r12, D.f0 r13, f0.C3235c r14, Cj.c r15) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C3245m.b(java.lang.Object, D.f0, f0.c, Cj.c):java.lang.Object");
    }

    public final Object c(float f6, float f10, Object obj) {
        v d7 = d();
        float c2 = d7.c(obj);
        float floatValue = ((Number) this.f44359b.invoke()).floatValue();
        if (c2 != f6 && !Float.isNaN(c2)) {
            com.shakebugs.shake.internal.D d8 = this.f44358a;
            if (c2 < f6) {
                if (f10 >= floatValue) {
                    Object b7 = d7.b(f6, true);
                    Intrinsics.checkNotNull(b7);
                    return b7;
                }
                Object b8 = d7.b(f6, true);
                Intrinsics.checkNotNull(b8);
                if (f6 >= Math.abs(Math.abs(((Number) d8.invoke(Float.valueOf(Math.abs(d7.c(b8) - c2)))).floatValue()) + c2)) {
                    return b8;
                }
            } else {
                if (f10 <= (-floatValue)) {
                    Object b10 = d7.b(f6, false);
                    Intrinsics.checkNotNull(b10);
                    return b10;
                }
                Object b11 = d7.b(f6, false);
                Intrinsics.checkNotNull(b11);
                float abs = Math.abs(c2 - Math.abs(((Number) d8.invoke(Float.valueOf(Math.abs(c2 - d7.c(b11))))).floatValue()));
                if (f6 >= BitmapDescriptorFactory.HUE_RED ? f6 <= abs : Math.abs(f6) >= abs) {
                    return b11;
                }
            }
        }
        return obj;
    }

    public final v d() {
        return (v) ((H0) this.m).getValue();
    }

    public final float e() {
        return this.f44367j.e();
    }

    public final float f(float f6) {
        Float valueOf;
        float e10 = (Float.isNaN(e()) ? BitmapDescriptorFactory.HUE_RED : e()) + f6;
        Float d02 = CollectionsKt.d0(d().f44399a.values());
        float floatValue = d02 != null ? d02.floatValue() : Float.NaN;
        Collection values = d().f44399a.values();
        Intrinsics.d(values, "<this>");
        Iterator it = values.iterator();
        if (it.hasNext()) {
            float floatValue2 = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                floatValue2 = Math.max(floatValue2, ((Number) it.next()).floatValue());
            }
            valueOf = Float.valueOf(floatValue2);
        } else {
            valueOf = null;
        }
        return androidx.room.I.T(e10, floatValue, valueOf != null ? valueOf.floatValue() : Float.NaN);
    }

    public final float g() {
        if (Float.isNaN(e())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return e();
    }

    public final void h(Object obj) {
        ((H0) this.f44364g).setValue(obj);
    }

    public final void i(Object obj) {
        ((H0) this.f44369l).setValue(obj);
    }
}
