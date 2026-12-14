package ie;

import de.C2957h;
import java.util.HashMap;
import le.k;
import le.m;
import le.s;
import le.t;
import le.w;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final C2957h f47157a;

    /* renamed from: b, reason: collision with root package name */
    public final f f47158b;

    public g(C2957h c2957h, f fVar) {
        this.f47157a = c2957h;
        this.f47158b = fVar;
    }

    public static g a(C2957h c2957h) {
        return new g(c2957h, f.f47148i);
    }

    public static g b(C2957h c2957h, HashMap hashMap) {
        k sVar;
        f fVar = new f();
        fVar.f47149a = (Integer) hashMap.get("l");
        if (hashMap.containsKey("sp")) {
            fVar.f47151c = f.i(kotlin.jvm.internal.k.f(hashMap.get("sp"), le.j.f51404e));
            String str = (String) hashMap.get("sn");
            if (str != null) {
                fVar.f47152d = le.c.b(str);
            }
        }
        if (hashMap.containsKey("ep")) {
            fVar.f47153e = f.i(kotlin.jvm.internal.k.f(hashMap.get("ep"), le.j.f51404e));
            String str2 = (String) hashMap.get("en");
            if (str2 != null) {
                fVar.f47154f = le.c.b(str2);
            }
        }
        String str3 = (String) hashMap.get("vf");
        if (str3 != null) {
            fVar.f47150b = str3.equals("l") ? 1 : 2;
        }
        String str4 = (String) hashMap.get("i");
        if (str4 != null) {
            if (str4.equals(".value")) {
                sVar = w.f51424a;
            } else if (str4.equals(".key")) {
                sVar = m.f51409a;
            } else {
                if (str4.equals(".priority")) {
                    throw new IllegalStateException("queryDefinition shouldn't ever be .priority since it's the default");
                }
                sVar = new s(new C2957h(str4));
            }
            fVar.f47155g = sVar;
        }
        return new g(c2957h, fVar);
    }

    public final boolean c() {
        f fVar = this.f47158b;
        return fVar.h() && fVar.f47155g.equals(t.f51419a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f47157a.equals(gVar.f47157a) && this.f47158b.equals(gVar.f47158b);
    }

    public final int hashCode() {
        return this.f47158b.hashCode() + (this.f47157a.hashCode() * 31);
    }

    public final String toString() {
        return this.f47157a + ":" + this.f47158b;
    }
}
