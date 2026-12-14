package e9;

import Cm.l;
import D.I;
import Rj.InterfaceC0851g;
import b9.EnumC1484D;
import c9.c;
import d9.C2876h;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.O0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: e9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3189a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44000a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2876h f44001b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f44002c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f44005f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f44006g;

    public /* synthetic */ C3189a(C2876h c2876h, c cVar, InterfaceC3475b0 interfaceC3475b0, InterfaceC3475b0 interfaceC3475b02, InterfaceC3475b0 interfaceC3475b03, b bVar) {
        this.f44001b = c2876h;
        this.f44002c = cVar;
        this.f44003d = interfaceC3475b0;
        this.f44004e = interfaceC3475b02;
        this.f44005f = interfaceC3475b03;
        this.f44006g = bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44000a) {
            case 0:
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) this.f44003d;
                O0 o02 = (O0) this.f44004e;
                O0 o03 = (O0) this.f44005f;
                b bVar = (b) this.f44006g;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    String str = (String) interfaceC3475b0.getValue();
                    Z8.b bVar2 = ((Z8.a) o02.getValue()).f19156b;
                    EnumC1484D enumC1484D = (EnumC1484D) o03.getValue();
                    boolean h6 = c3507s.h(bVar);
                    Object K5 = c3507s.K();
                    if (h6 || K5 == C3498n.f45850a) {
                        K5 = new I(0, bVar, b.class, "goToChallengeView", "goToChallengeView$rememberme_release()V", 0, 15);
                        c3507s.g0(K5);
                    }
                    l.b(this.f44001b, this.f44002c, str, bVar2, enumC1484D, (Function0) ((InterfaceC0851g) K5), c3507s, 48);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                l.b(this.f44001b, this.f44002c, (String) this.f44003d, (Z8.b) this.f44004e, (EnumC1484D) this.f44005f, (Function0) this.f44006g, (InterfaceC3500o) obj, C3474b.t(49));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C3189a(C2876h c2876h, c cVar, String str, Z8.b bVar, EnumC1484D enumC1484D, Function0 function0, int i10) {
        this.f44001b = c2876h;
        this.f44002c = cVar;
        this.f44003d = str;
        this.f44004e = bVar;
        this.f44005f = enumC1484D;
        this.f44006g = function0;
    }
}
