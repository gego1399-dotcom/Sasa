package bh;

import A.B;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: bh.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1524b {

    /* renamed from: a, reason: collision with root package name */
    public final long f23125a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f23126b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23127c;

    /* renamed from: d, reason: collision with root package name */
    public final String f23128d;

    public C1524b(long j10, boolean z5, String str, String str2) {
        this.f23125a = j10;
        this.f23126b = z5;
        this.f23127c = str;
        this.f23128d = str2;
    }

    public final List a() {
        return CollectionsKt.listOf(Long.valueOf(this.f23125a), Boolean.valueOf(this.f23126b), this.f23127c, this.f23128d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1524b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return za.i.q(a(), ((C1524b) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AppUnresponsivePayload(durationMs=");
        sb2.append(this.f23125a);
        sb2.append(", isBackground=");
        sb2.append(this.f23126b);
        B.z(sb2, ", threadName=", this.f23127c, ", stackTrace=", this.f23128d);
        sb2.append(")");
        return sb2.toString();
    }
}
