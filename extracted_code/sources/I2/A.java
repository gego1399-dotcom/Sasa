package I2;

import C2.InterfaceC0220m;
import z2.C5387m;

/* loaded from: classes3.dex */
public final /* synthetic */ class A implements InterfaceC0220m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6937a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z2.c0 f6938b;

    public /* synthetic */ A(J2.a aVar, z2.c0 c0Var) {
        this.f6938b = c0Var;
    }

    @Override // C2.InterfaceC0220m
    public final void invoke(Object obj) {
        switch (this.f6937a) {
            case 0:
                ((z2.K) obj).onVideoSizeChanged(this.f6938b);
                break;
            default:
                J2.g gVar = (J2.g) ((J2.b) obj);
                E6.m mVar = gVar.f8184p;
                z2.c0 c0Var = this.f6938b;
                if (mVar != null) {
                    androidx.media3.common.b bVar = (androidx.media3.common.b) mVar.f4071b;
                    if (bVar.f21815v == -1) {
                        C5387m a2 = bVar.a();
                        a2.f58932t = c0Var.f58877a;
                        a2.u = c0Var.f58878b;
                        gVar.f8184p = new E6.m(new androidx.media3.common.b(a2), mVar.f4070a, (String) mVar.f4072c);
                    }
                }
                int i10 = c0Var.f58877a;
                break;
        }
    }

    public /* synthetic */ A(z2.c0 c0Var) {
        this.f6938b = c0Var;
    }
}
