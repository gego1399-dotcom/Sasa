package e0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class H extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43229c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f43230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f43231e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f43232f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f43233g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f43234h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(boolean z5, Function1 function1, InterfaceC4837r interfaceC4837r, boolean z6, F f6, int i10) {
        super(2);
        this.f43230d = z5;
        this.f43232f = function1;
        this.f43233g = interfaceC4837r;
        this.f43231e = z6;
        this.f43234h = f6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f43229c) {
            case 0:
                ((Number) obj2).intValue();
                Function1 function1 = (Function1) this.f43232f;
                InterfaceC4837r interfaceC4837r = (InterfaceC4837r) this.f43233g;
                F f6 = (F) this.f43234h;
                M.a(this.f43230d, function1, interfaceC4837r, this.f43231e, f6, (InterfaceC3500o) obj, C3474b.t(385));
                break;
            default:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    if (c3507s.z()) {
                        c3507s.Q();
                        break;
                    }
                }
                N0.f43364a.a(this.f43230d, this.f43231e, (G.j) this.f43232f, null, (y1) this.f43233g, (A0.Q) this.f43234h, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, interfaceC3500o, 100663296, 200);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(boolean z5, boolean z6, G.j jVar, y1 y1Var, A0.Q q5) {
        super(2);
        this.f43230d = z5;
        this.f43231e = z6;
        this.f43232f = jVar;
        this.f43233g = y1Var;
        this.f43234h = q5;
    }
}
