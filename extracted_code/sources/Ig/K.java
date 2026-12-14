package Ig;

import java.lang.reflect.Type;

/* loaded from: classes4.dex */
public final class K extends r {
    public final Type n;

    /* renamed from: o, reason: collision with root package name */
    public final String f7987o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f7988p;

    /* renamed from: q, reason: collision with root package name */
    public r f7989q;

    public K(Type type, String str, Object obj) {
        this.n = type;
        this.f7987o = str;
        this.f7988p = obj;
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        r rVar = this.f7989q;
        if (rVar != null) {
            return rVar.fromJson(yVar);
        }
        throw new IllegalStateException("JsonAdapter isn't ready");
    }

    @Override // Ig.r
    public final void toJson(E e10, Object obj) {
        r rVar = this.f7989q;
        if (rVar == null) {
            throw new IllegalStateException("JsonAdapter isn't ready");
        }
        rVar.toJson(e10, obj);
    }

    public final String toString() {
        r rVar = this.f7989q;
        return rVar != null ? rVar.toString() : super.toString();
    }
}
