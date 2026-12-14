package R6;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class m implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f13771a;

    public m(p pVar) {
        this.f13771a = pVar;
    }

    @Override // R6.a
    public final void a(boolean z5) {
        ArrayList arrayList;
        Y6.m.a();
        synchronized (this.f13771a) {
            arrayList = new ArrayList((HashSet) this.f13771a.f13782d);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(z5);
        }
    }
}
