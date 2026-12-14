package G7;

import A0.C0076u;
import A0.T;
import B.C0132e;
import Cm.l;
import G0.A;
import G0.C0396e;
import G0.C0397f;
import G0.C0402k;
import G0.J;
import G0.n;
import G0.o;
import G0.v;
import J9.u;
import K.m;
import L.s;
import L.z;
import Rj.InterfaceC0851g;
import S9.f;
import W9.p;
import aa.C1136b;
import aa.C1138d;
import android.content.Context;
import com.checkout.address.model.AddressEditScreenStyle;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.model.CardScheme;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.O2;
import e0.t1;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.O0;
import h0.W;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k9.k;
import k9.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import s7.g;
import t0.C4834o;
import t0.InterfaceC4837r;
import y4.C5316i;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5575a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5576b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5577c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5579e;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f5575a = i10;
        this.f5576b = obj;
        this.f5577c = obj2;
        this.f5578d = obj3;
        this.f5579e = obj4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f5575a;
        W w6 = C3498n.f45850a;
        int i11 = 8;
        Object obj3 = this.f5579e;
        Object obj4 = this.f5578d;
        Object obj5 = this.f5577c;
        Object obj6 = this.f5576b;
        switch (i10) {
            case 0:
                I7.a aVar = (I7.a) obj6;
                I7.a aVar2 = (I7.a) obj5;
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) obj4;
                InterfaceC3475b0 interfaceC3475b02 = (InterfaceC3475b0) obj3;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(1 & intValue, (intValue & 3) != 2)) {
                    InterfaceC4837r n = androidx.compose.foundation.layout.c.n(androidx.compose.foundation.layout.b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 8, BitmapDescriptorFactory.HUE_RED, 11));
                    Map map = (Map) interfaceC3475b0.getValue();
                    boolean h6 = c3507s.h(aVar);
                    Object K5 = c3507s.K();
                    if (h6 || K5 == w6) {
                        O2 o22 = new O2(1, aVar, I7.a.class, "onCardSchemeSelected", "onCardSchemeSelected$card_standardRelease(Lcom/checkout/components/ui/model/CardScheme;)V", 0, 19);
                        c3507s.g0(o22);
                        K5 = o22;
                    }
                    Hf.c.d(n, map, (Function1) ((InterfaceC0851g) K5), (CardScheme) interfaceC3475b02.getValue(), aVar2.L().f54822e, c3507s, 6);
                } else {
                    c3507s.Q();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                l.d((Function0) obj6, (t1) obj5, (g) obj4, (InterfaceC4837r) obj3, (InterfaceC3500o) obj, C3474b.t(1));
                break;
            case 2:
                p pVar = (p) obj6;
                Function0 function0 = (Function0) obj5;
                Function1 function1 = (Function1) obj4;
                u uVar = (u) obj3;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(1 & intValue2, (intValue2 & 3) != 2)) {
                    boolean f6 = c3507s2.f(function1) | c3507s2.h(uVar);
                    Object K9 = c3507s2.K();
                    if (f6 || K9 == w6) {
                        K9 = new C0132e(i11, function1, uVar);
                        c3507s2.g0(K9);
                    }
                    Zl.b.d(pVar, function0, (Function0) K9, c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                s.a((Function0) obj6, (InterfaceC4837r) obj5, (z) obj4, (m) obj3, (InterfaceC3500o) obj, C3474b.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                kc.d.b((String) obj6, (Function0) obj5, (f) obj4, (Context) obj3, (InterfaceC3500o) obj, C3474b.t(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                jc.g.c((Function1) obj6, (C1136b) obj5, (Y9.b) obj4, (String) obj3, (InterfaceC3500o) obj, C3474b.t(3073));
                break;
            case 6:
                k9.b bVar = (k9.b) obj6;
                O0 o02 = (O0) obj5;
                O0 o03 = (O0) obj4;
                O0 o04 = (O0) obj3;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    k kVar = (k) o04.getValue();
                    boolean f10 = c3507s3.f(o02) | c3507s3.f(o03);
                    Object K10 = c3507s3.K();
                    if (f10 || K10 == w6) {
                        K10 = new q(o02, o03);
                        c3507s3.g0(K10);
                    }
                    bVar.d(kVar, (Function1) ((InterfaceC0851g) K10), c3507s3, 0);
                } else {
                    c3507s3.Q();
                }
                break;
            case 7:
                m9.l lVar = (m9.l) obj6;
                DesignTokens designTokens = (DesignTokens) obj5;
                PaymentState paymentState = (PaymentState) obj4;
                Function0 function02 = (Function0) obj3;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj;
                int intValue4 = ((Integer) obj2).intValue();
                C3507s c3507s4 = (C3507s) interfaceC3500o4;
                if (c3507s4.N(intValue4 & 1, (intValue4 & 3) != 2)) {
                    int i12 = DesignTokens.$stable;
                    AbstractC2083t.i(lVar, designTokens, paymentState, function02, c3507s4, (i12 << 3) | 8 | i12 | (PaymentState.$stable << 6));
                } else {
                    c3507s4.Q();
                }
                break;
            case 8:
                p pVar2 = (p) obj6;
                Function0 function03 = (Function0) obj5;
                Km.f fVar = (Km.f) obj4;
                AddressEditScreenStyle addressEditScreenStyle = (AddressEditScreenStyle) obj3;
                InterfaceC3500o interfaceC3500o5 = (InterfaceC3500o) obj;
                int intValue5 = ((Integer) obj2).intValue();
                C3507s c3507s5 = (C3507s) interfaceC3500o5;
                if (c3507s5.N(intValue5 & 1, (intValue5 & 3) != 2)) {
                    Y9.d dVar = pVar2.f17849b;
                    C1138d c1138d = pVar2.f17848a;
                    C0397f c0397f = com.bumptech.glide.c.f25486b;
                    if (c0397f != null) {
                        Intrinsics.checkNotNull(c0397f);
                    } else {
                        C0396e c0396e = new C0396e("AutoMirrored.Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        List list = J.f5315a;
                        T t9 = new T(C0076u.f320b);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new o(20.0f, 11.0f));
                        arrayList.add(new G0.m(7.83f));
                        arrayList.add(new v(5.59f, -5.59f));
                        arrayList.add(new n(12.0f, 4.0f));
                        arrayList.add(new v(-8.0f, 8.0f));
                        arrayList.add(new v(8.0f, 8.0f));
                        arrayList.add(new v(1.41f, -1.41f));
                        arrayList.add(new n(7.83f, 13.0f));
                        arrayList.add(new G0.m(20.0f));
                        arrayList.add(new A(-2.0f));
                        arrayList.add(C0402k.f5413c);
                        c0396e.c(1.0f, 1.0f, 1.0f, 1.0f, BitmapDescriptorFactory.HUE_RED, 1.0f, BitmapDescriptorFactory.HUE_RED, 0, 0, 2, t9, null, "", arrayList);
                        c0397f = c0396e.e();
                        com.bumptech.glide.c.f25486b = c0397f;
                        Intrinsics.checkNotNull(c0397f);
                    }
                    K0.c.f(dVar, c1138d, c0397f, null, function03, null, null, null, fVar, false, addressEditScreenStyle.getTopAppBarViewStyle(), c3507s5, 0, W9.q.f17850f, 744);
                } else {
                    c3507s5.Q();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                C5316i.a((DiComponent) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (InterfaceC3500o) obj, C3474b.t(1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.f5575a = i11;
        this.f5576b = obj;
        this.f5577c = obj2;
        this.f5578d = obj3;
        this.f5579e = obj4;
    }
}
