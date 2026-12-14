package hi;

import java.util.ArrayList;
import java.util.Map;

/* renamed from: hi.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3605e {

    /* renamed from: a, reason: collision with root package name */
    public String f46395a;

    /* renamed from: b, reason: collision with root package name */
    public String f46396b;

    /* renamed from: c, reason: collision with root package name */
    public String f46397c;

    /* renamed from: d, reason: collision with root package name */
    public String f46398d;

    /* renamed from: e, reason: collision with root package name */
    public Map f46399e;

    /* renamed from: f, reason: collision with root package name */
    public Long f46400f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f46401g;

    public static C3605e a(ArrayList arrayList) {
        Long valueOf;
        C3605e c3605e = new C3605e();
        c3605e.f46395a = (String) arrayList.get(0);
        c3605e.f46396b = (String) arrayList.get(1);
        c3605e.f46397c = (String) arrayList.get(2);
        c3605e.f46398d = (String) arrayList.get(3);
        Map map = (Map) arrayList.get(4);
        if (map == null) {
            throw new IllegalStateException("Nonnull field \"httpHeaders\" is null.");
        }
        c3605e.f46399e = map;
        Object obj = arrayList.get(5);
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        c3605e.f46400f = valueOf;
        c3605e.f46401g = (Boolean) arrayList.get(6);
        return c3605e;
    }

    public final String b() {
        return this.f46395a;
    }

    public final Long c() {
        return this.f46400f;
    }

    public final String d() {
        return this.f46398d;
    }

    public final Map e() {
        return this.f46399e;
    }

    public final String f() {
        return this.f46397c;
    }

    public final String g() {
        return this.f46396b;
    }

    public final Boolean h() {
        return this.f46401g;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(this.f46395a);
        arrayList.add(this.f46396b);
        arrayList.add(this.f46397c);
        arrayList.add(this.f46398d);
        arrayList.add(this.f46399e);
        arrayList.add(this.f46400f);
        arrayList.add(this.f46401g);
        return arrayList;
    }
}
