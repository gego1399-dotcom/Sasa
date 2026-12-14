package ci;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f23792a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23793b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f23794c;

    public H0(long j10, long j11, byte[] bArr) {
        this.f23792a = j10;
        this.f23793b = j11;
        this.f23794c = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List a() {
        return CollectionsKt.listOf(Long.valueOf(this.f23792a), Long.valueOf(this.f23793b), this.f23794c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), H0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        H0 h02 = (H0) obj;
        return android.support.v4.media.session.a.n(Long.valueOf(this.f23792a), Long.valueOf(h02.f23792a)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23793b), Long.valueOf(h02.f23793b)) && android.support.v4.media.session.a.n(this.f23794c, h02.f23794c);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23794c) + ((android.support.v4.media.session.a.p(Long.valueOf(this.f23793b)) + ((android.support.v4.media.session.a.p(Long.valueOf(this.f23792a)) + (H0.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.f23794c);
        StringBuilder n = j0.f.n("PlatformTile(width=", this.f23792a, ", height=");
        n.append(this.f23793b);
        n.append(", data=");
        n.append(arrays);
        n.append(")");
        return n.toString();
    }
}
