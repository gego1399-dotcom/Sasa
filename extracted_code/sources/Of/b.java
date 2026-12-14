package Of;

import Kf.l;
import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class b extends e {

    /* renamed from: d, reason: collision with root package name */
    public static final b f11404d = new b();

    @Override // Of.e
    public final void a(boolean z5) {
        Iterator it = Collections.unmodifiableCollection(c.f11405c.f11406a).iterator();
        while (it.hasNext()) {
            Vf.a aVar = ((l) it.next()).f9224e;
            if (aVar.f17040d != null) {
                Ol.l.h(aVar.f17040d, "setState", z5 ? "foregrounded" : "backgrounded", aVar.f17037a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Of.e
    public final boolean b() {
        Iterator it = Collections.unmodifiableCollection(c.f11405c.f11407b).iterator();
        while (it.hasNext()) {
            View view = (View) ((l) it.next()).f9223d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
