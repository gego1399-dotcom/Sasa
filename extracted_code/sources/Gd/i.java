package gd;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes3.dex */
public final class i implements h, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final List f45292a;

    public i(List list) {
        this.f45292a = list;
    }

    @Override // gd.h
    public final boolean apply(Object obj) {
        int i10 = 0;
        while (true) {
            List list = this.f45292a;
            if (i10 >= list.size()) {
                return true;
            }
            if (!((h) list.get(i10)).apply(obj)) {
                return false;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f45292a.equals(((i) obj).f45292a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45292a.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Predicates.and(");
        boolean z5 = true;
        for (Object obj : this.f45292a) {
            if (!z5) {
                sb2.append(',');
            }
            sb2.append(obj);
            z5 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
