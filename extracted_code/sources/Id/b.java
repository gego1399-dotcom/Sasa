package Id;

import B5.K;
import P4.y;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f7876a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f7877b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f7878c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7879d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7880e;

    /* renamed from: f, reason: collision with root package name */
    public final e f7881f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f7882g;

    public b(String str, Set set, Set set2, int i10, int i11, e eVar, Set set3) {
        this.f7876a = str;
        this.f7877b = Collections.unmodifiableSet(set);
        this.f7878c = Collections.unmodifiableSet(set2);
        this.f7879d = i10;
        this.f7880e = i11;
        this.f7881f = eVar;
        this.f7882g = Collections.unmodifiableSet(set3);
    }

    public static a a(t tVar) {
        return new a(tVar, new t[0]);
    }

    public static a b(Class cls) {
        return new a(cls, new Class[0]);
    }

    public static b c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(t.a(cls));
        for (Class cls2 : clsArr) {
            y.r(cls2, "Null interface");
            hashSet.add(t.a(cls2));
        }
        return new b(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new K(6, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f7877b.toArray()) + ">{" + this.f7879d + ", type=" + this.f7880e + ", deps=" + Arrays.toString(this.f7878c.toArray()) + "}";
    }
}
