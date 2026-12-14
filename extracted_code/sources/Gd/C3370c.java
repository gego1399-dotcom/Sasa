package gd;

/* renamed from: gd.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3370c extends AbstractC3369b {

    /* renamed from: a, reason: collision with root package name */
    public final char f45289a;

    public C3370c(char c2) {
        this.f45289a = c2;
    }

    @Override // gd.AbstractC3369b
    public final boolean b(char c2) {
        return c2 == this.f45289a;
    }

    public final String toString() {
        return "CharMatcher.is('" + AbstractC3369b.a(this.f45289a) + "')";
    }
}
