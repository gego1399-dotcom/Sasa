package E6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final Q1.d f3965a;

    /* renamed from: b, reason: collision with root package name */
    public final List f3966b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3967c;

    public C(Class cls, Class cls2, Class cls3, List list, Q1.d dVar) {
        this.f3965a = dVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f3966b = list;
        this.f3967c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final E a(int i10, int i11, C3.h hVar, C6.i iVar, com.bumptech.glide.load.data.g gVar) {
        Q1.d dVar = this.f3965a;
        Object b7 = dVar.b();
        Y6.g.c(b7, "Argument must not be null");
        List list = (List) b7;
        try {
            List list2 = this.f3966b;
            int size = list2.size();
            E e10 = null;
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    e10 = ((k) list2.get(i12)).a(i10, i11, hVar, iVar, gVar);
                } catch (z e11) {
                    list.add(e11);
                }
                if (e10 != null) {
                    break;
                }
            }
            if (e10 != null) {
                return e10;
            }
            throw new z(this.f3967c, new ArrayList(list));
        } finally {
            dVar.a(list);
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f3966b.toArray()) + '}';
    }
}
