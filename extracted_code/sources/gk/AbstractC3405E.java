package gk;

import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4671d;
import zk.C5432c;

/* renamed from: gk.E, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3405E implements InterfaceC4671d {
    @Override // qk.InterfaceC4669b
    public C3411f a(C5432c fqName) {
        Object obj;
        Intrinsics.d(fqName, "fqName");
        Iterator it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(AbstractC3410e.a(A2.k.A(A2.k.r(((C3411f) obj).f45499a))).b(), fqName)) {
                break;
            }
        }
        return (C3411f) obj;
    }

    public abstract Type b();

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC3405E) && Intrinsics.areEqual(b(), ((AbstractC3405E) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
