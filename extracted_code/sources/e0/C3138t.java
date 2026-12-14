package e0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* renamed from: e0.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3138t extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3140u f43749c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f43751e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f43752f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ A0.Q f43753g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f43754h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3138t(C3140u c3140u, InterfaceC4837r interfaceC4837r, float f6, float f10, A0.Q q5, long j10, int i10) {
        super(2);
        this.f43749c = c3140u;
        this.f43750d = interfaceC4837r;
        this.f43751e = f6;
        this.f43752f = f10;
        this.f43753g = q5;
        this.f43754h = j10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int t9 = C3474b.t(196609);
        this.f43749c.a(this.f43750d, this.f43751e, this.f43752f, this.f43753g, this.f43754h, (InterfaceC3500o) obj, t9);
        return Unit.INSTANCE;
    }
}
