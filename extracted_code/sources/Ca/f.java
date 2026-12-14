package Ca;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f2659a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2660b;

    public f(String viewMapKey, View view) {
        Intrinsics.d(view, "view");
        Intrinsics.d(viewMapKey, "viewMapKey");
        this.f2659a = new WeakReference(view);
        this.f2660b = viewMapKey;
    }

    public final View a() {
        WeakReference weakReference = this.f2659a;
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    public final String b() {
        return this.f2660b;
    }
}
