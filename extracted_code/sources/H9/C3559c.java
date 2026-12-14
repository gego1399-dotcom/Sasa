package h9;

import a.AbstractC1046a;
import d9.C2876h;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* renamed from: h9.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3559c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46177a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2876h f46178b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c9.c f46179c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f46180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f46181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f46182f;

    public /* synthetic */ C3559c(C2876h c2876h, c9.c cVar, InterfaceC4837r interfaceC4837r, Function0 function0, int i10) {
        this.f46178b = c2876h;
        this.f46179c = cVar;
        this.f46180d = interfaceC4837r;
        this.f46181e = function0;
        this.f46182f = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f46177a) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC3561e.a(C3474b.t(this.f46182f | 1), this.f46179c, this.f46178b, (InterfaceC3500o) obj, this.f46181e, this.f46180d);
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC1046a.a(C3474b.t(this.f46182f | 1), this.f46179c, this.f46178b, (InterfaceC3500o) obj, this.f46181e, this.f46180d);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C3559c(InterfaceC4837r interfaceC4837r, c9.c cVar, C2876h c2876h, Function0 function0, int i10) {
        this.f46180d = interfaceC4837r;
        this.f46179c = cVar;
        this.f46178b = c2876h;
        this.f46181e = function0;
        this.f46182f = i10;
    }
}
