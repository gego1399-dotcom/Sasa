package P;

import d1.C2836g;
import h0.C3474b;
import h0.InterfaceC3500o;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* renamed from: P.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0673q implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11921a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2836g f11922b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f11923c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1.M f11924d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f11925e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11926f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11927g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f11928h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f11929i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f11930j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f11931k;

    public /* synthetic */ C0673q(C2836g c2836g, InterfaceC4837r interfaceC4837r, d1.M m, Function1 function1, int i10, boolean z5, int i11, int i12, Map map, int i13) {
        this.f11922b = c2836g;
        this.f11923c = interfaceC4837r;
        this.f11924d = m;
        this.f11928h = function1;
        this.f11926f = i10;
        this.f11925e = z5;
        this.f11927g = i11;
        this.f11929i = i12;
        this.f11931k = map;
        this.f11930j = i13;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11921a) {
            case 0:
                ((Integer) obj2).getClass();
                W.b(this.f11922b, this.f11923c, this.f11924d, this.f11928h, this.f11926f, this.f11925e, this.f11927g, this.f11929i, (Map) this.f11931k, (InterfaceC3500o) obj, C3474b.t(this.f11930j | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                W.e(this.f11922b, this.f11923c, this.f11924d, this.f11925e, this.f11926f, this.f11927g, this.f11928h, (Function1) this.f11931k, (InterfaceC3500o) obj, C3474b.t(this.f11929i | 1), this.f11930j);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C0673q(C2836g c2836g, InterfaceC4837r interfaceC4837r, d1.M m, boolean z5, int i10, int i11, Function1 function1, Function1 function12, int i12, int i13) {
        this.f11922b = c2836g;
        this.f11923c = interfaceC4837r;
        this.f11924d = m;
        this.f11925e = z5;
        this.f11926f = i10;
        this.f11927g = i11;
        this.f11928h = function1;
        this.f11931k = function12;
        this.f11929i = i12;
        this.f11930j = i13;
    }
}
