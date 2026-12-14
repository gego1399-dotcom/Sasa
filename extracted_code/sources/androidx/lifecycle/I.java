package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import s.AbstractC4755f;
import s.C4757h;

/* loaded from: classes3.dex */
public final class I extends J {

    /* renamed from: c, reason: collision with root package name */
    public C4757h f21665c;

    @Override // androidx.lifecycle.G
    public final void onActive() {
        Iterator it = this.f21665c.iterator();
        while (true) {
            AbstractC4755f abstractC4755f = (AbstractC4755f) it;
            if (!abstractC4755f.hasNext()) {
                return;
            }
            H h6 = (H) ((Map.Entry) abstractC4755f.next()).getValue();
            h6.f21662a.observeForever(h6);
        }
    }

    @Override // androidx.lifecycle.G
    public final void onInactive() {
        Iterator it = this.f21665c.iterator();
        while (true) {
            AbstractC4755f abstractC4755f = (AbstractC4755f) it;
            if (!abstractC4755f.hasNext()) {
                return;
            }
            H h6 = (H) ((Map.Entry) abstractC4755f.next()).getValue();
            h6.f21662a.removeObserver(h6);
        }
    }
}
