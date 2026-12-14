package R6;

import android.view.View;
import androidx.fragment.app.N;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final Set f13760a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f13761b;

    @Override // R6.f
    public final void d(N n) {
        if (!this.f13761b && this.f13760a.add(n)) {
            View decorView = n.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new d(this, decorView));
        }
    }
}
