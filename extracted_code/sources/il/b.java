package Il;

import Ae.d;
import Gl.B;
import Gl.D;
import Gl.H;
import Gl.I;
import Gl.L;
import Gl.r;
import Gl.u;
import Gl.v;
import Ll.f;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

/* loaded from: classes.dex */
public final class b implements v {
    @Override // Gl.v
    public final I intercept(u uVar) {
        Throwable th2;
        int i10;
        f fVar = (f) uVar;
        System.currentTimeMillis();
        D request = fVar.f9903e;
        Intrinsics.d(request, "request");
        Throwable th3 = null;
        d dVar = new d(request, th3);
        if (request.a().f5906j) {
            dVar = new d(th3, th3);
        }
        D d7 = (D) dVar.f803a;
        I i11 = (I) dVar.f804b;
        if (d7 == null && i11 == null) {
            ArrayList arrayList = new ArrayList(20);
            return new I(request, B.HTTP_1_1, "Unsatisfiable Request (only-if-cached)", 504, null, new r((String[]) arrayList.toArray(new String[0])), Hl.b.f6705c, null, null, null, -1L, System.currentTimeMillis(), null);
        }
        if (d7 == null) {
            Intrinsics.checkNotNull(i11);
            H c2 = i11.c();
            I a2 = a.a(i11);
            H.b(a2, "cacheResponse");
            c2.f5848i = a2;
            return c2.a();
        }
        I b7 = fVar.b(d7);
        if (i11 != null) {
            if (b7.f5855d == 304) {
                H c4 = i11.c();
                r rVar = i11.f5857f;
                r rVar2 = b7.f5857f;
                ArrayList arrayList2 = new ArrayList(20);
                int size = rVar.size();
                int i12 = 0;
                while (true) {
                    th2 = th3;
                    if (i12 >= size) {
                        break;
                    }
                    String name = rVar.n(i12);
                    int i13 = size;
                    String value = rVar.t(i12);
                    r rVar3 = rVar;
                    if ("Warning".equalsIgnoreCase(name)) {
                        i10 = i12;
                        if (p.m1(value, "1", false)) {
                            i12 = i10 + 1;
                            th3 = th2;
                            size = i13;
                            rVar = rVar3;
                        }
                    } else {
                        i10 = i12;
                    }
                    if ("Content-Length".equalsIgnoreCase(name) || "Content-Encoding".equalsIgnoreCase(name) || "Content-Type".equalsIgnoreCase(name) || !a.b(name) || rVar2.f(name) == null) {
                        Intrinsics.d(name, "name");
                        Intrinsics.d(value, "value");
                        arrayList2.add(name);
                        arrayList2.add(StringsKt.g2(value).toString());
                    }
                    i12 = i10 + 1;
                    th3 = th2;
                    size = i13;
                    rVar = rVar3;
                }
                int size2 = rVar2.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    String name2 = rVar2.n(i14);
                    if (!"Content-Length".equalsIgnoreCase(name2) && !"Content-Encoding".equalsIgnoreCase(name2) && !"Content-Type".equalsIgnoreCase(name2) && a.b(name2)) {
                        String value2 = rVar2.t(i14);
                        Intrinsics.d(name2, "name");
                        Intrinsics.d(value2, "value");
                        arrayList2.add(name2);
                        arrayList2.add(StringsKt.g2(value2).toString());
                    }
                }
                c4.f5845f = new r((String[]) arrayList2.toArray(new String[0])).r();
                c4.f5850k = b7.f5862k;
                c4.f5851l = b7.f5863l;
                I a10 = a.a(i11);
                H.b(a10, "cacheResponse");
                c4.f5848i = a10;
                I a11 = a.a(b7);
                H.b(a11, "networkResponse");
                c4.f5847h = a11;
                c4.a();
                L l10 = b7.f5858g;
                Intrinsics.checkNotNull(l10);
                l10.close();
                Intrinsics.checkNotNull(th2);
                throw th2;
            }
            L l11 = i11.f5858g;
            if (l11 != null) {
                Hl.b.d(l11);
            }
        }
        Intrinsics.checkNotNull(b7);
        H c10 = b7.c();
        I a12 = a.a(i11);
        H.b(a12, "cacheResponse");
        c10.f5848i = a12;
        I a13 = a.a(b7);
        H.b(a13, "networkResponse");
        c10.f5847h = a13;
        return c10.a();
    }
}
