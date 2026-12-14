package u3;

import A.B;
import z2.InterfaceC5374C;

/* renamed from: u3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4903a implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final int f55380a;

    /* renamed from: b, reason: collision with root package name */
    public final String f55381b;

    public C4903a(int i10, String str) {
        this.f55380a = i10;
        this.f55381b = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Ait(controlCode=");
        sb2.append(this.f55380a);
        sb2.append(",url=");
        return B.q(sb2, this.f55381b, ")");
    }
}
