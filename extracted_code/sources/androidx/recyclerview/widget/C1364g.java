package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* renamed from: androidx.recyclerview.widget.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1364g {

    /* renamed from: h, reason: collision with root package name */
    public static final ExecutorC1362f f22225h = new ExecutorC1362f();

    /* renamed from: a, reason: collision with root package name */
    public final C1354b f22226a;

    /* renamed from: b, reason: collision with root package name */
    public final M0 f22227b;

    /* renamed from: e, reason: collision with root package name */
    public List f22230e;

    /* renamed from: g, reason: collision with root package name */
    public int f22232g;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f22229d = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public List f22231f = Collections.EMPTY_LIST;

    /* renamed from: c, reason: collision with root package name */
    public final ExecutorC1362f f22228c = f22225h;

    public C1364g(C1354b c1354b, M0 m02) {
        this.f22226a = c1354b;
        this.f22227b = m02;
    }

    public final void a(List list, Runnable runnable) {
        Iterator it = this.f22229d.iterator();
        while (it.hasNext()) {
            InterfaceC1360e interfaceC1360e = (InterfaceC1360e) it.next();
            ((U) interfaceC1360e).f22200a.onCurrentListChanged(list, this.f22231f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void b(List list, Runnable runnable) {
        int i10 = this.f22232g + 1;
        this.f22232g = i10;
        List list2 = this.f22230e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List list3 = this.f22231f;
        C1354b c1354b = this.f22226a;
        if (list == null) {
            int size = list2.size();
            this.f22230e = null;
            this.f22231f = Collections.EMPTY_LIST;
            c1354b.b(0, size);
            a(list3, runnable);
            return;
        }
        if (list2 != null) {
            ((Executor) this.f22227b.f22039a).execute(new androidx.fragment.app.B0(this, list2, list, i10, runnable));
            return;
        }
        this.f22230e = list;
        this.f22231f = Collections.unmodifiableList(list);
        c1354b.a(0, list.size());
        a(list3, runnable);
    }
}
