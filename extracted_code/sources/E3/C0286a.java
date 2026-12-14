package E3;

import C2.P;
import k3.C;

/* renamed from: E3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0286a implements C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3777a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f3778b;

    /* renamed from: c, reason: collision with root package name */
    public long f3779c;

    /* renamed from: d, reason: collision with root package name */
    public int f3780d;

    public /* synthetic */ C0286a() {
    }

    public String toString() {
        switch (this.f3777a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("AtomSizeTooSmall{type=");
                sb2.append(P.d0(this.f3778b));
                sb2.append(", size=");
                sb2.append(this.f3779c);
                sb2.append(", minHeaderSize=");
                return Rh.C.k(this.f3780d, "}", sb2);
            default:
                return super.toString();
        }
    }

    public C0286a(int i10, int i11, long j10) {
        this.f3778b = i10;
        this.f3779c = j10;
        this.f3780d = i11;
    }
}
