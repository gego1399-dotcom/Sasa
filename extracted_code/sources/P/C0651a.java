package P;

import a0.InterfaceC1083l;
import aa.C1138d;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;
import x8.AbstractC5192a;

/* renamed from: P.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0651a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11773a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f11774b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11775c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11776d;

    public /* synthetic */ C0651a(long j10, C1138d c1138d, Y9.d dVar, int i10) {
        this.f11774b = j10;
        this.f11775c = c1138d;
        this.f11776d = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11773a) {
            case 0:
                ((Integer) obj2).getClass();
                int t9 = C3474b.t(1);
                AbstractC0659e.a((InterfaceC1083l) this.f11775c, (InterfaceC4837r) this.f11776d, this.f11774b, (InterfaceC3500o) obj, t9);
                break;
            default:
                ((Integer) obj2).getClass();
                int t10 = C3474b.t(1);
                AbstractC5192a.f(this.f11774b, (C1138d) this.f11775c, (Y9.d) this.f11776d, (InterfaceC3500o) obj, t10);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C0651a(InterfaceC1083l interfaceC1083l, InterfaceC4837r interfaceC4837r, long j10, int i10) {
        this.f11775c = interfaceC1083l;
        this.f11776d = interfaceC4837r;
        this.f11774b = j10;
    }
}
