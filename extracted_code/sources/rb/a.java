package rb;

import Rh.C;
import com.huawei.hms.android.HwBuildEx;
import io.sentry.SentryReplayEvent;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: f, reason: collision with root package name */
    public static final a f54584f = new a(SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE, 200, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 604800000, 81920);

    /* renamed from: a, reason: collision with root package name */
    public final long f54585a;

    /* renamed from: b, reason: collision with root package name */
    public final int f54586b;

    /* renamed from: c, reason: collision with root package name */
    public final int f54587c;

    /* renamed from: d, reason: collision with root package name */
    public final long f54588d;

    /* renamed from: e, reason: collision with root package name */
    public final int f54589e;

    public a(long j10, int i10, int i11, long j11, int i12) {
        this.f54585a = j10;
        this.f54586b = i10;
        this.f54587c = i11;
        this.f54588d = j11;
        this.f54589e = i12;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f54585a == aVar.f54585a && this.f54586b == aVar.f54586b && this.f54587c == aVar.f54587c && this.f54588d == aVar.f54588d && this.f54589e == aVar.f54589e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f54585a;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f54586b) * 1000003) ^ this.f54587c) * 1000003;
        long j11 = this.f54588d;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f54589e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f54585a);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f54586b);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f54587c);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f54588d);
        sb2.append(", maxBlobByteSizePerRow=");
        return C.k(this.f54589e, "}", sb2);
    }
}
