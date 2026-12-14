package Z9;

import A.B;
import W9.n;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final n f19199a;

    /* renamed from: b, reason: collision with root package name */
    public final BorderRadius f19200b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19201c;

    /* renamed from: d, reason: collision with root package name */
    public final long f19202d;

    /* renamed from: e, reason: collision with root package name */
    public final long f19203e;

    /* renamed from: f, reason: collision with root package name */
    public final long f19204f;

    static {
        int i10 = BorderRadius.$stable;
    }

    public e(BorderRadius borderRadius, long j10, long j11, long j12, long j13, int i10) {
        n nVar = n.f17842b;
        borderRadius = (i10 & 2) != 0 ? new BorderRadius(4) : borderRadius;
        j10 = (i10 & 4) != 0 ? DefaultColors.ACTION : j10;
        j11 = (i10 & 8) != 0 ? DefaultColors.FORM_BORDER : j11;
        j12 = (i10 & 16) != 0 ? DefaultColors.DISABLED : j12;
        j13 = (i10 & 32) != 0 ? DefaultColors.ERROR : j13;
        this.f19199a = nVar;
        this.f19200b = borderRadius;
        this.f19201c = j10;
        this.f19202d = j11;
        this.f19203e = j12;
        this.f19204f = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f19199a == eVar.f19199a && Intrinsics.areEqual(this.f19200b, eVar.f19200b) && this.f19201c == eVar.f19201c && this.f19202d == eVar.f19202d && this.f19203e == eVar.f19203e && this.f19204f == eVar.f19204f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19204f) + B.f(B.f(B.f((this.f19200b.hashCode() + (this.f19199a.hashCode() * 31)) * 31, 31, this.f19201c), 31, this.f19202d), 31, this.f19203e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InputFieldBorderStyle(shape=");
        sb2.append(this.f19199a);
        sb2.append(", borderRadius=");
        sb2.append(this.f19200b);
        sb2.append(", focusedBorderColor=");
        sb2.append(this.f19201c);
        B.y(sb2, ", unfocusedBorderColor=", this.f19202d, ", disabledBorderColor=");
        sb2.append(this.f19203e);
        sb2.append(", errorBorderColor=");
        sb2.append(this.f19204f);
        sb2.append(")");
        return sb2.toString();
    }
}
