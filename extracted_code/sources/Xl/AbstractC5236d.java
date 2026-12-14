package xl;

import Hh.H;
import ci.C1636m;
import kotlin.jvm.internal.Intrinsics;
import nc.C4417u;
import sl.InterfaceC4815a;
import yl.C5360f;
import yl.G;
import zl.AbstractC5440a;

/* renamed from: xl.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5236d {

    /* renamed from: d, reason: collision with root package name */
    public static final C5235c f57785d = new C5235c(new k(false, false, false, false, true, "    ", false, "type", false, true, EnumC5233a.f57780b), AbstractC5440a.f59243a);

    /* renamed from: a, reason: collision with root package name */
    public final k f57786a;

    /* renamed from: b, reason: collision with root package name */
    public final C4417u f57787b;

    /* renamed from: c, reason: collision with root package name */
    public final Oa.b f57788c = new Oa.b(1);

    public AbstractC5236d(k kVar, C4417u c4417u) {
        this.f57786a = kVar;
        this.f57787b = c4417u;
    }

    public final Object a(String string, InterfaceC4815a deserializer) {
        Intrinsics.d(deserializer, "deserializer");
        Intrinsics.d(string, "string");
        yl.E e10 = new yl.E(string);
        Object A9 = new yl.B(this, G.f58587c, e10, deserializer.getDescriptor(), null).A(deserializer);
        e10.p();
        return A9;
    }

    public final String b(Object obj, sl.i serializer) {
        char[] cArr;
        Intrinsics.d(serializer, "serializer");
        H h6 = new H(5);
        C5360f c5360f = C5360f.f58608c;
        synchronized (c5360f) {
            kotlin.collections.m mVar = (kotlin.collections.m) c5360f.f1953b;
            cArr = null;
            char[] cArr2 = (char[]) (mVar.isEmpty() ? null : mVar.removeLast());
            if (cArr2 != null) {
                c5360f.f1952a -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        h6.f6532c = cArr;
        try {
            new yl.C(new C1636m(h6), this, G.f58587c, new yl.C[G.f58592h.f()]).l(obj, serializer);
            return h6.toString();
        } finally {
            h6.d();
        }
    }
}
