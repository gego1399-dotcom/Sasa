package k8;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k8.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4025b {

    /* renamed from: a, reason: collision with root package name */
    public final String f50549a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f50550b;

    public C4025b(String type, Map fields) {
        Intrinsics.d(type, "type");
        Intrinsics.d(fields, "fields");
        this.f50549a = type;
        this.f50550b = fields;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4025b)) {
            return false;
        }
        C4025b c4025b = (C4025b) obj;
        return Intrinsics.areEqual(this.f50549a, c4025b.f50549a) && Intrinsics.areEqual(this.f50550b, c4025b.f50550b);
    }

    public final int hashCode() {
        return this.f50550b.hashCode() + (this.f50549a.hashCode() * 31);
    }

    public final String toString() {
        return "PaymentContextRequest(type=" + this.f50549a + ", fields=" + this.f50550b + ")";
    }
}
