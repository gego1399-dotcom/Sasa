package oj;

import A.B;
import Gl.A;
import Gl.InterfaceC0407d;
import com.adjust.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import q1.z;
import vj.AbstractC5069a;

/* loaded from: classes4.dex */
public final class g extends AbstractC4531b {

    /* renamed from: q, reason: collision with root package name */
    public static final Logger f53581q;

    /* renamed from: r, reason: collision with root package name */
    public static final boolean f53582r;

    static {
        Logger logger = Logger.getLogger(g.class.getName());
        f53581q = logger;
        f53582r = logger.isLoggable(Level.FINE);
    }

    public final C4535f k(Km.f fVar) {
        if (fVar == null) {
            fVar = new Km.f(15);
        }
        HashMap hashMap = this.f53182d;
        if (hashMap == null) {
            hashMap = new HashMap();
        }
        String str = this.f53183e ? Constants.SCHEME : "http";
        if (this.f53184f) {
            hashMap.put(this.f53188j, AbstractC5069a.b());
        }
        String c2 = z.c(hashMap);
        int i10 = this.f53185g;
        String f6 = (i10 <= 0 || ((!Constants.SCHEME.equals(str) || i10 == 443) && (!"http".equals(str) || i10 == 80))) ? "" : j0.f.f(i10, ":");
        if (c2.length() > 0) {
            c2 = "?".concat(c2);
        }
        String str2 = this.f53187i;
        boolean contains = str2.contains(":");
        StringBuilder o3 = j0.f.o(str, "://");
        if (contains) {
            str2 = B.m("[", str2, "]");
        }
        o3.append(str2);
        o3.append(f6);
        fVar.f9360b = B.q(o3, this.f53186h, c2);
        fVar.f9363e = this.m;
        fVar.f9364f = this.n;
        C4535f c4535f = new C4535f(1);
        String str3 = (String) fVar.f9361c;
        if (str3 == null) {
            str3 = "GET";
        }
        c4535f.f53575b = str3;
        c4535f.f53576c = (String) fVar.f9360b;
        c4535f.f53577d = (String) fVar.f9362d;
        InterfaceC0407d interfaceC0407d = (InterfaceC0407d) fVar.f9363e;
        if (interfaceC0407d == null) {
            interfaceC0407d = new A();
        }
        c4535f.f53578e = interfaceC0407d;
        c4535f.f53579f = (Map) fVar.f9364f;
        c4535f.c("requestHeaders", new C4533d(this, 1));
        c4535f.c("responseHeaders", new C4533d(this, 0));
        return c4535f;
    }
}
