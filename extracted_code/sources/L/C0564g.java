package L;

import vi.C5066c;

/* renamed from: L.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0564g {

    /* renamed from: a, reason: collision with root package name */
    public final int f9464a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9465b;

    /* renamed from: c, reason: collision with root package name */
    public final C5066c f9466c;

    public C0564g(int i10, int i11, C5066c c5066c) {
        this.f9464a = i10;
        this.f9465b = i11;
        this.f9466c = c5066c;
        if (i10 < 0) {
            H.b.a("startIndex should be >= 0");
        }
        if (i11 > 0) {
            return;
        }
        H.b.a("size should be > 0");
    }
}
