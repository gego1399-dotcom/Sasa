package q9;

import A.B;
import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f54315a;

    /* renamed from: b, reason: collision with root package name */
    public final String f54316b;

    /* renamed from: c, reason: collision with root package name */
    public final String f54317c;

    /* renamed from: d, reason: collision with root package name */
    public final String f54318d;

    public c(String str, String str2, String str3, String str4) {
        this.f54315a = str;
        this.f54316b = str2;
        this.f54317c = str3;
        this.f54318d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f54315a, cVar.f54315a) && Intrinsics.areEqual(this.f54316b, cVar.f54316b) && Intrinsics.areEqual(this.f54317c, cVar.f54317c) && Intrinsics.areEqual(this.f54318d, cVar.f54318d);
    }

    public final int hashCode() {
        return this.f54318d.hashCode() + C.e(C.e(this.f54315a.hashCode() * 31, 31, this.f54316b), 31, this.f54317c);
    }

    public final String toString() {
        return B.r(j0.f.p("Messages(cancelled=", this.f54315a, ", dismissed=", this.f54316b, ", noActivityContext="), this.f54317c, ", launchFailed=", this.f54318d, ")");
    }
}
