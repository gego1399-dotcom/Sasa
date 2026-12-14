package W3;

import V3.H;
import V3.L;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4824e;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class A extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17453c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ L f17454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H f17455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f17456f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4824e f17457g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f17458h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f17459i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Function1 f17460j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function1 f17461k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f17462l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(L l10, H h6, InterfaceC4837r interfaceC4837r, InterfaceC4824e interfaceC4824e, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i10, int i11) {
        super(2);
        this.f17453c = i11;
        this.f17454d = l10;
        this.f17455e = h6;
        this.f17456f = interfaceC4837r;
        this.f17457g = interfaceC4824e;
        this.f17458h = function1;
        this.f17459i = function12;
        this.f17460j = function13;
        this.f17461k = function14;
        this.f17462l = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f17453c) {
            case 0:
                ((Number) obj2).intValue();
                Ol.l.c(this.f17454d, this.f17455e, this.f17456f, this.f17457g, this.f17458h, this.f17459i, this.f17460j, this.f17461k, (InterfaceC3500o) obj, C3474b.t(this.f17462l | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                Ol.l.c(this.f17454d, this.f17455e, this.f17456f, this.f17457g, this.f17458h, this.f17459i, this.f17460j, this.f17461k, (InterfaceC3500o) obj, C3474b.t(this.f17462l | 1));
                break;
            default:
                ((Number) obj2).intValue();
                Ol.l.c(this.f17454d, this.f17455e, this.f17456f, this.f17457g, this.f17458h, this.f17459i, this.f17460j, this.f17461k, (InterfaceC3500o) obj, C3474b.t(this.f17462l | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
