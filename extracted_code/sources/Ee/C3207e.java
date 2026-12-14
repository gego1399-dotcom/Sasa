package ee;

import A.AbstractC0032a;
import ge.k;

/* renamed from: ee.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3207e {

    /* renamed from: d, reason: collision with root package name */
    public static final C3207e f44072d = new C3207e(1, null, false);

    /* renamed from: e, reason: collision with root package name */
    public static final C3207e f44073e = new C3207e(2, null, false);

    /* renamed from: a, reason: collision with root package name */
    public final int f44074a;

    /* renamed from: b, reason: collision with root package name */
    public final ie.f f44075b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f44076c;

    public C3207e(int i10, ie.f fVar, boolean z5) {
        this.f44074a = i10;
        this.f44075b = fVar;
        this.f44076c = z5;
        k.c(!z5 || i10 == 2);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OperationSource{source=");
        int i10 = this.f44074a;
        sb2.append(i10 != 1 ? i10 != 2 ? "null" : "Server" : "User");
        sb2.append(", queryParams=");
        sb2.append(this.f44075b);
        sb2.append(", tagged=");
        return AbstractC0032a.h(sb2, this.f44076c, '}');
    }
}
