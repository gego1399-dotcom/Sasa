package Oc;

import android.window.OnBackInvokedCallback;
import l.LayoutInflaterFactory2C4082A;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11272b;

    public /* synthetic */ c(int i10, Object obj) {
        this.f11271a = i10;
        this.f11272b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f11271a) {
            case 0:
                ((b) this.f11272b).d();
                break;
            case 1:
                ((Runnable) this.f11272b).run();
                break;
            default:
                ((LayoutInflaterFactory2C4082A) this.f11272b).D();
                break;
        }
    }
}
