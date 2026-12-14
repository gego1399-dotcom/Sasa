package i;

import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.r;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: i.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3618e {

    /* renamed from: a, reason: collision with root package name */
    public final r f46492a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f46493b = new ArrayList();

    public C3618e(r rVar) {
        this.f46492a = rVar;
    }

    public final void a(C3616c c3616c) {
        this.f46492a.a(c3616c);
        this.f46493b.add(c3616c);
    }

    public final void b() {
        ArrayList arrayList = this.f46493b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f46492a.c((InterfaceC1347v) it.next());
        }
        arrayList.clear();
    }
}
