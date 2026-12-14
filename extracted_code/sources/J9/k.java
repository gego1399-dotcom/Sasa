package J9;

import A0.C0076u;
import com.checkout.components.rememberme.di.DiComponent;
import com.deliveryhero.adtechsdk.presentation.AdViewabilityBoundaryKt;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import q8.AbstractC4648a;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class k implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8337a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8338b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8339c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8341e;

    public /* synthetic */ k(int i10, String str, C0076u c0076u, int i11) {
        this.f8337a = 4;
        this.f8338b = i10;
        this.f8340d = str;
        this.f8341e = c0076u;
        this.f8339c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit AdViewabilityBoundary$lambda$3;
        switch (this.f8337a) {
            case 0:
                ((Integer) obj2).getClass();
                io.sentry.config.a.l((DiComponent) this.f8340d, (Kj.p) this.f8341e, (InterfaceC3500o) obj, C3474b.t(this.f8338b | 1), this.f8339c);
                break;
            case 1:
                int intValue = ((Integer) obj2).intValue();
                AdViewabilityBoundary$lambda$3 = AdViewabilityBoundaryKt.AdViewabilityBoundary$lambda$3((InterfaceC4837r) this.f8340d, (Function2) this.f8341e, this.f8338b, this.f8339c, (InterfaceC3500o) obj, intValue);
                break;
            case 2:
                ((Integer) obj2).getClass();
                Mj.a.f((Z9.c) this.f8340d, (String) this.f8341e, (InterfaceC3500o) obj, C3474b.t(this.f8338b | 1), this.f8339c);
                break;
            case 3:
                ((Integer) obj2).getClass();
                android.support.v4.media.session.a.c((c9.c) this.f8340d, (InterfaceC4837r) this.f8341e, (InterfaceC3500o) obj, C3474b.t(this.f8338b | 1), this.f8339c);
                break;
            default:
                ((Integer) obj2).getClass();
                int t9 = C3474b.t(this.f8339c | 1);
                AbstractC4648a.a(this.f8338b, (String) this.f8340d, (C0076u) this.f8341e, (InterfaceC3500o) obj, t9);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ k(Object obj, Object obj2, int i10, int i11, int i12) {
        this.f8337a = i12;
        this.f8340d = obj;
        this.f8341e = obj2;
        this.f8338b = i10;
        this.f8339c = i11;
    }
}
