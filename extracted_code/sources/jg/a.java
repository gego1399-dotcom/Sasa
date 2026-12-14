package Jg;

import Ig.InterfaceC0531q;
import Ig.M;
import Ig.Q;
import Ig.S;
import Ig.r;
import Kg.f;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes4.dex */
public final class a implements InterfaceC0531q {

    /* renamed from: a, reason: collision with root package name */
    public final Class f8490a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8491b;

    /* renamed from: c, reason: collision with root package name */
    public final List f8492c;

    /* renamed from: d, reason: collision with root package name */
    public final List f8493d;

    public a(Class cls, String str, List list, List list2) {
        this.f8490a = cls;
        this.f8491b = str;
        this.f8492c = list;
        this.f8493d = list2;
    }

    @Override // Ig.InterfaceC0531q
    public final r a(Type type, Set set, M m) {
        if (S.d(type) != this.f8490a || !set.isEmpty()) {
            return null;
        }
        List list = this.f8493d;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(m.b((Type) list.get(i10), f.f9236a, null));
        }
        return new Q(this.f8491b, this.f8492c, list, arrayList).nullSafe();
    }

    public final a b(String str, Class cls) {
        if (str == null) {
            throw new NullPointerException("label == null");
        }
        List list = this.f8492c;
        if (list.contains(str)) {
            throw new IllegalArgumentException("Labels must be unique.");
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(str);
        ArrayList arrayList2 = new ArrayList(this.f8493d);
        arrayList2.add(cls);
        return new a(this.f8490a, this.f8491b, arrayList, arrayList2);
    }
}
