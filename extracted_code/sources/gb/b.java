package gb;

/* loaded from: classes3.dex */
public final class b extends e {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f45281a;

    public b(Integer num) {
        this.f45281a = num;
    }

    @Override // gb.e
    public final Integer a() {
        return this.f45281a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        Integer num = this.f45281a;
        b bVar = (b) ((e) obj);
        return num == null ? bVar.f45281a == null : num.equals(bVar.f45281a);
    }

    public final int hashCode() {
        Integer num = this.f45281a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f45281a + "}";
    }
}
