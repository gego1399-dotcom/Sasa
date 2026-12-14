package R1;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes3.dex */
public abstract class O {
    public static H0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        H0 g8 = H0.g(null, rootWindowInsets);
        E0 e02 = g8.f13098a;
        e02.y(g8);
        View rootView = view.getRootView();
        e02.d(rootView);
        e02.p(rootView);
        e02.q();
        return g8;
    }
}
