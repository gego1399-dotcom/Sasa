package Od;

import java.util.Objects;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Ih.d f11313a;

    /* renamed from: b, reason: collision with root package name */
    public final h f11314b;

    public i(Ih.d dVar, Ud.c cVar) {
        this.f11313a = dVar;
        this.f11314b = new h(cVar);
    }

    public final void a(String str) {
        h hVar = this.f11314b;
        synchronized (hVar) {
            if (!Objects.equals(hVar.f11311b, str)) {
                h.a(hVar.f11310a, str, hVar.f11312c);
                hVar.f11311b = str;
            }
        }
    }
}
