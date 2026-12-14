package di;

import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public String f42683a;

    /* renamed from: b, reason: collision with root package name */
    public String f42684b;

    /* renamed from: c, reason: collision with root package name */
    public String f42685c;

    /* renamed from: d, reason: collision with root package name */
    public String f42686d;

    /* renamed from: e, reason: collision with root package name */
    public String f42687e;

    /* renamed from: f, reason: collision with root package name */
    public String f42688f;

    public static k a(ArrayList arrayList) {
        k kVar = new k();
        kVar.f42683a = (String) arrayList.get(0);
        String str = (String) arrayList.get(1);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"email\" is null.");
        }
        kVar.f42684b = str;
        String str2 = (String) arrayList.get(2);
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"id\" is null.");
        }
        kVar.f42685c = str2;
        kVar.f42686d = (String) arrayList.get(3);
        kVar.f42687e = (String) arrayList.get(4);
        kVar.f42688f = (String) arrayList.get(5);
        return kVar;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(this.f42683a);
        arrayList.add(this.f42684b);
        arrayList.add(this.f42685c);
        arrayList.add(this.f42686d);
        arrayList.add(this.f42687e);
        arrayList.add(this.f42688f);
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (Objects.equals(this.f42683a, kVar.f42683a) && this.f42684b.equals(kVar.f42684b) && this.f42685c.equals(kVar.f42685c) && Objects.equals(this.f42686d, kVar.f42686d) && Objects.equals(this.f42687e, kVar.f42687e) && Objects.equals(this.f42688f, kVar.f42688f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f42683a, this.f42684b, this.f42685c, this.f42686d, this.f42687e, this.f42688f);
    }
}
