package F6;

/* loaded from: classes3.dex */
public final class d implements h {

    /* renamed from: a, reason: collision with root package name */
    public final e f4970a;

    /* renamed from: b, reason: collision with root package name */
    public int f4971b;

    /* renamed from: c, reason: collision with root package name */
    public Class f4972c;

    public d(e eVar) {
        this.f4970a = eVar;
    }

    @Override // F6.h
    public final void a() {
        this.f4970a.F2(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f4971b == dVar.f4971b && this.f4972c == dVar.f4972c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f4971b * 31;
        Class cls = this.f4972c;
        return i10 + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.f4971b + "array=" + this.f4972c + '}';
    }
}
