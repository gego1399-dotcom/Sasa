package k2;

import java.io.InputStream;

/* renamed from: k2.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4007g extends C4002b {
    public C4007g(byte[] bArr) {
        super(bArr);
        this.f50313a.mark(Integer.MAX_VALUE);
    }

    public final void b(long j10) {
        int i10 = this.f50314b;
        if (i10 > j10) {
            this.f50314b = 0;
            this.f50313a.reset();
        } else {
            j10 -= i10;
        }
        a((int) j10);
    }

    public C4007g(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f50313a.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
