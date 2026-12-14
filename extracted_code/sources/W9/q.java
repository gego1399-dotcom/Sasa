package W9;

import A.B;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: f, reason: collision with root package name */
    public static final int f17850f = FontFamily.$stable;

    /* renamed from: a, reason: collision with root package name */
    public final Z9.g f17851a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17852b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17853c;

    /* renamed from: d, reason: collision with root package name */
    public final long f17854d;

    /* renamed from: e, reason: collision with root package name */
    public final long f17855e;

    public q(Z9.g gVar, long j10, long j11, long j12, long j13) {
        this.f17851a = gVar;
        this.f17852b = j10;
        this.f17853c = j11;
        this.f17854d = j12;
        this.f17855e = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(this.f17851a, qVar.f17851a) && this.f17852b == qVar.f17852b && this.f17853c == qVar.f17853c && this.f17854d == qVar.f17854d && this.f17855e == qVar.f17855e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f17855e) + B.f(B.f(B.f(this.f17851a.hashCode() * 31, 31, this.f17852b), 31, this.f17853c), 31, this.f17854d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TopAppBarViewStyle(titleStyle=");
        sb2.append(this.f17851a);
        sb2.append(", scrolledContainerColor=");
        sb2.append(this.f17852b);
        B.y(sb2, ", containerColor=", this.f17853c, ", navigationIconTintColor=");
        sb2.append(this.f17854d);
        sb2.append(", actionIconTintColor=");
        sb2.append(this.f17855e);
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q() {
        this(new Z9.g((String) null, (Integer) (0 == true ? 1 : 0), (Z9.h) (0 == true ? 1 : 0), 15), DefaultColors.SCROLLED_CONTAINER, 4294967295L, DefaultColors.PRIMARY, DefaultColors.PRIMARY);
    }
}
