package e0;

import c1.EnumC1547a;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class J extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f43249c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnumC1547a f43250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43251e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ F f43252f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f43253g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(boolean z5, EnumC1547a enumC1547a, InterfaceC4837r interfaceC4837r, F f6, int i10) {
        super(2);
        this.f43249c = z5;
        this.f43250d = enumC1547a;
        this.f43251e = interfaceC4837r;
        this.f43252f = f6;
        this.f43253g = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        M.b(this.f43249c, this.f43250d, this.f43251e, this.f43252f, (InterfaceC3500o) obj, C3474b.t(this.f43253g | 1));
        return Unit.INSTANCE;
    }
}
