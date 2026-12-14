package O4;

import android.net.NetworkRequest;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: O4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0638e {

    /* renamed from: j, reason: collision with root package name */
    public static final C0638e f11115j = new C0638e();

    /* renamed from: a, reason: collision with root package name */
    public final z f11116a;

    /* renamed from: b, reason: collision with root package name */
    public final X4.g f11117b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11118c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11119d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f11120e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11121f;

    /* renamed from: g, reason: collision with root package name */
    public final long f11122g;

    /* renamed from: h, reason: collision with root package name */
    public final long f11123h;

    /* renamed from: i, reason: collision with root package name */
    public final Set f11124i;

    public C0638e() {
        z zVar = z.f11162a;
        this.f11117b = new X4.g(null);
        this.f11116a = zVar;
        this.f11118c = false;
        this.f11119d = false;
        this.f11120e = false;
        this.f11121f = false;
        this.f11122g = -1L;
        this.f11123h = -1L;
        this.f11124i = kotlin.collections.u.f50854a;
    }

    public final NetworkRequest a() {
        return (NetworkRequest) this.f11117b.f18279a;
    }

    public final boolean b() {
        return !this.f11124i.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C0638e.class, obj.getClass())) {
            return false;
        }
        C0638e c0638e = (C0638e) obj;
        if (this.f11118c == c0638e.f11118c && this.f11119d == c0638e.f11119d && this.f11120e == c0638e.f11120e && this.f11121f == c0638e.f11121f && this.f11122g == c0638e.f11122g && this.f11123h == c0638e.f11123h && Intrinsics.areEqual(a(), c0638e.a()) && this.f11116a == c0638e.f11116a) {
            return Intrinsics.areEqual(this.f11124i, c0638e.f11124i);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((((this.f11116a.hashCode() * 31) + (this.f11118c ? 1 : 0)) * 31) + (this.f11119d ? 1 : 0)) * 31) + (this.f11120e ? 1 : 0)) * 31) + (this.f11121f ? 1 : 0)) * 31;
        long j10 = this.f11122g;
        int i10 = (hashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f11123h;
        int hashCode2 = (this.f11124i.hashCode() + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31)) * 31;
        NetworkRequest a2 = a();
        return hashCode2 + (a2 != null ? a2.hashCode() : 0);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f11116a + ", requiresCharging=" + this.f11118c + ", requiresDeviceIdle=" + this.f11119d + ", requiresBatteryNotLow=" + this.f11120e + ", requiresStorageNotLow=" + this.f11121f + ", contentTriggerUpdateDelayMillis=" + this.f11122g + ", contentTriggerMaxDelayMillis=" + this.f11123h + ", contentUriTriggers=" + this.f11124i + ", }";
    }

    public C0638e(X4.g gVar, z zVar, boolean z5, boolean z6, boolean z10, boolean z11, long j10, long j11, Set set) {
        this.f11117b = gVar;
        this.f11116a = zVar;
        this.f11118c = z5;
        this.f11119d = z6;
        this.f11120e = z10;
        this.f11121f = z11;
        this.f11122g = j10;
        this.f11123h = j11;
        this.f11124i = set;
    }

    public C0638e(C0638e other) {
        Intrinsics.d(other, "other");
        this.f11118c = other.f11118c;
        this.f11119d = other.f11119d;
        this.f11117b = other.f11117b;
        this.f11116a = other.f11116a;
        this.f11120e = other.f11120e;
        this.f11121f = other.f11121f;
        this.f11124i = other.f11124i;
        this.f11122g = other.f11122g;
        this.f11123h = other.f11123h;
    }
}
