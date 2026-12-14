package C2;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: C2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0208a extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final FileOutputStream f2318a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2319b = false;

    public C0208a(File file) {
        this.f2318a = new FileOutputStream(file);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileOutputStream fileOutputStream = this.f2318a;
        if (this.f2319b) {
            return;
        }
        this.f2319b = true;
        flush();
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException e10) {
            AbstractC0209b.h("AtomicFile", "Failed to sync file descriptor:", e10);
        }
        fileOutputStream.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f2318a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.f2318a.write(i10);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f2318a.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        this.f2318a.write(bArr, i10, i11);
    }
}
