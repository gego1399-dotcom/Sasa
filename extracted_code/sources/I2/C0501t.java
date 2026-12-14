package I2;

import C2.InterfaceC0220m;
import R1.H0;
import R1.InterfaceC0779x;
import android.os.Build;
import android.view.View;

/* renamed from: I2.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0501t implements InterfaceC0220m, InterfaceC0779x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7352a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7353b;

    public /* synthetic */ C0501t(int i10, int i11) {
        this.f7352a = i11;
        this.f7353b = i10;
    }

    @Override // R1.InterfaceC0779x
    public H0 C(H0 h02, View view) {
        int i10 = Build.VERSION.SDK_INT;
        R1.v0 u0Var = i10 >= 36 ? new R1.u0(h02) : i10 >= 35 ? new R1.t0(h02) : i10 >= 34 ? new R1.s0(h02) : i10 >= 31 ? new R1.r0(h02) : i10 >= 30 ? new R1.q0(h02) : i10 >= 29 ? new R1.p0(h02) : new R1.n0(h02);
        u0Var.d(this.f7353b, I1.b.f6916e);
        return u0Var.b();
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        switch (this.f7352a) {
            case 0:
                ((z2.K) obj).onRepeatModeChanged(this.f7353b);
                break;
            default:
                J2.b bVar = (J2.b) obj;
                bVar.getClass();
                J2.g gVar = (J2.g) bVar;
                int i10 = this.f7353b;
                if (i10 == 1) {
                    gVar.f8189v = true;
                }
                gVar.f8182l = i10;
                break;
        }
    }

    public /* synthetic */ C0501t(J2.a aVar, int i10, z2.L l10, z2.L l11) {
        this.f7352a = 1;
        this.f7353b = i10;
    }
}
