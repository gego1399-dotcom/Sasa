package ie;

import g0.AbstractC3328c;
import java.util.HashMap;
import le.k;
import le.o;
import le.r;
import le.t;
import le.v;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: i, reason: collision with root package name */
    public static final f f47148i = new f();

    /* renamed from: a, reason: collision with root package name */
    public Integer f47149a;

    /* renamed from: b, reason: collision with root package name */
    public int f47150b;

    /* renamed from: c, reason: collision with root package name */
    public r f47151c = null;

    /* renamed from: d, reason: collision with root package name */
    public le.c f47152d = null;

    /* renamed from: e, reason: collision with root package name */
    public r f47153e = null;

    /* renamed from: f, reason: collision with root package name */
    public le.c f47154f = null;

    /* renamed from: g, reason: collision with root package name */
    public k f47155g = t.f51419a;

    /* renamed from: h, reason: collision with root package name */
    public String f47156h = null;

    public static r i(r rVar) {
        if ((rVar instanceof v) || (rVar instanceof le.a) || (rVar instanceof le.i) || (rVar instanceof le.j)) {
            return rVar;
        }
        if (rVar instanceof o) {
            return new le.i(Double.valueOf(Long.valueOf(((o) rVar).f51412c).doubleValue()), le.j.f51404e);
        }
        throw new IllegalStateException("Unexpected value passed to normalizeValue: " + rVar.getValue());
    }

    public final f a() {
        f fVar = new f();
        fVar.f47149a = this.f47149a;
        fVar.f47151c = this.f47151c;
        fVar.f47152d = this.f47152d;
        fVar.f47153e = this.f47153e;
        fVar.f47154f = this.f47154f;
        fVar.f47150b = this.f47150b;
        fVar.f47155g = this.f47155g;
        return fVar;
    }

    public final HashMap b() {
        HashMap hashMap = new HashMap();
        if (e()) {
            hashMap.put("sp", this.f47151c.getValue());
            le.c cVar = this.f47152d;
            if (cVar != null) {
                hashMap.put("sn", cVar.f51393a);
            }
        }
        if (c()) {
            hashMap.put("ep", this.f47153e.getValue());
            le.c cVar2 = this.f47154f;
            if (cVar2 != null) {
                hashMap.put("en", cVar2.f51393a);
            }
        }
        Integer num = this.f47149a;
        if (num != null) {
            hashMap.put("l", num);
            int i10 = this.f47150b;
            if (i10 == 0) {
                i10 = e() ? 1 : 2;
            }
            int d7 = AbstractC3328c.d(i10);
            if (d7 == 0) {
                hashMap.put("vf", "l");
            } else if (d7 == 1) {
                hashMap.put("vf", "r");
            }
        }
        if (!this.f47155g.equals(t.f51419a)) {
            hashMap.put("i", this.f47155g.a());
        }
        return hashMap;
    }

    public final boolean c() {
        return this.f47153e != null;
    }

    public final boolean d() {
        return this.f47149a != null;
    }

    public final boolean e() {
        return this.f47151c != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        Integer num = this.f47149a;
        if (num == null ? fVar.f47149a != null : !num.equals(fVar.f47149a)) {
            return false;
        }
        k kVar = this.f47155g;
        if (kVar == null ? fVar.f47155g != null : !kVar.equals(fVar.f47155g)) {
            return false;
        }
        le.c cVar = this.f47154f;
        if (cVar == null ? fVar.f47154f != null : !cVar.equals(fVar.f47154f)) {
            return false;
        }
        r rVar = this.f47153e;
        if (rVar == null ? fVar.f47153e != null : !rVar.equals(fVar.f47153e)) {
            return false;
        }
        le.c cVar2 = this.f47152d;
        if (cVar2 == null ? fVar.f47152d != null : !cVar2.equals(fVar.f47152d)) {
            return false;
        }
        r rVar2 = this.f47151c;
        if (rVar2 == null ? fVar.f47151c == null : rVar2.equals(fVar.f47151c)) {
            return g() == fVar.g();
        }
        return false;
    }

    public final boolean f() {
        if (e() && c() && d()) {
            return d() && this.f47150b != 0;
        }
        return true;
    }

    public final boolean g() {
        int i10 = this.f47150b;
        return i10 != 0 ? i10 == 1 : e();
    }

    public final boolean h() {
        return (e() || c() || d()) ? false : true;
    }

    public final int hashCode() {
        Integer num = this.f47149a;
        int intValue = (((num != null ? num.intValue() : 0) * 31) + (g() ? 1231 : 1237)) * 31;
        r rVar = this.f47151c;
        int hashCode = (intValue + (rVar != null ? rVar.hashCode() : 0)) * 31;
        le.c cVar = this.f47152d;
        int hashCode2 = (hashCode + (cVar != null ? cVar.f51393a.hashCode() : 0)) * 31;
        r rVar2 = this.f47153e;
        int hashCode3 = (hashCode2 + (rVar2 != null ? rVar2.hashCode() : 0)) * 31;
        le.c cVar2 = this.f47154f;
        int hashCode4 = (hashCode3 + (cVar2 != null ? cVar2.f51393a.hashCode() : 0)) * 31;
        k kVar = this.f47155g;
        return hashCode4 + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        return b().toString();
    }
}
