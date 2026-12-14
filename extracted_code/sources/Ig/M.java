package Ig;

import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes4.dex */
public final class M {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f7994d;

    /* renamed from: a, reason: collision with root package name */
    public final List f7995a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreadLocal f7996b = new ThreadLocal();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f7997c = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList(5);
        f7994d = arrayList;
        arrayList.add(S.f8008a);
        arrayList.add(C0527m.f8054p);
        arrayList.add(C0521g.f8039r);
        arrayList.add(C0521g.f8038q);
        arrayList.add(N.n);
        arrayList.add(C0526l.f8051q);
    }

    public M(J j10) {
        ArrayList arrayList = j10.f7985a;
        int size = arrayList.size();
        ArrayList arrayList2 = f7994d;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        this.f7995a = Collections.unmodifiableList(arrayList3);
    }

    public final r a(Class cls) {
        return b(cls, Kg.f.f9236a, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4, types: [Ig.r] */
    public final r b(Type type, Set set, String str) {
        K k10;
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type h6 = Kg.f.h(Kg.f.a(type));
        Object asList = set.isEmpty() ? h6 : Arrays.asList(h6, set);
        synchronized (this.f7997c) {
            try {
                r rVar = (r) this.f7997c.get(asList);
                if (rVar != null) {
                    return rVar;
                }
                L l10 = (L) this.f7996b.get();
                if (l10 == null) {
                    l10 = new L(this);
                    this.f7996b.set(l10);
                }
                ArrayDeque arrayDeque = l10.f7991b;
                ArrayList arrayList = l10.f7990a;
                int size = arrayList.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        K k11 = new K(h6, str, asList);
                        arrayList.add(k11);
                        arrayDeque.add(k11);
                        k10 = null;
                        break;
                    }
                    k10 = (K) arrayList.get(i10);
                    if (k10.f7988p.equals(asList)) {
                        arrayDeque.add(k10);
                        ?? r12 = k10.f7989q;
                        if (r12 != 0) {
                            k10 = r12;
                        }
                    } else {
                        i10++;
                    }
                }
                try {
                    if (k10 != null) {
                        return k10;
                    }
                    try {
                        int size2 = this.f7995a.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            r a2 = ((InterfaceC0531q) this.f7995a.get(i11)).a(h6, set, this);
                            if (a2 != null) {
                                ((K) l10.f7991b.getLast()).f7989q = a2;
                                l10.b(true);
                                return a2;
                            }
                        }
                        throw new IllegalArgumentException("No JsonAdapter for " + Kg.f.k(h6, set));
                    } catch (IllegalArgumentException e10) {
                        throw l10.a(e10);
                    }
                } finally {
                    l10.b(false);
                }
            } finally {
            }
        }
    }

    public final r c(C0519e c0519e, Type type, Set set) {
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type h6 = Kg.f.h(Kg.f.a(type));
        List list = this.f7995a;
        int indexOf = list.indexOf(c0519e);
        if (indexOf == -1) {
            throw new IllegalArgumentException("Unable to skip past unknown factory " + c0519e);
        }
        int size = list.size();
        for (int i10 = indexOf + 1; i10 < size; i10++) {
            r a2 = ((InterfaceC0531q) list.get(i10)).a(h6, set, this);
            if (a2 != null) {
                return a2;
            }
        }
        throw new IllegalArgumentException("No next JsonAdapter for " + Kg.f.k(h6, set));
    }
}
