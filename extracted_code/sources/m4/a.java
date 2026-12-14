package M4;

import F4.b;
import I4.l;
import R1.H0;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowInsets;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10145a = new a();

    public static Rect a(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
        Intrinsics.c(bounds, "wm.currentWindowMetrics.bounds");
        return bounds;
    }

    public static l c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        H0 g8 = H0.g(null, windowManager.getCurrentWindowMetrics().getWindowInsets());
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        Intrinsics.c(bounds, "wm.currentWindowMetrics.bounds");
        return new l(new b(bounds), g8);
    }

    public static Rect d(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
        Intrinsics.c(bounds, "wm.maximumWindowMetrics.bounds");
        return bounds;
    }

    public final H0 b(Context context) {
        Intrinsics.d(context, "context");
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        Intrinsics.c(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return H0.g(null, windowInsets);
    }
}
