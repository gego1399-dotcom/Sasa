package Gm;

import Em.InterfaceC0310o;
import Gl.L;
import Ig.C0533t;
import Ig.r;
import Ig.x;
import Ig.z;
import Vl.C1022m;
import Vl.InterfaceC1021l;
import xe.C5200d;

/* loaded from: classes4.dex */
public final class c implements InterfaceC0310o {

    /* renamed from: b, reason: collision with root package name */
    public static final C1022m f6034b;

    /* renamed from: a, reason: collision with root package name */
    public final r f6035a;

    static {
        C1022m c1022m = C1022m.f17163d;
        f6034b = C5200d.d("EFBBBF");
    }

    public c(r rVar) {
        this.f6035a = rVar;
    }

    @Override // Em.InterfaceC0310o
    public final Object h(Object obj) {
        L l10 = (L) obj;
        InterfaceC1021l c2 = l10.c();
        try {
            if (c2.H0(0L, f6034b)) {
                c2.skip(r1.f17164a.length);
            }
            z zVar = new z(c2);
            Object fromJson = this.f6035a.fromJson(zVar);
            if (zVar.d() != x.f8068j) {
                throw new C0533t("JSON document was not fully consumed.");
            }
            l10.close();
            return fromJson;
        } catch (Throwable th2) {
            l10.close();
            throw th2;
        }
    }
}
