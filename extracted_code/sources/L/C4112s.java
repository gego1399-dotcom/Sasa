package l;

import R1.W;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.google.android.recaptcha.internal.I7;
import java.util.WeakHashMap;

/* renamed from: l.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4112s extends Cm.l {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f51131c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51132d;

    public /* synthetic */ C4112s(int i10, Object obj) {
        this.f51131c = i10;
        this.f51132d = obj;
    }

    @Override // R1.InterfaceC0750c0
    public final void onAnimationEnd() {
        int i10 = this.f51131c;
        Object obj = this.f51132d;
        switch (i10) {
            case 0:
                LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = ((RunnableC4110q) obj).f51128b;
                layoutInflaterFactory2C4082A.f51001v.setAlpha(1.0f);
                layoutInflaterFactory2C4082A.f51004y.d(null);
                layoutInflaterFactory2C4082A.f51004y = null;
                break;
            case 1:
                LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A2 = (LayoutInflaterFactory2C4082A) obj;
                layoutInflaterFactory2C4082A2.f51001v.setAlpha(1.0f);
                layoutInflaterFactory2C4082A2.f51004y.d(null);
                layoutInflaterFactory2C4082A2.f51004y = null;
                break;
            default:
                LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A3 = (LayoutInflaterFactory2C4082A) ((I7) obj).f31783b;
                layoutInflaterFactory2C4082A3.f51001v.setVisibility(8);
                PopupWindow popupWindow = layoutInflaterFactory2C4082A3.f51002w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C4082A3.f51001v.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C4082A3.f51001v.getParent();
                    WeakHashMap weakHashMap = W.f13115a;
                    view.requestApplyInsets();
                }
                layoutInflaterFactory2C4082A3.f51001v.e();
                layoutInflaterFactory2C4082A3.f51004y.d(null);
                layoutInflaterFactory2C4082A3.f51004y = null;
                ViewGroup viewGroup = layoutInflaterFactory2C4082A3.f50960A;
                WeakHashMap weakHashMap2 = W.f13115a;
                viewGroup.requestApplyInsets();
                break;
        }
    }

    @Override // Cm.l, R1.InterfaceC0750c0
    public void onAnimationStart() {
        int i10 = this.f51131c;
        Object obj = this.f51132d;
        switch (i10) {
            case 0:
                ((RunnableC4110q) obj).f51128b.f51001v.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) obj;
                layoutInflaterFactory2C4082A.f51001v.setVisibility(0);
                if (layoutInflaterFactory2C4082A.f51001v.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C4082A.f51001v.getParent();
                    WeakHashMap weakHashMap = W.f13115a;
                    view.requestApplyInsets();
                    break;
                }
                break;
        }
    }
}
