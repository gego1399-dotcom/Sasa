package ve;

/* renamed from: ve.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5056a implements e {

    /* renamed from: b, reason: collision with root package name */
    public final int f56821b;

    public C5056a(int i10) {
        this.f56821b = i10;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return e.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        if (this.f56821b != ((C5056a) ((e) obj)).f56821b) {
            return false;
        }
        Object obj2 = EnumC5059d.f56823a;
        return obj2.equals(obj2);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.f56821b) + (EnumC5059d.f56823a.hashCode() ^ 2041407134);
    }

    @Override // ve.e
    public final EnumC5059d intEncoding() {
        return EnumC5059d.f56823a;
    }

    @Override // ve.e
    public final int tag() {
        return this.f56821b;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f56821b + "intEncoding=" + EnumC5059d.f56823a + ')';
    }
}
