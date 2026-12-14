package le;

import ae.AbstractC1148b;
import ae.C1150d;
import com.google.android.gms.common.internal.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class l implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public static final C1150d f51405d = new C1150d(null, Collections.EMPTY_LIST);

    /* renamed from: a, reason: collision with root package name */
    public final r f51406a;

    /* renamed from: b, reason: collision with root package name */
    public C1150d f51407b;

    /* renamed from: c, reason: collision with root package name */
    public final k f51408c;

    public l(r rVar, k kVar) {
        this.f51408c = kVar;
        this.f51406a = rVar;
        this.f51407b = null;
    }

    public static l n(r rVar) {
        return new l(rVar, t.f51419a);
    }

    public final void f() {
        if (this.f51407b == null) {
            m mVar = m.f51409a;
            k kVar = this.f51408c;
            boolean equals = kVar.equals(mVar);
            C1150d c1150d = f51405d;
            if (equals) {
                this.f51407b = c1150d;
                return;
            }
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (p pVar : this.f51406a) {
                z5 = z5 || kVar.b(pVar.f51416b);
                arrayList.add(new p(pVar.f51415a, pVar.f51416b));
            }
            if (z5) {
                this.f51407b = new C1150d(kVar, arrayList);
            } else {
                this.f51407b = c1150d;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        f();
        return Objects.equal(this.f51407b, f51405d) ? this.f51406a.iterator() : this.f51407b.iterator();
    }

    public final l r(c cVar, r rVar) {
        r rVar2 = this.f51406a;
        r v10 = rVar2.v(cVar, rVar);
        C1150d c1150d = this.f51407b;
        C1150d c1150d2 = f51405d;
        boolean equal = Objects.equal(c1150d, c1150d2);
        k kVar = this.f51408c;
        if (equal && !kVar.b(rVar)) {
            return new l(v10, kVar, c1150d2);
        }
        C1150d c1150d3 = this.f51407b;
        if (c1150d3 == null || Objects.equal(c1150d3, c1150d2)) {
            return new l(v10, kVar, null);
        }
        r B02 = rVar2.B0(cVar);
        C1150d c1150d4 = this.f51407b;
        p pVar = new p(cVar, B02);
        AbstractC1148b abstractC1148b = c1150d4.f19919a;
        AbstractC1148b z5 = abstractC1148b.z(pVar);
        if (z5 != abstractC1148b) {
            c1150d4 = new C1150d(z5);
        }
        if (!rVar.isEmpty()) {
            c1150d4 = new C1150d(c1150d4.f19919a.y(null, new p(cVar, rVar)));
        }
        return new l(v10, kVar, c1150d4);
    }

    public l(r rVar, k kVar, C1150d c1150d) {
        this.f51408c = kVar;
        this.f51406a = rVar;
        this.f51407b = c1150d;
    }
}
