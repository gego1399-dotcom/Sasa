package Kf;

import com.google.android.gms.internal.auth.AbstractC2083t;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final l f9179a;

    public a(l lVar) {
        this.f9179a = lVar;
    }

    public static a a(b bVar) {
        l lVar = (l) bVar;
        if (lVar.f9224e.f17038b != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        AbstractC2083t.k(lVar);
        a aVar = new a(lVar);
        lVar.f9224e.f17038b = aVar;
        return aVar;
    }
}
