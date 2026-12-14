package le;

import A.B;

/* loaded from: classes3.dex */
public final class b extends c {

    /* renamed from: f, reason: collision with root package name */
    public final int f51388f;

    public b(String str, int i10) {
        super(str);
        this.f51388f = i10;
    }

    @Override // le.c
    public final int c() {
        return this.f51388f;
    }

    @Override // le.c, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((c) obj);
    }

    @Override // le.c
    public final String toString() {
        return B.q(new StringBuilder("IntegerChildName(\""), this.f51393a, "\")");
    }
}
