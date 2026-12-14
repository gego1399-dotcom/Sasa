package androidx.appcompat.widget;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: androidx.appcompat.widget.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1222d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20497a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f20498b;

    public /* synthetic */ RunnableC1222d(ActionBarOverlayLayout actionBarOverlayLayout, int i10) {
        this.f20497a = i10;
        this.f20498b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20497a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f20498b;
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.f20305w = actionBarOverlayLayout.f20289d.animate().translationY(BitmapDescriptorFactory.HUE_RED).setListener(actionBarOverlayLayout.f20306x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f20498b;
                actionBarOverlayLayout2.b();
                actionBarOverlayLayout2.f20305w = actionBarOverlayLayout2.f20289d.animate().translationY(-actionBarOverlayLayout2.f20289d.getHeight()).setListener(actionBarOverlayLayout2.f20306x);
                break;
        }
    }
}
