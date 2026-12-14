package V2;

import androidx.media3.exoplayer.offline.DownloadRequest;

/* renamed from: V2.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0970b {

    /* renamed from: a, reason: collision with root package name */
    public final DownloadRequest f16448a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16449b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16450c;

    /* renamed from: d, reason: collision with root package name */
    public final long f16451d;

    /* renamed from: e, reason: collision with root package name */
    public final long f16452e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16453f;

    /* renamed from: g, reason: collision with root package name */
    public final int f16454g;

    /* renamed from: h, reason: collision with root package name */
    public final o f16455h;

    public C0970b(DownloadRequest downloadRequest, int i10, long j10, long j11, int i11) {
        this(downloadRequest, i10, j10, j11, -1L, i11, 0, new o());
    }

    public C0970b(DownloadRequest downloadRequest, int i10, long j10, long j11, long j12, int i11, int i12, o oVar) {
        oVar.getClass();
        boolean z5 = false;
        P4.y.k((i12 == 0) == (i10 != 4));
        if (i11 != 0) {
            if (i10 != 2 && i10 != 0) {
                z5 = true;
            }
            P4.y.k(z5);
        }
        this.f16448a = downloadRequest;
        this.f16449b = i10;
        this.f16450c = j10;
        this.f16451d = j11;
        this.f16452e = j12;
        this.f16453f = i11;
        this.f16454g = i12;
        this.f16455h = oVar;
    }
}
