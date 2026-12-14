package hd;

import java.io.Serializable;

/* renamed from: hd.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3589v extends k0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final O1.b f46350a;

    public C3589v(O1.b bVar) {
        this.f46350a = bVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f46350a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3589v) {
            return this.f46350a.equals(((C3589v) obj).f46350a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f46350a.hashCode();
    }

    public final String toString() {
        return this.f46350a.toString();
    }
}
