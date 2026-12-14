package nc;

import android.content.Intent;

/* loaded from: classes3.dex */
public final class u1 extends AbstractC4398l {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f52856e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4409p0 f52857f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(InterfaceC4409p0 interfaceC4409p0, InterfaceC4409p0 interfaceC4409p02, int i10) {
        super(interfaceC4409p02);
        this.f52856e = i10;
        this.f52857f = interfaceC4409p0;
    }

    @Override // nc.AbstractC4398l
    public final void a() {
        switch (this.f52856e) {
            case 0:
                v1 v1Var = (v1) this.f52857f;
                v1Var.G();
                S s6 = ((C4390i0) v1Var.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52434o.b("Starting upload from DelayedRunnable");
                v1Var.f52883c.q();
                break;
            default:
                E1 e12 = (E1) this.f52857f;
                e12.c().B();
                String str = (String) e12.f52294r.pollFirst();
                if (str != null) {
                    e12.f52278J = e12.e().elapsedRealtime();
                    e12.b().f52434o.c(str, "Sending trigger URI notification to app");
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    E1.S(e12.m.f52668b, intent);
                }
                e12.H();
                break;
        }
    }
}
