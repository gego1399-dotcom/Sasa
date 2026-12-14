package Yd;

import Ig.J;
import R1.RunnableC0756f0;
import com.adjust.sdk.Constants;
import com.google.android.gms.tasks.Task;
import de.C2951b;
import de.C2957h;
import de.p;
import he.AbstractC3595b;
import j$.net.URLEncoder;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import le.r;
import md.K;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class f extends A6.c {
    public final String X() {
        C2957h c2957h = (C2957h) this.f656c;
        if (c2957h.isEmpty()) {
            return null;
        }
        return c2957h.w().f51393a;
    }

    public final Ve.a Y() {
        C2957h c2957h = (C2957h) this.f656c;
        ge.l.f(c2957h);
        p pVar = (p) this.f655b;
        Ve.a aVar = new Ve.a(5, false);
        aVar.f17033b = pVar;
        aVar.f17034c = c2957h;
        return aVar;
    }

    public final void Z(ai.l lVar) {
        ge.l.f((C2957h) this.f656c);
        ((p) this.f655b).q(new K(15, this, lVar, false));
    }

    public final Task a0(Serializable serializable) {
        C2957h c2957h = (C2957h) this.f656c;
        r J10 = AbstractC5192a.J(c2957h, serializable);
        ge.l.f(c2957h);
        ge.e h6 = ge.k.h();
        ((p) this.f655b).q(new e(this, J10, h6, 1));
        return (Task) h6.f45323a;
    }

    public final Task b0(Object obj) {
        return d0(obj, AbstractC5192a.J((C2957h) this.f656c, null));
    }

    public final Task c0(Object obj, Serializable serializable) {
        return d0(obj, AbstractC5192a.J((C2957h) this.f656c, serializable));
    }

    public final Task d0(Object obj, r rVar) {
        C2957h c2957h = (C2957h) this.f656c;
        ge.l.f(c2957h);
        new J(c2957h).i(obj);
        Object a2 = AbstractC3595b.a(obj);
        ge.l.e(a2);
        r f6 = kotlin.jvm.internal.k.f(a2, rVar);
        ge.e h6 = ge.k.h();
        ((p) this.f655b).q(new e(this, f6, h6, 0));
        return (Task) h6.f45323a;
    }

    public final Task e0(Map map) {
        if (map == null) {
            throw new NullPointerException("Can't pass null for argument 'update' in updateChildren()");
        }
        Object a2 = AbstractC3595b.a(map);
        ge.k.c(a2 instanceof Map);
        Map map2 = (Map) a2;
        C2951b w6 = C2951b.w(ge.l.a((C2957h) this.f656c, map2));
        ge.e h6 = ge.k.h();
        ((p) this.f655b).q(new RunnableC0756f0(this, w6, h6, map2, 1, false));
        return (Task) h6.f45323a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f) && toString().equals(obj.toString());
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        p pVar = (p) this.f655b;
        C2957h y6 = ((C2957h) this.f656c).y();
        f fVar = y6 != null ? new f(pVar, y6) : null;
        if (fVar == null) {
            return pVar.f42427a.toString();
        }
        try {
            return fVar.toString() + "/" + URLEncoder.encode(X(), Constants.ENCODING).replace("+", "%20");
        } catch (UnsupportedEncodingException e10) {
            throw new d("Failed to URLEncode key: " + X(), e10);
        }
    }
}
