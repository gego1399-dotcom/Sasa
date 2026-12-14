package B;

import D.AbstractC0242o;
import D.C0241n;
import F.AbstractC0331f;
import F.C0325c;
import F.InterfaceC0327d;
import T0.AbstractC0931u0;
import a1.C1107g;
import a1.InterfaceC1098A;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import h0.C3474b;
import h0.InterfaceC3489i0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import z0.C5364b;
import z0.C5365c;
import z0.C5367e;

/* renamed from: B.q0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0157q0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1252a;

    public /* synthetic */ C0157q0(int i10) {
        this.f1252a = i10;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f1252a) {
            case 0:
                return Unit.INSTANCE;
            case 1:
                C0143j0 c0143j0 = (C0143j0) obj;
                long j10 = c0143j0.f1206f;
                ((r0.t) N0.f1056b.getValue()).d(c0143j0, N0.f1055a, c0143j0.f1207g);
                long j11 = c0143j0.f1206f;
                if (j10 != j11) {
                    C0125a0 c0125a0 = c0143j0.n;
                    if (c0125a0 != null) {
                        if (c0125a0.f1109a > j11) {
                            c0143j0.g3();
                        } else {
                            c0125a0.f1115g = j11;
                            if (c0125a0.f1110b == null) {
                                c0125a0.f1116h = Mj.a.S((1.0d - c0125a0.f1113e.a(0)) * c0143j0.f1206f);
                            }
                        }
                    } else if (j11 != 0) {
                        c0143j0.k3();
                    }
                }
                return Unit.INSTANCE;
            case 2:
                ((Function0) obj).invoke();
                return Unit.INSTANCE;
            case 3:
                return new C0152o(((Float) obj).floatValue());
            case 4:
                return new C0152o(((Integer) obj).intValue());
            case 5:
                return Integer.valueOf((int) ((C0152o) obj).f1242a);
            case 6:
                return new C0152o(((q1.i) obj).f54249a);
            case 7:
                return new q1.i(((C0152o) obj).f1242a);
            case 8:
                q1.k kVar = (q1.k) obj;
                return new C0154p(Float.intBitsToFloat((int) (kVar.f54250a >> 32)), Float.intBitsToFloat((int) (kVar.f54250a & 4294967295L)));
            case 9:
                C0154p c0154p = (C0154p) obj;
                return new q1.k((Float.floatToRawIntBits(c0154p.f1245a) << 32) | (Float.floatToRawIntBits(c0154p.f1246b) & 4294967295L));
            case 10:
                C5367e c5367e = (C5367e) obj;
                return new C0154p(Float.intBitsToFloat((int) (c5367e.f58672a >> 32)), Float.intBitsToFloat((int) (c5367e.f58672a & 4294967295L)));
            case 11:
                C0154p c0154p2 = (C0154p) obj;
                return new C5367e((Float.floatToRawIntBits(c0154p2.f1245a) << 32) | (Float.floatToRawIntBits(c0154p2.f1246b) & 4294967295L));
            case 12:
                C5364b c5364b = (C5364b) obj;
                return new C0154p(Float.intBitsToFloat((int) (c5364b.f58658a >> 32)), Float.intBitsToFloat((int) (c5364b.f58658a & 4294967295L)));
            case 13:
                C0154p c0154p3 = (C0154p) obj;
                return new C5364b((Float.floatToRawIntBits(c0154p3.f1245a) << 32) | (Float.floatToRawIntBits(c0154p3.f1246b) & 4294967295L));
            case 14:
                long j12 = ((q1.n) obj).f54252a;
                return new C0154p((int) (j12 >> 32), (int) (j12 & 4294967295L));
            case 15:
                C0154p c0154p4 = (C0154p) obj;
                return new q1.n((Math.round(c0154p4.f1245a) << 32) | (Math.round(c0154p4.f1246b) & 4294967295L));
            case 16:
                long j13 = ((q1.r) obj).f54258a;
                return new C0154p((int) (j13 >> 32), (int) (j13 & 4294967295L));
            case 17:
                C0154p c0154p5 = (C0154p) obj;
                int round = Math.round(c0154p5.f1245a);
                if (round < 0) {
                    round = 0;
                }
                return new q1.r(((Math.round(c0154p5.f1246b) >= 0 ? r10 : 0) & 4294967295L) | (round << 32));
            case 18:
                C5365c c5365c = (C5365c) obj;
                return new r(c5365c.f58660a, c5365c.f58661b, c5365c.f58662c, c5365c.f58663d);
            case 19:
                r rVar = (r) obj;
                return new C5365c(rVar.f1253a, rVar.f1254b, rVar.f1255c, rVar.f1256d);
            case 20:
                return Float.valueOf(((C0152o) obj).f1242a);
            case 21:
                b9.z target = (b9.z) obj;
                Intrinsics.d(target, "target");
                P9.j jVar = P9.j.f12411d;
                if (jVar != null) {
                    PrimitiveStateFlowRepository primitiveStateFlowRepository = jVar.f12412a;
                    int i10 = P9.i.f12410a[target.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        jVar.f12413b.tryEmit(com.checkout.components.rememberme.model.a.INSTANCE);
                        F9.c cVar = (F9.c) primitiveStateFlowRepository.getFlow().getValue();
                        primitiveStateFlowRepository.update((PrimitiveStateFlowRepository) (cVar != null ? F9.c.a(cVar) : null));
                        Unit unit = Unit.INSTANCE;
                    } else {
                        if (i10 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Function0 function0 = jVar.f12414c;
                        if (function0 != null) {
                            function0.invoke();
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 22:
                ((S0.M) obj).a();
                return Unit.INSTANCE;
            case 23:
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                ((Long) obj).longValue();
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                InterfaceC3489i0 interfaceC3489i0 = (InterfaceC3489i0) obj;
                int i11 = AbstractC0242o.f2972a;
                h0.P0 p02 = AndroidCompositionLocals_androidKt.f21099b;
                interfaceC3489i0.getClass();
                Context context = (Context) C3474b.o(interfaceC3489i0, p02);
                InterfaceC4633e interfaceC4633e = (InterfaceC4633e) C3474b.o(interfaceC3489i0, AbstractC0931u0.f15469h);
                D.l0 l0Var = (D.l0) C3474b.o(interfaceC3489i0, D.m0.f2966a);
                if (l0Var == null) {
                    return null;
                }
                return new C0241n(context, interfaceC4633e, l0Var.f2955a, l0Var.f2956b);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                C1107g c1107g = C1107g.f19625b;
                Rj.x[] xVarArr = a1.x.f19737a;
                a1.z zVar = a1.v.f19714c;
                Rj.x xVar = a1.x.f19737a[1];
                zVar.a((InterfaceC1098A) obj, c1107g);
                return Unit.INSTANCE;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new D.x0(((Integer) obj).intValue());
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                InterfaceC3489i0 interfaceC3489i02 = (InterfaceC3489i0) obj;
                h0.P0 p03 = AndroidCompositionLocals_androidKt.f21099b;
                interfaceC3489i02.getClass();
                if (((Context) C3474b.o(interfaceC3489i02, p03)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC0331f.f4658b;
                }
                InterfaceC0327d.f4642a.getClass();
                return C0325c.f4635c;
            default:
                return Boolean.TRUE;
        }
    }
}
