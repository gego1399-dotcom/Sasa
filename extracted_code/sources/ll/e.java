package Ll;

import Gl.C0405b;
import Gl.C0415l;
import Gl.I;
import Gl.r;
import Gl.t;
import Ol.l;
import Vl.C1022m;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* loaded from: classes.dex */
public abstract class e {
    static {
        C1022m c1022m = C1022m.f17163d;
        C5200d.f("\"\\");
        C5200d.f("\t ,=");
    }

    public static final boolean a(I i10) {
        if (Intrinsics.areEqual(i10.f5852a.f5830b, "HEAD")) {
            return false;
        }
        int i11 = i10.f5855d;
        return (((i11 >= 100 && i11 < 200) || i11 == 204 || i11 == 304) && Hl.b.k(i10) == -1 && !"chunked".equalsIgnoreCase(I.a(i10, "Transfer-Encoding"))) ? false : true;
    }

    public static final void b(C0405b c0405b, t url, r headers) {
        Intrinsics.d(c0405b, "<this>");
        Intrinsics.d(url, "url");
        Intrinsics.d(headers, "headers");
        if (c0405b == C0405b.f5894b) {
            return;
        }
        Pattern pattern = C0415l.f5945j;
        l.V(url, headers).isEmpty();
    }
}
