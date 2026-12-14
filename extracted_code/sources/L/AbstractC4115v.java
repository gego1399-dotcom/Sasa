package l;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import i1.C3642E;
import java.util.Objects;

/* renamed from: l.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4115v {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A) {
        Objects.requireNonNull(layoutInflaterFactory2C4082A);
        Oc.c cVar = new Oc.c(2, layoutInflaterFactory2C4082A);
        C3642E.e(obj).registerOnBackInvokedCallback(1000000, cVar);
        return cVar;
    }

    public static void c(Object obj, Object obj2) {
        C3642E.e(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
