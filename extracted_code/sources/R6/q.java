package R6;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class q implements i {

    /* renamed from: a, reason: collision with root package name */
    public final Set f13783a = Collections.newSetFromMap(new WeakHashMap());

    @Override // R6.i
    public final void onDestroy() {
        Iterator it = Y6.m.e(this.f13783a).iterator();
        while (it.hasNext()) {
            ((V6.c) it.next()).onDestroy();
        }
    }

    @Override // R6.i
    public final void onStart() {
        Iterator it = Y6.m.e(this.f13783a).iterator();
        while (it.hasNext()) {
            ((V6.c) it.next()).onStart();
        }
    }

    @Override // R6.i
    public final void onStop() {
        Iterator it = Y6.m.e(this.f13783a).iterator();
        while (it.hasNext()) {
            ((V6.c) it.next()).onStop();
        }
    }
}
