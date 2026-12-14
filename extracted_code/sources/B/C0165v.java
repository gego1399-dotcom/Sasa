package B;

import A.AbstractC0034c;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0165v implements InterfaceC0140i {

    /* renamed from: a, reason: collision with root package name */
    public final V0 f1295a;

    /* renamed from: b, reason: collision with root package name */
    public final Q0 f1296b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1297c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0159s f1298d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0159s f1299e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0159s f1300f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f1301g;

    /* renamed from: h, reason: collision with root package name */
    public final long f1302h;

    public C0165v(C0167w c0167w, Q0 q02, Object obj, AbstractC0159s abstractC0159s) {
        V0 v02 = new V0(c0167w.f1307a, 1);
        this.f1295a = v02;
        this.f1296b = q02;
        this.f1297c = obj;
        AbstractC0159s abstractC0159s2 = (AbstractC0159s) q02.f1066a.invoke(obj);
        this.f1298d = abstractC0159s2;
        this.f1299e = AbstractC0130d.e(abstractC0159s);
        Function1 function1 = q02.f1067b;
        if (((AbstractC0159s) v02.f1079d) == null) {
            v02.f1079d = abstractC0159s2.c();
        }
        AbstractC0159s abstractC0159s3 = (AbstractC0159s) v02.f1079d;
        if (abstractC0159s3 == null) {
            Intrinsics.k("targetVector");
            throw null;
        }
        int b7 = abstractC0159s3.b();
        int i10 = 0;
        while (i10 < b7) {
            AbstractC0159s abstractC0159s4 = (AbstractC0159s) v02.f1079d;
            if (abstractC0159s4 == null) {
                Intrinsics.k("targetVector");
                throw null;
            }
            A.s0 s0Var = (A.s0) v02.f1080e;
            float a2 = abstractC0159s2.a(i10);
            float a10 = abstractC0159s.a(i10);
            double b8 = ((A.i0) s0Var.f200b).b(a10);
            double d7 = A.j0.f145a;
            int i11 = i10;
            abstractC0159s4.e((Math.signum(a10) * ((float) (Math.exp((d7 / (d7 - 1.0d)) * b8) * r13.f141a * r13.f142b))) + a2, i11);
            i10 = i11 + 1;
        }
        AbstractC0159s abstractC0159s5 = (AbstractC0159s) v02.f1079d;
        if (abstractC0159s5 == null) {
            Intrinsics.k("targetVector");
            throw null;
        }
        this.f1301g = function1.invoke(abstractC0159s5);
        V0 v03 = this.f1295a;
        AbstractC0159s abstractC0159s6 = this.f1298d;
        if (((AbstractC0159s) v03.f1078c) == null) {
            v03.f1078c = abstractC0159s6.c();
        }
        AbstractC0159s abstractC0159s7 = (AbstractC0159s) v03.f1078c;
        if (abstractC0159s7 == null) {
            Intrinsics.k("velocityVector");
            throw null;
        }
        int b10 = abstractC0159s7.b();
        long j10 = 0;
        for (int i12 = 0; i12 < b10; i12++) {
            A.s0 s0Var2 = (A.s0) v03.f1080e;
            abstractC0159s6.getClass();
            j10 = Math.max(j10, ((long) (Math.exp(((A.i0) s0Var2.f200b).b(abstractC0159s.a(i12)) / (A.j0.f145a - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f1302h = j10;
        AbstractC0159s e10 = AbstractC0130d.e(this.f1295a.E(j10, this.f1298d, abstractC0159s));
        this.f1300f = e10;
        int b11 = e10.b();
        for (int i13 = 0; i13 < b11; i13++) {
            AbstractC0159s abstractC0159s8 = this.f1300f;
            float a11 = abstractC0159s8.a(i13);
            this.f1295a.getClass();
            this.f1295a.getClass();
            abstractC0159s8.e(androidx.room.I.T(a11, -0.0f, BitmapDescriptorFactory.HUE_RED), i13);
        }
    }

    @Override // B.InterfaceC0140i
    public final boolean a() {
        return false;
    }

    @Override // B.InterfaceC0140i
    public final AbstractC0159s b(long j10) {
        if (c(j10)) {
            return this.f1300f;
        }
        return this.f1295a.E(j10, this.f1298d, this.f1299e);
    }

    @Override // B.InterfaceC0140i
    public final long d() {
        return this.f1302h;
    }

    @Override // B.InterfaceC0140i
    public final Q0 e() {
        return this.f1296b;
    }

    @Override // B.InterfaceC0140i
    public final Object f(long j10) {
        if (c(j10)) {
            return this.f1301g;
        }
        Function1 function1 = this.f1296b.f1067b;
        V0 v02 = this.f1295a;
        AbstractC0159s abstractC0159s = (AbstractC0159s) v02.f1077b;
        AbstractC0159s abstractC0159s2 = this.f1298d;
        if (abstractC0159s == null) {
            v02.f1077b = abstractC0159s2.c();
        }
        AbstractC0159s abstractC0159s3 = (AbstractC0159s) v02.f1077b;
        if (abstractC0159s3 == null) {
            Intrinsics.k("valueVector");
            throw null;
        }
        int b7 = abstractC0159s3.b();
        for (int i10 = 0; i10 < b7; i10++) {
            AbstractC0159s abstractC0159s4 = (AbstractC0159s) v02.f1077b;
            if (abstractC0159s4 == null) {
                Intrinsics.k("valueVector");
                throw null;
            }
            A.s0 s0Var = (A.s0) v02.f1080e;
            float a2 = abstractC0159s2.a(i10);
            long j11 = j10 / 1000000;
            A.h0 a10 = ((A.i0) s0Var.f200b).a(this.f1299e.a(i10));
            long j12 = a10.f138c;
            abstractC0159s4.e((Math.signum(a10.f136a) * a10.f137b * AbstractC0034c.a(j12 > 0 ? j11 / j12 : 1.0f).f97a) + a2, i10);
        }
        AbstractC0159s abstractC0159s5 = (AbstractC0159s) v02.f1077b;
        if (abstractC0159s5 != null) {
            return function1.invoke(abstractC0159s5);
        }
        Intrinsics.k("valueVector");
        throw null;
    }

    @Override // B.InterfaceC0140i
    public final Object g() {
        return this.f1301g;
    }
}
