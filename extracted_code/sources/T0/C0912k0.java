package T0;

import android.app.Activity;
import android.graphics.Rect;
import android.view.WindowManager;

/* renamed from: T0.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0912k0 implements InterfaceC0906h0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0912k0 f15391a = new C0912k0();

    @Override // T0.InterfaceC0906h0
    public final Rect a(Activity activity) {
        return ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
    }
}
