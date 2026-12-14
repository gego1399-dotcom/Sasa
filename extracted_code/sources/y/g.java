package Y;

import P.Z;
import a0.C1067V;
import android.os.CancellationSignal;
import d1.L;
import dl.E0;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements CancellationSignal.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18532b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f18531a = i10;
        this.f18532b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.f18531a) {
            case 0:
                C1067V c1067v = (C1067V) this.f18532b;
                if (c1067v != null) {
                    Z z5 = c1067v.f19484d;
                    if (z5 != null) {
                        z5.e(L.f41645b);
                    }
                    Z z6 = c1067v.f19484d;
                    if (z6 != null) {
                        z6.f(L.f41645b);
                        break;
                    }
                }
                break;
            default:
                ((E0) this.f18532b).b(null);
                break;
        }
    }
}
