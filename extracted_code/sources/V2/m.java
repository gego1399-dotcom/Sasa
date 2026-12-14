package V2;

import androidx.media3.exoplayer.offline.DownloadRequest;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class m extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final DownloadRequest f16497a;

    /* renamed from: b, reason: collision with root package name */
    public final p f16498b;

    /* renamed from: c, reason: collision with root package name */
    public final o f16499c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16500d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16501e;

    /* renamed from: f, reason: collision with root package name */
    public volatile l f16502f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f16503g;

    /* renamed from: h, reason: collision with root package name */
    public Exception f16504h;

    /* renamed from: i, reason: collision with root package name */
    public long f16505i = -1;

    public m(DownloadRequest downloadRequest, p pVar, o oVar, boolean z5, int i10, l lVar) {
        this.f16497a = downloadRequest;
        this.f16498b = pVar;
        this.f16499c = oVar;
        this.f16500d = z5;
        this.f16501e = i10;
        this.f16502f = lVar;
    }

    public final void a(boolean z5) {
        if (z5) {
            this.f16502f = null;
        }
        if (this.f16503g) {
            return;
        }
        this.f16503g = true;
        this.f16498b.cancel();
        interrupt();
    }

    public final void b(long j10, long j11, float f6) {
        this.f16499c.f16517a = j11;
        this.f16499c.f16518b = f6;
        if (j10 != this.f16505i) {
            this.f16505i = j10;
            l lVar = this.f16502f;
            if (lVar != null) {
                lVar.obtainMessage(11, (int) (j10 >> 32), (int) j10, this).sendToTarget();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f16500d) {
                this.f16498b.remove();
            } else {
                long j10 = -1;
                int i10 = 0;
                while (!this.f16503g) {
                    try {
                        this.f16498b.a(this);
                        break;
                    } catch (IOException e10) {
                        if (!this.f16503g) {
                            long j11 = this.f16499c.f16517a;
                            if (j11 != j10) {
                                i10 = 0;
                                j10 = j11;
                            }
                            int i11 = i10 + 1;
                            if (i11 > this.f16501e) {
                                throw e10;
                            }
                            Thread.sleep(Math.min(i10 * 1000, 5000));
                            i10 = i11;
                        }
                    }
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception e11) {
            this.f16504h = e11;
        }
        l lVar = this.f16502f;
        if (lVar != null) {
            lVar.obtainMessage(10, this).sendToTarget();
        }
    }
}
