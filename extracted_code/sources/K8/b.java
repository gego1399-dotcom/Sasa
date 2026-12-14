package K8;

import com.checkout.components.interfaces.model.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final String f9096a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9097b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentName f9098c;

    public b(String mobileSessionId, String paymentSessionId, ComponentName type) {
        Intrinsics.d(mobileSessionId, "mobileSessionId");
        Intrinsics.d(paymentSessionId, "paymentSessionId");
        Intrinsics.d(type, "type");
        this.f9096a = mobileSessionId;
        this.f9097b = paymentSessionId;
        this.f9098c = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f9096a, bVar.f9096a) && Intrinsics.areEqual(this.f9097b, bVar.f9097b) && Intrinsics.areEqual(this.f9098c, bVar.f9098c);
    }

    public final int hashCode() {
        return this.f9098c.hashCode() + android.support.v4.media.session.a.e(this.f9097b, this.f9096a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("LogDetailsImpl(mobileSessionId=", this.f9096a, ", paymentSessionId=", this.f9097b, ", type=");
        p10.append(this.f9098c);
        p10.append(")");
        return p10.toString();
    }
}
