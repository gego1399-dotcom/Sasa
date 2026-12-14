package L6;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import k2.C4008h;

/* loaded from: classes3.dex */
public final class s implements C6.e {
    @Override // C6.e
    public final int a(ByteBuffer byteBuffer, F6.f fVar) {
        AtomicReference atomicReference = Y6.c.f18667a;
        return d(new Y6.a(byteBuffer), fVar);
    }

    @Override // C6.e
    public final ImageHeaderParser$ImageType b(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // C6.e
    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // C6.e
    public final int d(InputStream inputStream, F6.f fVar) {
        int c2 = new C4008h(inputStream).c();
        if (c2 == 0) {
            return -1;
        }
        return c2;
    }
}
