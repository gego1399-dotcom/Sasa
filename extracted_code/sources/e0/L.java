package e0;

import c1.EnumC1547a;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class L extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EnumC1547a f43286c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f43287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f43289f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ F f43290g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f43291h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(EnumC1547a enumC1547a, Function0 function0, InterfaceC4837r interfaceC4837r, boolean z5, F f6, int i10) {
        super(2);
        this.f43286c = enumC1547a;
        this.f43287d = function0;
        this.f43288e = interfaceC4837r;
        this.f43289f = z5;
        this.f43290g = f6;
        this.f43291h = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        M.c(this.f43286c, this.f43287d, this.f43288e, this.f43289f, this.f43290g, (InterfaceC3500o) obj, C3474b.t(this.f43291h | 1));
        return Unit.INSTANCE;
    }
}
