package F;

import A0.C0065i;
import A0.C0070n;
import A0.InterfaceC0074s;
import B.C0124a;
import S0.AbstractC0882q;
import T0.AbstractC0931u0;
import T0.c1;
import android.graphics.Paint;
import androidx.lifecycle.InterfaceC1349x;
import com.deliveryhero.adtechsdk.presentation.DisplayAdViewKt;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import z0.C5365c;

/* renamed from: F.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0326c0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4637b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4638c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4641f;

    public /* synthetic */ C0326c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10) {
        this.f4636a = i10;
        this.f4637b = obj;
        this.f4638c = obj2;
        this.f4639d = obj3;
        this.f4640e = obj4;
        this.f4641f = obj5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        h0.H ComposeLifecycle$lambda$16$lambda$15;
        int i10 = this.f4636a;
        Object obj2 = this.f4641f;
        Object obj3 = this.f4640e;
        Object obj4 = this.f4639d;
        Object obj5 = this.f4638c;
        Object obj6 = this.f4637b;
        switch (i10) {
            case 0:
                C0336h0 c0336h0 = (C0336h0) obj6;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) obj5;
                kotlin.jvm.internal.t tVar = (kotlin.jvm.internal.t) obj4;
                F0 f02 = (F0) obj3;
                kotlin.jvm.internal.s sVar = (kotlin.jvm.internal.s) obj2;
                float floatValue = ((Float) obj).floatValue();
                Y d7 = C0336h0.d(c0336h0.f4678e);
                if (d7 != null) {
                    c0336h0.e(d7);
                    Y a2 = ((Y) objectRef.f50892a).a(d7);
                    objectRef.f50892a = a2;
                    tVar.f50899a = f02.g(f02.e(a2.f4621a));
                    sVar.f50898a = !X.a(r6 - floatValue);
                }
                return Boolean.valueOf(d7 != null);
            case 1:
                i1.q qVar = (i1.q) obj5;
                i1.w wVar = (i1.w) obj4;
                P.Z z5 = (P.Z) obj3;
                A0.T t9 = (A0.T) obj2;
                S0.M m = (S0.M) obj;
                m.a();
                C0.b bVar = m.f14674a;
                float e10 = ((Y.f) obj6).f18530c.e();
                if (e10 != BitmapDescriptorFactory.HUE_RED) {
                    long j10 = wVar.f46638b;
                    int i11 = d1.L.f41646c;
                    int r5 = qVar.r((int) (j10 >> 32));
                    P.y0 d8 = z5.d();
                    C5365c c2 = d8 != null ? d8.f11994a.c(r5) : new C5365c(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                    float floor = (float) Math.floor(m.i0(P.k0.f11861a));
                    if (floor < 1.0f) {
                        floor = 1.0f;
                    }
                    float f6 = floor / 2;
                    float f10 = c2.f58660a + f6;
                    float intBitsToFloat = Float.intBitsToFloat((int) (bVar.d() >> 32)) - f6;
                    if (f10 > intBitsToFloat) {
                        f10 = intBitsToFloat;
                    }
                    if (f10 >= f6) {
                        f6 = f10;
                    }
                    float floor2 = ((int) floor) % 2 == 1 ? ((float) Math.floor(f6)) + 0.5f : (float) Math.rint(f6);
                    long floatToRawIntBits = (Float.floatToRawIntBits(floor2) << 32) | (Float.floatToRawIntBits(c2.f58661b) & 4294967295L);
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(floor2) << 32) | (Float.floatToRawIntBits(c2.f58663d) & 4294967295L);
                    InterfaceC0074s interfaceC0074s = bVar.f2200a.f2198c;
                    C0065i c0065i = bVar.f2203d;
                    if (c0065i == null) {
                        c0065i = A0.M.g();
                        c0065i.p(1);
                        bVar.f2203d = c0065i;
                    }
                    Paint paint = (Paint) c0065i.f304b;
                    t9.a(e10, bVar.d(), c0065i);
                    if (!Intrinsics.areEqual((C0070n) c0065i.f306d, null)) {
                        c0065i.j(null);
                    }
                    if (c0065i.f303a != 3) {
                        c0065i.h(3);
                    }
                    if (paint.getStrokeWidth() != floor) {
                        c0065i.o(floor);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        paint.setStrokeMiter(4.0f);
                    }
                    if (c0065i.e() != 0) {
                        c0065i.m(0);
                    }
                    if (c0065i.f() != 0) {
                        c0065i.n(0);
                    }
                    if (!Intrinsics.areEqual(null, null)) {
                        paint.setPathEffect(null);
                    }
                    if (!paint.isFilterBitmap()) {
                        c0065i.k(1);
                    }
                    interfaceC0074s.q(floatToRawIntBits, floatToRawIntBits2, c0065i);
                }
                return Unit.INSTANCE;
            case 2:
                Y.n nVar = (Y.n) obj;
                Y.j jVar = ((Y.b) obj5).f18513a;
                nVar.f18564h = (i1.w) obj6;
                nVar.f18565i = (i1.k) obj4;
                nVar.f18559c = (C0124a) obj3;
                nVar.f18560d = (Function1) obj2;
                nVar.f18561e = jVar != null ? jVar.f18537p : null;
                nVar.f18562f = jVar != null ? jVar.f18538q : null;
                nVar.f18563g = jVar != null ? (c1) AbstractC0882q.e(jVar, AbstractC0931u0.f15478s) : null;
                return Unit.INSTANCE;
            default:
                ComposeLifecycle$lambda$16$lambda$15 = DisplayAdViewKt.ComposeLifecycle$lambda$16$lambda$15((InterfaceC1349x) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (Function0) obj2, (h0.I) obj);
                return ComposeLifecycle$lambda$16$lambda$15;
        }
    }
}
