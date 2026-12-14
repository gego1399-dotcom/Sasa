package h1;

/* renamed from: h1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3522a implements x {

    /* renamed from: a, reason: collision with root package name */
    public final int f46029a;

    public C3522a(int i10) {
        this.f46029a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3522a) && this.f46029a == ((C3522a) obj).f46029a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46029a);
    }

    public final String toString() {
        return j0.f.j(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f46029a, ')');
    }
}
