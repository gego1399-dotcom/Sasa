package gd;

/* renamed from: gd.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3368a extends g {

    /* renamed from: a, reason: collision with root package name */
    public static final C3368a f45288a = new C3368a();

    private Object readResolve() {
        return f45288a;
    }

    @Override // gd.g
    public final Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // gd.g
    public final boolean b() {
        return false;
    }

    @Override // gd.g
    public final Object c() {
        return null;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
