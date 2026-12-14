package m9;

import h1.AbstractC3533l;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p9.InterfaceC4576j;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Map f51720a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4576j f51721b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f51722c;

    public f(Map map, InterfaceC4576j interfaceC4576j, boolean z5) {
        this.f51720a = map;
        this.f51721b = interfaceC4576j;
        this.f51722c = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f51720a, fVar.f51720a) && Intrinsics.areEqual(this.f51721b, fVar.f51721b) && this.f51722c == fVar.f51722c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f51722c) + ((this.f51721b.hashCode() + (this.f51720a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Result(rejectedBins=");
        sb2.append(this.f51720a);
        sb2.append(", selection=");
        sb2.append(this.f51721b);
        sb2.append(", moved=");
        return AbstractC3533l.l(sb2, this.f51722c, ")");
    }
}
