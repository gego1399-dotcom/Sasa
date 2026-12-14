package D0;

import A.B;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class m extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3139a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f3139a) {
            case 0:
                if (!(view instanceof n) || (outline2 = ((n) view).f3145e) == null) {
                    return;
                }
                outline.set(outline2);
                return;
            case 1:
                Intrinsics.b(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                B.u(view);
                throw null;
            case 2:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(BitmapDescriptorFactory.HUE_RED);
                return;
            case 3:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(BitmapDescriptorFactory.HUE_RED);
                return;
            default:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(BitmapDescriptorFactory.HUE_RED);
                return;
        }
    }
}
