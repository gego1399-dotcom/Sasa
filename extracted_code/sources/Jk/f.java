package Jk;

import Rh.C;
import h1.AbstractC3533l;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final E6.v f8557c = new E6.v(23);

    /* renamed from: d, reason: collision with root package name */
    public static final int f8558d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f8559e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f8560f;

    /* renamed from: g, reason: collision with root package name */
    public static final int f8561g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f8562h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f8563i;

    /* renamed from: j, reason: collision with root package name */
    public static final int f8564j;

    /* renamed from: k, reason: collision with root package name */
    public static final int f8565k;

    /* renamed from: l, reason: collision with root package name */
    public static final int f8566l;
    public static final f m;
    public static final f n;

    /* renamed from: o, reason: collision with root package name */
    public static final f f8567o;

    /* renamed from: p, reason: collision with root package name */
    public static final f f8568p;

    /* renamed from: q, reason: collision with root package name */
    public static final f f8569q;

    /* renamed from: r, reason: collision with root package name */
    public static final ArrayList f8570r;

    /* renamed from: s, reason: collision with root package name */
    public static final ArrayList f8571s;

    /* renamed from: a, reason: collision with root package name */
    public final List f8572a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8573b;

    static {
        e eVar;
        int i10 = f8558d;
        int i11 = i10 << 1;
        f8559e = i10;
        int i12 = i10 << 2;
        f8560f = i11;
        int i13 = i10 << 3;
        f8561g = i12;
        int i14 = i10 << 4;
        f8562h = i13;
        int i15 = i10 << 5;
        f8563i = i14;
        f8564j = i15;
        f8558d = i10 << 7;
        int i16 = (i10 << 6) - 1;
        f8565k = i16;
        int i17 = i10 | i11 | i12;
        f8566l = i17;
        m = new f(i16);
        n = new f(i14 | i15);
        new f(i10);
        new f(i11);
        new f(i12);
        f8567o = new f(i17);
        new f(i13);
        f8568p = new f(i14);
        f8569q = new f(i15);
        new f(i11 | i14 | i15);
        Field[] fields = f.class.getFields();
        Intrinsics.c(fields, "T::class.java.fields");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            e eVar2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            f fVar = obj instanceof f ? (f) obj : null;
            if (fVar != null) {
                int i18 = fVar.f8573b;
                String name = field2.getName();
                Intrinsics.c(name, "field.name");
                eVar2 = new e(i18, name);
            }
            if (eVar2 != null) {
                arrayList2.add(eVar2);
            }
        }
        f8570r = arrayList2;
        Field[] fields2 = f.class.getFields();
        Intrinsics.c(fields2, "T::class.java.fields");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (Intrinsics.areEqual(((Field) next).getType(), Integer.TYPE)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            Field field4 = (Field) it3.next();
            Object obj2 = field4.get(null);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Int");
            int intValue = ((Integer) obj2).intValue();
            if (intValue == ((-intValue) & intValue)) {
                String name2 = field4.getName();
                Intrinsics.c(name2, "field.name");
                eVar = new e(intValue, name2);
            } else {
                eVar = null;
            }
            if (eVar != null) {
                arrayList5.add(eVar);
            }
        }
        f8571s = arrayList5;
    }

    public f(int i10, List excludes) {
        Intrinsics.d(excludes, "excludes");
        this.f8572a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((d) it.next()).a();
        }
        this.f8573b = i10;
    }

    public final boolean a(int i10) {
        return (i10 & this.f8573b) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(f.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f8572a, fVar.f8572a) && this.f8573b == fVar.f8573b;
    }

    public final int hashCode() {
        return (this.f8572a.hashCode() * 31) + this.f8573b;
    }

    public final String toString() {
        Object obj;
        Iterator it = f8570r.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((e) obj).f8555a == this.f8573b) {
                break;
            }
        }
        e eVar = (e) obj;
        String str = eVar != null ? eVar.f8556b : null;
        if (str == null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = f8571s.iterator();
            while (it2.hasNext()) {
                e eVar2 = (e) it2.next();
                String str2 = a(eVar2.f8555a) ? eVar2.f8556b : null;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            str = CollectionsKt.T(arrayList, " | ", null, null, null, 62);
        }
        return AbstractC3533l.k(C.v("DescriptorKindFilter(", str, ", "), this.f8572a, ')');
    }

    public /* synthetic */ f(int i10) {
        this(i10, CollectionsKt.emptyList());
    }
}
