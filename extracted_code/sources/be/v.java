package be;

import dc.C2914i0;
import me.C4252c;

/* loaded from: classes3.dex */
public final class v implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23079a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f23080b;

    public /* synthetic */ v(x xVar, int i10) {
        this.f23079a = i10;
        this.f23080b = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23079a) {
            case 0:
                x xVar = this.f23080b;
                C2914i0 c2914i0 = xVar.f23093j;
                if (!xVar.f23085b && !xVar.f23086c) {
                    if (c2914i0.p()) {
                        c2914i0.i("timed out on connect", null, new Object[0]);
                    }
                    ((C4252c) xVar.f23084a.f16520b).a();
                    break;
                }
                break;
            default:
                x xVar2 = this.f23080b;
                V2.r rVar = xVar2.f23084a;
                if (rVar != null) {
                    rVar.q("0");
                    xVar2.e();
                    break;
                }
                break;
        }
    }
}
