package l;

import R1.C0748b0;
import R1.W;
import android.view.ViewGroup;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: l.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC4110q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51127a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C4082A f51128b;

    public /* synthetic */ RunnableC4110q(LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A, int i10) {
        this.f51127a = i10;
        this.f51128b = layoutInflaterFactory2C4082A;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f51127a) {
            case 0:
                LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51128b;
                if ((layoutInflaterFactory2C4082A.f50975O0 & 1) != 0) {
                    layoutInflaterFactory2C4082A.v(0);
                }
                if ((layoutInflaterFactory2C4082A.f50975O0 & 4096) != 0) {
                    layoutInflaterFactory2C4082A.v(108);
                }
                layoutInflaterFactory2C4082A.f50991Z = false;
                layoutInflaterFactory2C4082A.f50975O0 = 0;
                break;
            default:
                LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A2 = this.f51128b;
                layoutInflaterFactory2C4082A2.f51002w.showAtLocation(layoutInflaterFactory2C4082A2.f51001v, 55, 0, 0);
                C0748b0 c0748b0 = layoutInflaterFactory2C4082A2.f51004y;
                if (c0748b0 != null) {
                    c0748b0.b();
                }
                if (!layoutInflaterFactory2C4082A2.f51005z || (viewGroup = layoutInflaterFactory2C4082A2.f50960A) == null || !viewGroup.isLaidOut()) {
                    layoutInflaterFactory2C4082A2.f51001v.setAlpha(1.0f);
                    layoutInflaterFactory2C4082A2.f51001v.setVisibility(0);
                    break;
                } else {
                    layoutInflaterFactory2C4082A2.f51001v.setAlpha(BitmapDescriptorFactory.HUE_RED);
                    C0748b0 a2 = W.a(layoutInflaterFactory2C4082A2.f51001v);
                    a2.a(1.0f);
                    layoutInflaterFactory2C4082A2.f51004y = a2;
                    a2.d(new C4112s(0, this));
                    break;
                }
        }
    }
}
