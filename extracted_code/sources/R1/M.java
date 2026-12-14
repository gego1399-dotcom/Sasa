package R1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class M implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public H0 f13108a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f13109b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0779x f13110c;

    public M(View view, InterfaceC0779x interfaceC0779x) {
        this.f13109b = view;
        this.f13110c = interfaceC0779x;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        H0 g8 = H0.g(view, windowInsets);
        int i10 = Build.VERSION.SDK_INT;
        InterfaceC0779x interfaceC0779x = this.f13110c;
        if (i10 < 30) {
            N.a(windowInsets, this.f13109b);
            if (g8.equals(this.f13108a)) {
                return interfaceC0779x.C(g8, view).f();
            }
        }
        this.f13108a = g8;
        H0 C9 = interfaceC0779x.C(g8, view);
        if (i10 >= 30) {
            return C9.f();
        }
        WeakHashMap weakHashMap = W.f13115a;
        view.requestApplyInsets();
        return C9.f();
    }
}
