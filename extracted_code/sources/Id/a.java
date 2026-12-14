package Id;

import P4.y;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f7869a;

    /* renamed from: b, reason: collision with root package name */
    public int f7870b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7871c;

    /* renamed from: d, reason: collision with root package name */
    public final Serializable f7872d;

    /* renamed from: e, reason: collision with root package name */
    public final Serializable f7873e;

    /* renamed from: f, reason: collision with root package name */
    public final Serializable f7874f;

    /* renamed from: g, reason: collision with root package name */
    public Object f7875g;

    public a(Class cls, Class[] clsArr) {
        this.f7871c = null;
        HashSet hashSet = new HashSet();
        this.f7872d = hashSet;
        this.f7873e = new HashSet();
        this.f7869a = 0;
        this.f7870b = 0;
        this.f7874f = new HashSet();
        hashSet.add(t.a(cls));
        for (Class cls2 : clsArr) {
            y.r(cls2, "Null interface");
            ((HashSet) this.f7872d).add(t.a(cls2));
        }
    }

    public void a(j jVar) {
        if (((HashSet) this.f7872d).contains(jVar.f7899a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.f7873e).add(jVar);
    }

    public b b() {
        if (((e) this.f7875g) != null) {
            return new b((String) this.f7871c, new HashSet((HashSet) this.f7872d), new HashSet((HashSet) this.f7873e), this.f7869a, this.f7870b, (e) this.f7875g, (HashSet) this.f7874f);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    public void c(int i10) {
        if (!(this.f7869a == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        this.f7869a = i10;
    }

    public a(t tVar, t[] tVarArr) {
        this.f7871c = null;
        HashSet hashSet = new HashSet();
        this.f7872d = hashSet;
        this.f7873e = new HashSet();
        this.f7869a = 0;
        this.f7870b = 0;
        this.f7874f = new HashSet();
        hashSet.add(tVar);
        for (t tVar2 : tVarArr) {
            y.r(tVar2, "Null interface");
        }
        Collections.addAll((HashSet) this.f7872d, tVarArr);
    }

    public a(Integer num, int i10, Boolean bool, Integer num2, int i11, Integer num3, Boolean bool2) {
        this.f7871c = num;
        this.f7869a = i10;
        this.f7872d = bool;
        this.f7873e = num2;
        this.f7870b = i11;
        this.f7874f = num3;
        this.f7875g = bool2;
    }
}
