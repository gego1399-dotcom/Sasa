package di;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public List f42673a;

    /* renamed from: b, reason: collision with root package name */
    public j f42674b;

    /* renamed from: c, reason: collision with root package name */
    public String f42675c;

    /* renamed from: d, reason: collision with root package name */
    public String f42676d;

    /* renamed from: e, reason: collision with root package name */
    public String f42677e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f42678f;

    /* renamed from: g, reason: collision with root package name */
    public String f42679g;

    public static g a(ArrayList arrayList) {
        g gVar = new g();
        List list = (List) arrayList.get(0);
        if (list == null) {
            throw new IllegalStateException("Nonnull field \"scopes\" is null.");
        }
        gVar.f42673a = list;
        j jVar = (j) arrayList.get(1);
        if (jVar == null) {
            throw new IllegalStateException("Nonnull field \"signInType\" is null.");
        }
        gVar.f42674b = jVar;
        gVar.f42675c = (String) arrayList.get(2);
        gVar.f42676d = (String) arrayList.get(3);
        gVar.f42677e = (String) arrayList.get(4);
        Boolean bool = (Boolean) arrayList.get(5);
        if (bool == null) {
            throw new IllegalStateException("Nonnull field \"forceCodeForRefreshToken\" is null.");
        }
        gVar.f42678f = bool;
        gVar.f42679g = (String) arrayList.get(6);
        return gVar;
    }

    public final String b() {
        return this.f42676d;
    }

    public final String c() {
        return this.f42679g;
    }

    public final Boolean d() {
        return this.f42678f;
    }

    public final String e() {
        return this.f42675c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f42673a.equals(gVar.f42673a) && this.f42674b.equals(gVar.f42674b) && Objects.equals(this.f42675c, gVar.f42675c) && Objects.equals(this.f42676d, gVar.f42676d) && Objects.equals(this.f42677e, gVar.f42677e) && this.f42678f.equals(gVar.f42678f) && Objects.equals(this.f42679g, gVar.f42679g)) {
                return true;
            }
        }
        return false;
    }

    public final List f() {
        return this.f42673a;
    }

    public final String g() {
        return this.f42677e;
    }

    public final j h() {
        return this.f42674b;
    }

    public final int hashCode() {
        return Objects.hash(this.f42673a, this.f42674b, this.f42675c, this.f42676d, this.f42677e, this.f42678f, this.f42679g);
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(this.f42673a);
        arrayList.add(this.f42674b);
        arrayList.add(this.f42675c);
        arrayList.add(this.f42676d);
        arrayList.add(this.f42677e);
        arrayList.add(this.f42678f);
        arrayList.add(this.f42679g);
        return arrayList;
    }
}
