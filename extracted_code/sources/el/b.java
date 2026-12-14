package El;

import A.B;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f4313a;

    /* renamed from: b, reason: collision with root package name */
    public String f4314b;

    public final void a(a aVar) {
        this.f4313a.add(aVar);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MpqrObject{attributes=");
        sb2.append(this.f4313a);
        sb2.append(", qrString='");
        return B.q(sb2, this.f4314b, "'}");
    }
}
