package R2;

import androidx.media3.common.DrmInitData;

/* loaded from: classes3.dex */
public abstract class j implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final String f13304a;

    /* renamed from: b, reason: collision with root package name */
    public final i f13305b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13306c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13307d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13308e;

    /* renamed from: f, reason: collision with root package name */
    public final DrmInitData f13309f;

    /* renamed from: g, reason: collision with root package name */
    public final String f13310g;

    /* renamed from: h, reason: collision with root package name */
    public final String f13311h;

    /* renamed from: i, reason: collision with root package name */
    public final long f13312i;

    /* renamed from: j, reason: collision with root package name */
    public final long f13313j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f13314k;

    public j(String str, i iVar, long j10, int i10, long j11, DrmInitData drmInitData, String str2, String str3, long j12, long j13, boolean z5) {
        this.f13304a = str;
        this.f13305b = iVar;
        this.f13306c = j10;
        this.f13307d = i10;
        this.f13308e = j11;
        this.f13309f = drmInitData;
        this.f13310g = str2;
        this.f13311h = str3;
        this.f13312i = j12;
        this.f13313j = j13;
        this.f13314k = z5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l10 = (Long) obj;
        long longValue = l10.longValue();
        long j10 = this.f13308e;
        if (j10 > longValue) {
            return 1;
        }
        return j10 < l10.longValue() ? -1 : 0;
    }
}
