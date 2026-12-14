package B;

import a0.C1067V;
import a7.C1132a;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.checkout.address.AddressComponent;
import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.wallet.WalletComponent;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dl.C3056n;
import dl.InterfaceC3054m;
import h0.C3474b;
import h0.C3497m0;
import h0.C3505q0;
import h0.C3507s;
import h0.EnumC3499n0;
import h0.InterfaceC3490j;
import h0.InterfaceC3500o;
import i9.C3710e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4824e;
import y.C5253K;
import z0.C5364b;
import z0.C5365c;

/* loaded from: classes3.dex */
public final /* synthetic */ class F implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f991a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f992b;

    public /* synthetic */ F(int i10, int i11, Object obj) {
        this.f991a = i11;
        this.f992b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z5;
        int parseInt;
        Object value;
        G9.g gVar;
        ArrayList I02;
        boolean z6;
        Unit a2;
        boolean f6;
        char c2;
        char c4;
        int parseInt2;
        Object value2;
        Z8.d dVar;
        ArrayList I03;
        Unit a10;
        char c10 = 7;
        InterfaceC3054m interfaceC3054m = null;
        boolean z10 = false;
        switch (this.f991a) {
            case 0:
                ((Integer) obj2).getClass();
                ((K) this.f992b).a((InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 1:
                F.y0 y0Var = (F.y0) this.f992b;
                dl.J.x(y0Var.y0(), null, null, new F.x0(y0Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 2:
                Fi.D d7 = (Fi.D) this.f992b;
                String key = (String) obj;
                List values = (List) obj2;
                Intrinsics.d(key, "key");
                Intrinsics.d(values, "values");
                d7.f5182i.G0(key, values);
                return Unit.INSTANCE;
            case 3:
                ((Integer) obj2).getClass();
                Cm.l.g((I7.a) this.f992b, (InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 4:
                H9.l lVar = (H9.l) this.f992b;
                int intValue = ((Integer) obj).intValue();
                String value3 = (String) obj2;
                Intrinsics.d(value3, "value");
                gl.l0 l0Var = lVar.f6279K;
                if (!((G9.g) l0Var.getValue()).f5706b) {
                    if (value3.length() == 0) {
                        z5 = false;
                    } else if (value3.length() == 1) {
                        z5 = false;
                        Qj.g gVar2 = new Qj.g(0, 9, 1);
                        Integer o12 = kotlin.text.p.o1(value3);
                        parseInt = (o12 != null && gVar2.f(o12.intValue())) ? Integer.parseInt(value3) : -1;
                        z6 = z5;
                        return Boolean.valueOf(z6);
                    }
                    if (intValue >= 0 && intValue < ((G9.g) l0Var.getValue()).f5705a.size()) {
                        do {
                            value = l0Var.getValue();
                            gVar = (G9.g) value;
                            I02 = CollectionsKt.I0(gVar.f5705a);
                            I02.set(intValue, Integer.valueOf(parseInt));
                        } while (!l0Var.h(value, G9.g.a(gVar, CollectionsKt.G0(I02), false, null, 0, 10)));
                        List list = ((G9.g) l0Var.getValue()).f5705a;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (((Number) it.next()).intValue() == -1) {
                                    z6 = true;
                                    return Boolean.valueOf(z6);
                                }
                            }
                        }
                        lVar.x();
                        z6 = true;
                        return Boolean.valueOf(z6);
                    }
                    z6 = z5;
                    return Boolean.valueOf(z6);
                }
                z5 = false;
                z6 = z5;
                return Boolean.valueOf(z6);
            case 5:
                return new q1.n(((InterfaceC4824e) this.f992b).a(0L, ((q1.r) obj).f54258a, (q1.t) obj2));
            case 6:
                s7.g gVar3 = (s7.g) this.f992b;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Mj.a.f(gVar3.f54839e, null, c3507s, 0, 2);
                } else {
                    c3507s.Q();
                }
                return Unit.INSTANCE;
            case 7:
                F9.d dVar2 = (F9.d) this.f992b;
                ((Integer) obj).intValue();
                String number = (String) obj2;
                Intrinsics.d(number, "number");
                dVar2.f5013b.invoke(number);
                return Unit.INSTANCE;
            case 8:
                O0 o02 = (O0) this.f992b;
                String name = (String) obj;
                List values2 = (List) obj2;
                Intrinsics.d(name, "name");
                Intrinsics.d(values2, "values");
                o02.G0(name, values2);
                return Unit.INSTANCE;
            case 9:
                ((Integer) obj2).getClass();
                P.W.k((C1067V) this.f992b, (InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 10:
                ((P.i0) this.f992b).d(((C5364b) obj2).f58658a);
                return Unit.INSTANCE;
            case 11:
                ((Integer) obj2).getClass();
                ((P.A0) this.f992b).a((InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 12:
                Qg.i iVar = (Qg.i) this.f992b;
                CheckoutError error = (CheckoutError) obj2;
                Intrinsics.d((PaymentMethodComponent) obj, "<unused var>");
                Intrinsics.d(error, "error");
                iVar.c("onFlowError", kotlin.collections.y.q(new Pair("code", "tokenizationFailure"), new Pair("message", error.getMessage())));
                return Unit.INSTANCE;
            case 13:
                S7.b bVar = (S7.b) this.f992b;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    bVar.Render(c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                return Unit.INSTANCE;
            case 14:
                Z9.c cVar = (Z9.c) this.f992b;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                int intValue4 = ((Integer) obj2).intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue4 & 1, (intValue4 & 3) != 2)) {
                    Mj.a.f(cVar, null, c3507s3, 0, 2);
                } else {
                    c3507s3.Q();
                }
                return Unit.INSTANCE;
            case 15:
                Lazy lazy = (Lazy) this.f992b;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj;
                int intValue5 = ((Integer) obj2).intValue();
                C3507s c3507s4 = (C3507s) interfaceC3500o4;
                if (c3507s4.N(intValue5 & 1, (intValue5 & 3) != 2)) {
                    ((CardComponent) lazy.getValue()).RenderStoredCardNewCardView(c3507s4, CardComponent.$stable);
                } else {
                    c3507s4.Q();
                }
                return Unit.INSTANCE;
            case 16:
                Yg.d dVar3 = (Yg.d) this.f992b;
                Yg.m mVar = (Yg.m) obj2;
                Intrinsics.d((String) obj, "<unused var>");
                long currentTimeMillis = mVar != null ? mVar.f18888c : System.currentTimeMillis();
                return mVar != null ? Yg.m.a(mVar, dVar3, null, currentTimeMillis, false, 10) : new Yg.m(dVar3, null, currentTimeMillis, dVar3.f18854d);
            case 17:
                Bitmap bitmap = (Bitmap) this.f992b;
                Yg.m existing = (Yg.m) obj2;
                Intrinsics.d((String) obj, "<unused var>");
                Intrinsics.d(existing, "existing");
                return Yg.m.a(existing, null, bitmap, 0L, false, 13);
            case 18:
                a2 = AddressComponent.a((AddressComponent) this.f992b, (InterfaceC3500o) obj, ((Integer) obj2).intValue());
                return a2;
            case 19:
                ((Integer) obj2).getClass();
                ((C1132a) this.f992b).a((InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 20:
                Sd.a aVar = (Sd.a) this.f992b;
                C5365c B10 = A0.M.B((RectF) obj);
                C5365c B11 = A0.M.B((RectF) obj2);
                switch (aVar.f15086a) {
                    case 21:
                        f6 = B10.f(B11);
                        break;
                    default:
                        long a11 = B10.a();
                        float intBitsToFloat = Float.intBitsToFloat((int) (a11 >> 32));
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (a11 & 4294967295L));
                        f6 = (intBitsToFloat < B11.f58662c) & (intBitsToFloat >= B11.f58660a) & (intBitsToFloat2 >= B11.f58661b) & (intBitsToFloat2 < B11.f58663d);
                        break;
                }
                return Boolean.valueOf(f6);
            case 21:
                ((Integer) obj2).getClass();
                AbstractC2205j0.g((J8.a) this.f992b, (InterfaceC3500o) obj, C3474b.t(9));
                return Unit.INSTANCE;
            case 22:
                ((Integer) obj2).getClass();
                AbstractC2205j0.a((c9.c) this.f992b, (InterfaceC3500o) obj, C3474b.t(7));
                return Unit.INSTANCE;
            case 23:
                p0.i iVar2 = (p0.i) this.f992b;
                ((Integer) obj).getClass();
                if (obj2 instanceof InterfaceC3490j) {
                    InterfaceC3490j interfaceC3490j = (InterfaceC3490j) obj2;
                    C5253K c5253k = iVar2.f53801h;
                    if (c5253k == null) {
                        C5253K c5253k2 = y.T.f57899a;
                        c5253k = new C5253K();
                        iVar2.f53801h = c5253k;
                    }
                    c5253k.j(interfaceC3490j);
                    iVar2.f53799f.b(interfaceC3490j);
                }
                if (obj2 instanceof h0.t0) {
                    iVar2.e((h0.t0) obj2);
                }
                if (obj2 instanceof C3497m0) {
                    ((C3497m0) obj2).d();
                }
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                C3505q0 c3505q0 = (C3505q0) this.f992b;
                Set set = (Set) obj;
                synchronized (c3505q0.f45882b) {
                    try {
                        if (((EnumC3499n0) c3505q0.f45898t.getValue()).compareTo(EnumC3499n0.f45855e) >= 0) {
                            C5253K c5253k3 = c3505q0.f45887g;
                            if (set instanceof j0.i) {
                                C5253K c5253k4 = ((j0.i) set).f49746a;
                                Object[] objArr = c5253k4.f57877b;
                                long[] jArr = c5253k4.f57876a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j10 = jArr[i10];
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            for (?? r13 = z10; r13 < i11; r13++) {
                                                if ((j10 & 255) < 128) {
                                                    Object obj3 = objArr[(i10 << 3) + r13];
                                                    if (!(obj3 instanceof r0.w) || ((r0.w) obj3).c(1)) {
                                                        c5253k3.a(obj3);
                                                    }
                                                }
                                                j10 >>= 8;
                                            }
                                            if (i11 != 8) {
                                            }
                                        }
                                        if (i10 != length) {
                                            i10++;
                                            z10 = false;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof r0.w) || ((r0.w) obj4).c(1)) {
                                        c5253k3.a(obj4);
                                    }
                                }
                            }
                            interfaceC3054m = c3505q0.w();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (interfaceC3054m != null) {
                    Result.Companion companion = Result.INSTANCE;
                    ((C3056n) interfaceC3054m).resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                }
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                fl.i iVar3 = (fl.i) this.f992b;
                Set set2 = (Set) obj;
                if (!(set2 instanceof j0.i)) {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj5 : set3) {
                            if ((obj5 instanceof r0.w) && !((r0.w) obj5).c(4)) {
                            }
                            iVar3.n(set2);
                        }
                    }
                    return Unit.INSTANCE;
                }
                C5253K c5253k5 = ((j0.i) set2).f49746a;
                Object[] objArr2 = c5253k5.f57877b;
                long[] jArr2 = c5253k5.f57876a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j11 = jArr2[i12];
                        if ((((~j11) << c10) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                            int i14 = 0;
                            while (i14 < i13) {
                                if ((j11 & 255) < 128) {
                                    Object obj6 = objArr2[(i12 << 3) + i14];
                                    c4 = c10;
                                    if ((obj6 instanceof r0.w) && !((r0.w) obj6).c(4)) {
                                    }
                                } else {
                                    c4 = c10;
                                }
                                j11 >>= 8;
                                i14++;
                                c10 = c4;
                            }
                            c2 = c10;
                            if (i13 != 8) {
                            }
                        } else {
                            c2 = c10;
                        }
                        if (i12 != length2) {
                            i12++;
                            c10 = c2;
                        }
                    }
                    iVar3.n(set2);
                }
                return Unit.INSTANCE;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                C3710e c3710e = (C3710e) this.f992b;
                int intValue6 = ((Integer) obj).intValue();
                String value4 = (String) obj2;
                Intrinsics.d(value4, "value");
                gl.l0 l0Var2 = c3710e.f47013I;
                if (!((Z8.d) l0Var2.getValue()).f19167b) {
                    if (value4.length() != 0) {
                        if (value4.length() == 1) {
                            Qj.g gVar4 = new Qj.g(0, 9, 1);
                            Integer o13 = kotlin.text.p.o1(value4);
                            parseInt2 = (o13 != null && gVar4.f(o13.intValue())) ? Integer.parseInt(value4) : -1;
                        }
                    }
                    if (intValue6 >= 0 && intValue6 < ((Z8.d) l0Var2.getValue()).f19166a.size()) {
                        do {
                            value2 = l0Var2.getValue();
                            dVar = (Z8.d) value2;
                            I03 = CollectionsKt.I0(dVar.f19166a);
                            I03.set(intValue6, Integer.valueOf(parseInt2));
                        } while (!l0Var2.h(value2, Z8.d.a(dVar, CollectionsKt.G0(I03), false, null, 0, 10)));
                        List list2 = ((Z8.d) l0Var2.getValue()).f19166a;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (((Number) it2.next()).intValue() == -1) {
                                    z10 = true;
                                }
                            }
                        }
                        c3710e.z();
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                ((Integer) obj2).getClass();
                kc.d.i((Function0) this.f992b, (InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                a10 = WalletComponent.a((WalletComponent) this.f992b, (InterfaceC3500o) obj, ((Integer) obj2).intValue());
                return a10;
            default:
                TokenizableComponent tokenizableComponent = (TokenizableComponent) this.f992b;
                InterfaceC3500o interfaceC3500o5 = (InterfaceC3500o) obj;
                int intValue7 = ((Integer) obj2).intValue();
                C3507s c3507s5 = (C3507s) interfaceC3500o5;
                if (c3507s5.N(intValue7 & 1, (intValue7 & 3) != 2)) {
                    tokenizableComponent.Render(c3507s5, 0);
                } else {
                    c3507s5.Q();
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ F(int i10, Object obj) {
        this.f991a = i10;
        this.f992b = obj;
    }
}
