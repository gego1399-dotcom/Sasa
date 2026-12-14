package K8;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f9099a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9100b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9101c;

    /* renamed from: d, reason: collision with root package name */
    public final List f9102d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f9103e;

    public d(String paymentSessionId, String entityId, String processingChannelId, List list, Map map) {
        Intrinsics.d(paymentSessionId, "paymentSessionId");
        Intrinsics.d(entityId, "entityId");
        Intrinsics.d(processingChannelId, "processingChannelId");
        this.f9099a = paymentSessionId;
        this.f9100b = entityId;
        this.f9101c = processingChannelId;
        this.f9102d = list;
        this.f9103e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f9099a, dVar.f9099a) && Intrinsics.areEqual(this.f9100b, dVar.f9100b) && Intrinsics.areEqual(this.f9101c, dVar.f9101c) && Intrinsics.areEqual(this.f9102d, dVar.f9102d) && Intrinsics.areEqual(this.f9103e, dVar.f9103e);
    }

    public final int hashCode() {
        int e10 = android.support.v4.media.session.a.e(this.f9101c, android.support.v4.media.session.a.e(this.f9100b, this.f9099a.hashCode() * 31));
        List list = this.f9102d;
        int hashCode = (e10 + (list == null ? 0 : list.hashCode())) * 31;
        Map map = this.f9103e;
        return hashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("PaymentSessionDetails(paymentSessionId=", this.f9099a, ", entityId=", this.f9100b, ", processingChannelId=");
        p10.append(this.f9101c);
        p10.append(", featureFlags=");
        p10.append(this.f9102d);
        p10.append(", experiments=");
        p10.append(this.f9103e);
        p10.append(")");
        return p10.toString();
    }
}
