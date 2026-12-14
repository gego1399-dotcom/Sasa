package l;

import R1.W;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.WeakHashMap;

/* renamed from: l.J, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4091J extends Cm.l {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f51031c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4093L f51032d;

    public /* synthetic */ C4091J(C4093L c4093l, int i10) {
        this.f51031c = i10;
        this.f51032d = c4093l;
    }

    @Override // R1.InterfaceC0750c0
    public final void onAnimationEnd() {
        View view;
        int i10 = this.f51031c;
        C4093L c4093l = this.f51032d;
        switch (i10) {
            case 0:
                if (c4093l.f51052o && (view = c4093l.f51046g) != null) {
                    view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                    c4093l.f51043d.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                }
                c4093l.f51043d.setVisibility(8);
                c4093l.f51043d.setTransitioning(false);
                c4093l.f51057t = null;
                I7 i72 = c4093l.f51050k;
                if (i72 != null) {
                    i72.l(c4093l.f51049j);
                    c4093l.f51049j = null;
                    c4093l.f51050k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c4093l.f51042c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = W.f13115a;
                    actionBarOverlayLayout.requestApplyInsets();
                    break;
                }
                break;
            default:
                c4093l.f51057t = null;
                c4093l.f51043d.requestLayout();
                break;
        }
    }
}
