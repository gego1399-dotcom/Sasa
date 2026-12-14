package e0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class Y0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43494c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f43495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f43496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f43497f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f43498g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(InterfaceC4837r interfaceC4837r, long j10, float f6, long j11, int i10, int i11) {
        super(2);
        this.f43494c = interfaceC4837r;
        this.f43495d = j10;
        this.f43496e = f6;
        this.f43497f = j11;
        this.f43498g = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int t9 = C3474b.t(7);
        AbstractC3091a1.a(this.f43494c, this.f43495d, this.f43496e, this.f43497f, this.f43498g, (InterfaceC3500o) obj, t9);
        return Unit.INSTANCE;
    }
}
