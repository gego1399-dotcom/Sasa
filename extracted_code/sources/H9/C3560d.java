package h9;

import B5.b0;
import F.A;
import I.N;
import I.c0;
import Kj.n;
import O.f;
import O.g;
import am.y;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d9.AbstractC2870b;
import d9.C2876h;
import e0.AbstractC3106f1;
import e0.C3142v;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p0.h;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: h9.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3560d implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46183a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2876h f46184b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c9.c f46185c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f46186d;

    public /* synthetic */ C3560d(c9.c cVar, Function0 function0, C2876h c2876h) {
        this.f46185c = cVar;
        this.f46186d = function0;
        this.f46184b = c2876h;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f46183a) {
            case 0:
                K.d item = (K.d) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(item, "$this$item");
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 17) != 16)) {
                    InterfaceC4837r i10 = androidx.compose.foundation.layout.b.i(androidx.compose.foundation.layout.c.f20740a, BitmapDescriptorFactory.HUE_RED, 48, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
                    c9.c cVar = this.f46185c;
                    Intrinsics.d(cVar, "<this>");
                    c9.a aVar = cVar.f23616d;
                    f b7 = g.b(aVar.f23598c, aVar.f23599d, aVar.f23597b, aVar.f23596a);
                    float f6 = 16;
                    float f10 = 12;
                    AbstractC3106f1.a(this.f46186d, i10, false, b7, new C3142v(AbstractC2870b.a(cVar), AbstractC2870b.f(cVar), AbstractC2870b.c(cVar), AbstractC2870b.c(cVar)), null, new c0(f6, f10, f6, f10), h.d(1502410088, new A(6, cVar, this.f46184b), c3507s), c3507s, 817889328, 356);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                N FlowRow = (N) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(FlowRow, "$this$FlowRow");
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                    y yVar = (y) W8.d.f17790r.getValue();
                    C2876h c2876h = this.f46184b;
                    String h6 = j0.f.h(c2876h.a(yVar, c3507s2, 0), " ");
                    c9.c cVar2 = this.f46185c;
                    com.bumptech.glide.d.d(null, AbstractC2870b.h(cVar2), cVar2.f23614b.f23650f, h6, 0, null, c3507s2, 0, 49);
                    InterfaceC4837r a2 = androidx.compose.ui.platform.a.a(C4834o.f54997a, "rm_challenge_resend_button");
                    Function0 function0 = this.f46186d;
                    boolean f11 = c3507s2.f(function0);
                    Object K5 = c3507s2.K();
                    if (f11 || K5 == C3498n.f45850a) {
                        K5 = new b0(8, function0);
                        c3507s2.g0(K5);
                    }
                    com.bumptech.glide.d.d(androidx.compose.foundation.a.d(a2, null, (Function0) K5, 7), AbstractC2870b.a(cVar2), cVar2.f23614b.f23650f, c2876h.a((y) W8.d.f17789q.getValue(), c3507s2, 0), 0, null, c3507s2, 0, 48);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C3560d(C2876h c2876h, c9.c cVar, Function0 function0) {
        this.f46184b = c2876h;
        this.f46185c = cVar;
        this.f46186d = function0;
    }
}
