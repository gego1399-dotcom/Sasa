package k8;

import com.checkout.components.core.network.model.request.Risk;
import com.checkout.components.core.network.model.request.SessionMetaData;
import h1.AbstractC3533l;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4024a extends android.support.v4.media.session.a {

    /* renamed from: b, reason: collision with root package name */
    public final String f50545b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f50546c;

    /* renamed from: d, reason: collision with root package name */
    public final SessionMetaData f50547d;

    /* renamed from: e, reason: collision with root package name */
    public final Risk f50548e;

    public C4024a(String type, Map fields, SessionMetaData sessionMetaData, Risk risk) {
        Intrinsics.d(type, "type");
        Intrinsics.d(fields, "fields");
        this.f50545b = type;
        this.f50546c = fields;
        this.f50547d = sessionMetaData;
        this.f50548e = risk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4024a)) {
            return false;
        }
        C4024a c4024a = (C4024a) obj;
        return Intrinsics.areEqual(this.f50545b, c4024a.f50545b) && Intrinsics.areEqual(this.f50546c, c4024a.f50546c) && Intrinsics.areEqual(this.f50547d, c4024a.f50547d) && Intrinsics.areEqual(this.f50548e, c4024a.f50548e);
    }

    public final int hashCode() {
        int j10 = AbstractC3533l.j(this.f50545b.hashCode() * 31, 31, this.f50546c);
        SessionMetaData sessionMetaData = this.f50547d;
        int hashCode = (j10 + (sessionMetaData == null ? 0 : sessionMetaData.hashCode())) * 31;
        Risk risk = this.f50548e;
        return hashCode + (risk != null ? risk.deviceSessionId.hashCode() : 0);
    }

    public final String toString() {
        return "Apm(type=" + this.f50545b + ", fields=" + this.f50546c + ", sessionMetaData=" + this.f50547d + ", risk=" + this.f50548e + ")";
    }
}
