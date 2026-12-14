package Rf;

import android.database.Cursor;
import c5.C1583b;
import java.io.Closeable;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import o2.o;

/* loaded from: classes4.dex */
public final class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14436a;

    /* renamed from: b, reason: collision with root package name */
    public AutoCloseable f14437b;

    public ByteBuffer a(long j10, long j11) {
        byte[] bArr = new byte[zm.a.l(j11)];
        RandomAccessFile randomAccessFile = (RandomAccessFile) this.f14437b;
        randomAccessFile.seek(j10);
        randomAccessFile.read(bArr);
        return ByteBuffer.wrap(bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f14436a) {
            case 0:
                ((o) this.f14437b).close();
                break;
            case 1:
                ((Cursor) this.f14437b).close();
                break;
            case 2:
                ((C1583b) this.f14437b).close();
                break;
            default:
                ((RandomAccessFile) this.f14437b).close();
                break;
        }
    }

    public /* synthetic */ a(AutoCloseable autoCloseable, int i10) {
        this.f14436a = i10;
        this.f14437b = autoCloseable;
    }
}
