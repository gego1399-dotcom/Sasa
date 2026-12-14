package gb;

/* renamed from: gb.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3365a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f45278a;

    /* renamed from: b, reason: collision with root package name */
    public final d f45279b;

    /* renamed from: c, reason: collision with root package name */
    public final e f45280c;

    public C3365a(Object obj, d dVar, b bVar) {
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f45278a = obj;
        this.f45279b = dVar;
        this.f45280c = bVar;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3365a) {
            C3365a c3365a = (C3365a) obj;
            e eVar2 = c3365a.f45280c;
            if (this.f45278a.equals(c3365a.f45278a) && this.f45279b.equals(c3365a.f45279b) && ((eVar = this.f45280c) != null ? eVar.equals(eVar2) : eVar2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((1000003 * 1000003) ^ this.f45278a.hashCode()) * 1000003) ^ this.f45279b.hashCode()) * 1000003;
        e eVar = this.f45280c;
        return (hashCode ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f45278a + ", priority=" + this.f45279b + ", productData=" + this.f45280c + ", eventContext=null}";
    }
}
