package Il;

import Gl.H;
import Gl.I;

/* loaded from: classes.dex */
public final class a {
    public static final I a(I i10) {
        if ((i10 != null ? i10.f5858g : null) == null) {
            return i10;
        }
        H c2 = i10.c();
        c2.f5846g = null;
        return c2.a();
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
