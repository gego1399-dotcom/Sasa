package L6;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class C extends MediaDataSource {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9727a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9728b;

    public /* synthetic */ C(int i10, Object obj) {
        this.f9727a = i10;
        this.f9728b = obj;
    }

    private final void a() {
    }

    private final void b() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.f9727a;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        int limit;
        switch (this.f9727a) {
            case 0:
                limit = ((ByteBuffer) this.f9728b).limit();
                break;
            default:
                limit = ((byte[]) this.f9728b).length;
                break;
        }
        return limit;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j10, byte[] bArr, int i10, int i11) {
        switch (this.f9727a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.f9728b;
                if (j10 >= byteBuffer.limit()) {
                    return -1;
                }
                byteBuffer.position((int) j10);
                int min = Math.min(i11, byteBuffer.remaining());
                byteBuffer.get(bArr, i10, min);
                return min;
            default:
                byte[] bArr2 = (byte[]) this.f9728b;
                if (j10 >= bArr2.length) {
                    return -1;
                }
                if (i11 + j10 > bArr2.length) {
                    i11 = (int) (bArr2.length - j10);
                }
                System.arraycopy(bArr2, (int) j10, bArr, i10, i11);
                return i11;
        }
    }
}
