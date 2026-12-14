package k2;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: k2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4001a extends MediaDataSource {

    /* renamed from: a, reason: collision with root package name */
    public long f50311a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4007g f50312b;

    public C4001a(C4007g c4007g) {
        this.f50312b = c4007g;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j10, byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        if (j10 < 0) {
            return -1;
        }
        try {
            long j11 = this.f50311a;
            C4007g c4007g = this.f50312b;
            if (j11 != j10) {
                if (j11 >= 0 && j10 >= j11 + c4007g.f50313a.available()) {
                    return -1;
                }
                c4007g.b(j10);
                this.f50311a = j10;
            }
            if (i11 > c4007g.f50313a.available()) {
                i11 = c4007g.f50313a.available();
            }
            int read = c4007g.read(bArr, i10, i11);
            if (read >= 0) {
                this.f50311a += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f50311a = -1L;
        return -1;
    }
}
