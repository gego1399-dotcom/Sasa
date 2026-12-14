package Lm;

import android.media.MediaDataSource;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a extends MediaDataSource {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f9912a;

    public a(byte[] bArr) {
        this.f9912a = bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
    }

    @Override // android.media.MediaDataSource
    public final synchronized long getSize() {
        return this.f9912a.length;
    }

    @Override // android.media.MediaDataSource
    public final synchronized int readAt(long j10, byte[] buffer, int i10, int i11) {
        Intrinsics.d(buffer, "buffer");
        byte[] bArr = this.f9912a;
        if (j10 >= bArr.length) {
            return -1;
        }
        long j11 = i11;
        long j12 = j10 + j11;
        if (j12 > bArr.length) {
            j11 -= j12 - bArr.length;
        }
        int i12 = (int) j11;
        System.arraycopy(bArr, (int) j10, buffer, i10, i12);
        return i12;
    }
}
