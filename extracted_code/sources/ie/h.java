package ie;

import com.google.android.recaptcha.internal.I7;
import de.AbstractC2955f;
import de.C2957h;
import de.C2959j;
import g0.AbstractC3328c;
import io.flutter.plugin.platform.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je.InterfaceC3941b;
import le.k;
import le.l;
import le.p;
import le.r;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final g f47159a;

    /* renamed from: b, reason: collision with root package name */
    public final j f47160b;

    /* renamed from: c, reason: collision with root package name */
    public I7 f47161c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f47162d;

    /* renamed from: e, reason: collision with root package name */
    public final I7 f47163e;

    public h(g gVar, I7 i72) {
        this.f47159a = gVar;
        f fVar = gVar.f47158b;
        y yVar = new y(13, fVar.f47155g);
        InterfaceC3941b yVar2 = fVar.h() ? new y(13, fVar.f47155g) : fVar.d() ? new Dc.g(fVar) : new C2959j(fVar);
        this.f47160b = new j(yVar2);
        N1.b bVar = (N1.b) i72.f31783b;
        N1.b bVar2 = (N1.b) i72.f31782a;
        l lVar = new l(le.j.f51404e, gVar.f47158b.f47155g);
        l lVar2 = (l) bVar.f10485c;
        yVar.i(lVar, lVar2, null);
        this.f47161c = new I7(new N1.b(yVar2.i(lVar, (l) bVar2.f10485c, null), bVar2.f10483a, yVar2.q()), new N1.b(lVar2, bVar.f10483a, false));
        this.f47162d = new ArrayList();
        I7 i73 = new I7();
        i73.f31782a = gVar;
        i73.f31783b = gVar.f47158b.f47155g;
        this.f47163e = i73;
    }

    public final ArrayList a(ArrayList arrayList, l lVar, AbstractC2955f abstractC2955f) {
        List asList = abstractC2955f == null ? this.f47162d : Arrays.asList(abstractC2955f);
        I7 i72 = this.f47163e;
        i72.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3759b c3759b = (C3759b) it.next();
            if (AbstractC3328c.c(c3759b.f47138a, 4)) {
                k kVar = (k) i72.f31783b;
                r rVar = c3759b.f47140c.f51406a;
                r rVar2 = c3759b.f47139b.f51406a;
                le.c cVar = le.c.f51389b;
                if (kVar.compare(new p(cVar, rVar), new p(cVar, rVar2)) != 0) {
                    arrayList3.add(new C3759b(3, c3759b.f47139b, c3759b.f47141d, null, null));
                }
            }
        }
        i72.w(arrayList2, 1, arrayList, asList, lVar);
        i72.w(arrayList2, 2, arrayList, asList, lVar);
        i72.w(arrayList2, 3, arrayList3, asList, lVar);
        i72.w(arrayList2, 4, arrayList, asList, lVar);
        i72.w(arrayList2, 5, arrayList, asList, lVar);
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public final List b(AbstractC2955f abstractC2955f, Yd.c cVar) {
        ?? r22;
        int i10 = 0;
        ArrayList arrayList = this.f47162d;
        if (cVar != null) {
            r22 = new ArrayList();
            ge.k.b("A cancel should cancel all event registrations", abstractC2955f == null);
            C2957h c2957h = this.f47159a.f47157a;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                r22.add(new C3758a((AbstractC2955f) it.next(), cVar, c2957h));
            }
        } else {
            r22 = Collections.EMPTY_LIST;
        }
        if (abstractC2955f == null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((AbstractC2955f) it2.next()).h();
            }
            arrayList.clear();
            return r22;
        }
        int i11 = -1;
        while (true) {
            if (i10 >= arrayList.size()) {
                i10 = i11;
                break;
            }
            AbstractC2955f abstractC2955f2 = (AbstractC2955f) arrayList.get(i10);
            if (abstractC2955f2.f(abstractC2955f)) {
                if (abstractC2955f2.f42390a.get()) {
                    break;
                }
                i11 = i10;
            }
            i10++;
        }
        if (i10 != -1) {
            AbstractC2955f abstractC2955f3 = (AbstractC2955f) arrayList.get(i10);
            arrayList.remove(i10);
            abstractC2955f3.h();
        }
        return r22;
    }
}
