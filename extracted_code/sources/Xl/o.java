package xl;

import wl.AbstractC5155i0;
import wl.C5137J;
import wl.y0;
import yl.AbstractC5355a;

/* loaded from: classes4.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final C5137J f57813a = AbstractC5155i0.a("kotlinx.serialization.json.JsonUnquotedLiteral", y0.f57262a);

    public static final String a(AbstractC5231E abstractC5231E) {
        if (abstractC5231E instanceof x) {
            return null;
        }
        return abstractC5231E.f();
    }

    public static final AbstractC5231E b(n nVar) {
        AbstractC5231E abstractC5231E = nVar instanceof AbstractC5231E ? (AbstractC5231E) nVar : null;
        if (abstractC5231E != null) {
            return abstractC5231E;
        }
        throw new IllegalArgumentException("Element " + kotlin.jvm.internal.w.f50902a.b(nVar.getClass()) + " is not a JsonPrimitive");
    }

    public static final long c(AbstractC5231E abstractC5231E) {
        yl.E e10 = new yl.E(abstractC5231E.f());
        long i10 = e10.i();
        if (e10.f() == 10) {
            return i10;
        }
        int i11 = e10.f58595a;
        int i12 = i11 - 1;
        String str = e10.f58584e;
        AbstractC5355a.r(e10, A.B.m("Expected input to contain a single valid number, but got '", (i11 == str.length() || i12 < 0) ? "EOF" : String.valueOf(str.charAt(i12)), "' after it"), i12, null, 4);
        throw null;
    }
}
