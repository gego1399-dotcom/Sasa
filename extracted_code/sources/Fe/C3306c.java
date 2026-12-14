package fe;

import de.C2960k;

/* renamed from: fe.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3306c {

    /* renamed from: b, reason: collision with root package name */
    public static final C2960k f44677b = new C2960k(11);

    /* renamed from: c, reason: collision with root package name */
    public static final C2960k f44678c = new C2960k(12);

    /* renamed from: d, reason: collision with root package name */
    public static final ge.d f44679d = new ge.d(Boolean.TRUE);

    /* renamed from: e, reason: collision with root package name */
    public static final ge.d f44680e = new ge.d(Boolean.FALSE);

    /* renamed from: a, reason: collision with root package name */
    public final ge.d f44681a;

    public C3306c() {
        this.f44681a = ge.d.f45320d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3306c) && this.f44681a.equals(((C3306c) obj).f44681a);
    }

    public final int hashCode() {
        return this.f44681a.hashCode();
    }

    public final String toString() {
        return "{PruneForest:" + this.f44681a.toString() + "}";
    }

    public C3306c(ge.d dVar) {
        this.f44681a = dVar;
    }
}
