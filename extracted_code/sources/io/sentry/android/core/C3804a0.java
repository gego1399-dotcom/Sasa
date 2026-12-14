package io.sentry.android.core;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: io.sentry.android.core.a0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3804a0 extends InputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final BufferedInputStream f48291a;

    /* renamed from: b, reason: collision with root package name */
    public long f48292b;

    public C3804a0(BufferedInputStream bufferedInputStream, int i10) {
        this.f48291a = bufferedInputStream;
        this.f48292b = i10;
    }

    @Override // java.io.InputStream
    public final int available() {
        return Math.min(this.f48291a.available(), (int) this.f48292b);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        R6.p.B(this.f48291a, this.f48292b);
        this.f48292b = 0L;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f48292b <= 0) {
            return -1;
        }
        int read = this.f48291a.read();
        if (read != -1) {
            this.f48292b--;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        long skip = this.f48291a.skip(Math.min(j10, this.f48292b));
        this.f48292b -= skip;
        return skip;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        long j10 = this.f48292b;
        if (j10 <= 0) {
            return -1;
        }
        int read = this.f48291a.read(bArr, i10, Math.min(i11, (int) j10));
        if (read > 0) {
            this.f48292b -= read;
        }
        return read;
    }
}
