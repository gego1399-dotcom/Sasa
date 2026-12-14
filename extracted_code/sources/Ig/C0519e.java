package Ig;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: Ig.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0519e implements InterfaceC0531q {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f8035a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f8036b;

    public C0519e(ArrayList arrayList, ArrayList arrayList2) {
        this.f8035a = arrayList;
        this.f8036b = arrayList2;
    }

    public static AbstractC0518d b(ArrayList arrayList, Type type, Set set) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC0518d abstractC0518d = (AbstractC0518d) arrayList.get(i10);
            if (S.b(abstractC0518d.f8028a, type) && abstractC0518d.f8029b.equals(set)) {
                return abstractC0518d;
            }
        }
        return null;
    }

    @Override // Ig.InterfaceC0531q
    public final r a(Type type, Set set, M m) {
        AbstractC0518d b7 = b(this.f8035a, type, set);
        AbstractC0518d b8 = b(this.f8036b, type, set);
        r rVar = null;
        if (b7 == null && b8 == null) {
            return null;
        }
        if (b7 == null || b8 == null) {
            try {
                rVar = m.c(this, type, set);
            } catch (IllegalArgumentException e10) {
                StringBuilder v10 = Rh.C.v("No ", b7 == null ? "@ToJson" : "@FromJson", " adapter for ");
                v10.append(Kg.f.k(type, set));
                throw new IllegalArgumentException(v10.toString(), e10);
            }
        }
        r rVar2 = rVar;
        if (b7 != null) {
            b7.a(m, this);
        }
        if (b8 != null) {
            b8.a(m, this);
        }
        return new C0515a(b7, rVar2, m, b8, set, type);
    }
}
