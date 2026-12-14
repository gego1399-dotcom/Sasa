package hi;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class p implements Sh.g {

    /* renamed from: a, reason: collision with root package name */
    public Sh.g f46418a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f46419b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f46420c = false;

    @Override // Sh.g
    public final void a() {
        n nVar = new n();
        if (!this.f46420c) {
            this.f46419b.add(nVar);
        }
        b();
        this.f46420c = true;
    }

    public final void b() {
        if (this.f46418a == null) {
            return;
        }
        ArrayList arrayList = this.f46419b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof n) {
                this.f46418a.a();
            } else if (next instanceof o) {
                o oVar = (o) next;
                this.f46418a.error(oVar.f46415a, oVar.f46416b, oVar.f46417c);
            } else {
                this.f46418a.success(next);
            }
        }
        arrayList.clear();
    }

    @Override // Sh.g
    public final void error(String str, String str2, Object obj) {
        o oVar = new o();
        oVar.f46415a = str;
        oVar.f46416b = str2;
        oVar.f46417c = obj;
        if (!this.f46420c) {
            this.f46419b.add(oVar);
        }
        b();
    }

    @Override // Sh.g
    public final void success(Object obj) {
        if (!this.f46420c) {
            this.f46419b.add(obj);
        }
        b();
    }
}
