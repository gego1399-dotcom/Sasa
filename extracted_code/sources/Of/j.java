package Of;

import Kf.l;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f11421d;

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f11422a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11423b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11424c;

    static {
        j jVar = new j();
        jVar.f11423b = false;
        jVar.f11424c = false;
        f11421d = jVar;
    }

    public final void a(boolean z5, boolean z6) {
        if ((z6 || z5) == (this.f11424c || this.f11423b)) {
            return;
        }
        Iterator it = Collections.unmodifiableCollection(c.f11405c.f11406a).iterator();
        while (it.hasNext()) {
            Vf.a aVar = ((l) it.next()).f9224e;
            boolean z10 = z6 || z5;
            if (aVar.f17040d != null) {
                Ol.l.h(aVar.f17040d, "setDeviceLockState", z10 ? "locked" : "unlocked");
            }
        }
    }
}
