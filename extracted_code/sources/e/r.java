package e;

import R1.I0;
import R1.J0;
import R1.L0;
import android.os.Build;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class r {
    public void a(Window window) {
    }

    public void b(C3079E statusBarStyle, C3079E navigationBarStyle, Window window, View view, boolean z5, boolean z6) {
        Intrinsics.d(statusBarStyle, "statusBarStyle");
        Intrinsics.d(navigationBarStyle, "navigationBarStyle");
        Intrinsics.d(window, "window");
        Intrinsics.d(view, "view");
        Hf.c.Q(window, false);
        window.setStatusBarColor(z5 ? statusBarStyle.f43057b : statusBarStyle.f43056a);
        window.setNavigationBarColor(z6 ? navigationBarStyle.f43057b : navigationBarStyle.f43056a);
        C3.c cVar = new C3.c(view);
        int i10 = Build.VERSION.SDK_INT;
        A2.k l02 = i10 >= 35 ? new L0(window, cVar) : i10 >= 30 ? new J0(window, cVar) : new I0(window, cVar);
        l02.X(!z5);
        l02.W(!z6);
    }
}
