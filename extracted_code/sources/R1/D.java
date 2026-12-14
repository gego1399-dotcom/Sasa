package R1;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes3.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final C f13086a;

    public D(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f13086a = new B(nestedScrollView);
        } else {
            this.f13086a = new L6.E(16);
        }
    }
}
