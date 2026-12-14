package dl;

import kl.C4061e;

/* loaded from: classes.dex */
public abstract class L {

    /* renamed from: a, reason: collision with root package name */
    public static final O f42954a;

    static {
        String str;
        O o3;
        int i10 = il.u.f47255a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            C4061e c4061e = W.f42970a;
            el.c cVar = il.o.f47249a;
            el.c cVar2 = cVar.f44245e;
            o3 = cVar;
            if (cVar == null) {
                o3 = K.f42951i;
            }
        } else {
            o3 = K.f42951i;
        }
        f42954a = o3;
    }
}
