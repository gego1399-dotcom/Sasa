package Kf;

import android.view.View;

/* loaded from: classes4.dex */
public abstract class b {
    public static l a(c cVar, d dVar) {
        if (Jf.a.f8488a.f8489a) {
            return new l(cVar, dVar);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public abstract void b(View view);

    public abstract void c();
}
