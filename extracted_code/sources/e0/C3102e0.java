package e0;

import G0.C0397f;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* renamed from: e0.e0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3102e0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43567c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f43568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f43570f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f43571g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f43572h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f43573i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3102e0(Object obj, String str, InterfaceC4837r interfaceC4837r, long j10, int i10, int i11, int i12) {
        super(2);
        this.f43567c = i12;
        this.f43573i = obj;
        this.f43568d = str;
        this.f43569e = interfaceC4837r;
        this.f43570f = j10;
        this.f43571g = i10;
        this.f43572h = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f43567c) {
            case 0:
                ((Number) obj2).intValue();
                C0397f c0397f = (C0397f) this.f43573i;
                AbstractC3105f0.b(c0397f, this.f43568d, this.f43569e, this.f43570f, (InterfaceC3500o) obj, C3474b.t(this.f43571g | 1), this.f43572h);
                break;
            default:
                ((Number) obj2).intValue();
                F0.a aVar = (F0.a) this.f43573i;
                AbstractC3105f0.a(aVar, this.f43568d, this.f43569e, this.f43570f, (InterfaceC3500o) obj, C3474b.t(this.f43571g | 1), this.f43572h);
                break;
        }
        return Unit.INSTANCE;
    }
}
