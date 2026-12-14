package W3;

import A.C0047p;
import A.C0055y;
import A.S;
import A.e0;
import A.f0;
import A.r0;
import V3.C0983m;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.O0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class x extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f17528c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f17529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f17530e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f17531f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f17532g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ O0 f17533h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f17534i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Map map, i iVar, Function1 function1, Function1 function12, Function1 function13, O0 o02, InterfaceC3475b0 interfaceC3475b0) {
        super(1);
        this.f17528c = map;
        this.f17529d = iVar;
        this.f17530e = function1;
        this.f17531f = function12;
        this.f17532g = function13;
        this.f17533h = o02;
        this.f17534i = interfaceC3475b0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0055y c0055y = (C0055y) obj;
        boolean contains = ((List) this.f17533h.getValue()).contains(c0055y.b());
        float f6 = BitmapDescriptorFactory.HUE_RED;
        if (!contains) {
            e0 e0Var = e0.f116b;
            f0 f0Var = f0.f127b;
            int i10 = androidx.compose.animation.a.f20660b;
            return new S(e0Var, f0Var, BitmapDescriptorFactory.HUE_RED, new r0(C0047p.f180d));
        }
        String str = ((C0983m) c0055y.b()).f16674f;
        Map map = this.f17528c;
        Float f10 = (Float) map.get(str);
        if (f10 != null) {
            f6 = f10.floatValue();
        } else {
            map.put(((C0983m) c0055y.b()).f16674f, Float.valueOf(BitmapDescriptorFactory.HUE_RED));
        }
        if (!Intrinsics.areEqual(((C0983m) c0055y.a()).f16674f, ((C0983m) c0055y.b()).f16674f)) {
            f6 = (((Boolean) ((H0) this.f17529d.f17479c).getValue()).booleanValue() || ((Boolean) this.f17534i.getValue()).booleanValue()) ? f6 - 1.0f : f6 + 1.0f;
        }
        map.put(((C0983m) c0055y.a()).f16674f, Float.valueOf(f6));
        return new S((e0) this.f17530e.invoke(c0055y), (f0) this.f17531f.invoke(c0055y), f6, (r0) this.f17532g.invoke(c0055y));
    }
}
