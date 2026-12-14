package nc;

import com.google.android.gms.internal.measurement.InterfaceC2168f3;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* renamed from: nc.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC4387h0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52652a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2168f3 f52653b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f52654c;

    public /* synthetic */ RunnableC4387h0(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC2168f3 interfaceC2168f3, int i10) {
        this.f52652a = i10;
        this.f52653b = interfaceC2168f3;
        this.f52654c = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52652a) {
            case 0:
                C4394j1 p10 = this.f52654c.f30803a.p();
                InterfaceC2168f3 interfaceC2168f3 = this.f52653b;
                p10.B();
                p10.C();
                p10.P(new Ac.d(p10, p10.R(false), interfaceC2168f3, 18));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.f52654c;
                K1 k12 = appMeasurementDynamiteService.f30803a.f52676j;
                C4390i0.k(k12);
                C4390i0 c4390i0 = appMeasurementDynamiteService.f30803a;
                k12.r0(this.f52653b, c4390i0.f52689z != null && c4390i0.f52689z.booleanValue());
                break;
        }
    }
}
