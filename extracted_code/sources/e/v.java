package e;

import R1.I0;
import R1.J0;
import R1.L0;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class v extends u {
    @Override // e.t, e.r
    public void b(C3079E statusBarStyle, C3079E navigationBarStyle, Window window, View view, boolean z5, boolean z6) {
        Intrinsics.d(statusBarStyle, "statusBarStyle");
        Intrinsics.d(navigationBarStyle, "navigationBarStyle");
        Intrinsics.d(window, "window");
        Intrinsics.d(view, "view");
        Hf.c.Q(window, false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((attributes.flags & 256) != 0 || attributes.width != -2 || attributes.height != -2) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(new U1.d(viewGroup.getContext(), CollectionsKt.listOf(new U1.a(2, 0), new U1.a(1, 0), new U1.a(4, 0), new U1.a(8, 0))));
        }
        window.setNavigationBarContrastEnforced(true);
        C3.c cVar = new C3.c(view);
        int i10 = Build.VERSION.SDK_INT;
        A2.k l02 = i10 >= 35 ? new L0(window, cVar) : i10 >= 30 ? new J0(window, cVar) : new I0(window, cVar);
        l02.X(!z5);
        l02.W(!z6);
    }
}
