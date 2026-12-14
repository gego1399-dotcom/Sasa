package rm;

import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

/* loaded from: classes4.dex */
public final class i implements ReadableByteChannel {

    /* renamed from: a, reason: collision with root package name */
    public final ReadableByteChannel f54697a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteBuffer f54698b = ByteBuffer.allocate(20);

    /* renamed from: c, reason: collision with root package name */
    public boolean f54699c;

    /* renamed from: d, reason: collision with root package name */
    public int f54700d;

    /* renamed from: e, reason: collision with root package name */
    public int f54701e;

    public i(ReadableByteChannel readableByteChannel) {
        this.f54697a = readableByteChannel;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f54697a.close();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.f54697a.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        ByteBuffer byteBuffer2 = this.f54698b;
        byteBuffer2.limit(byteBuffer2.capacity());
        byteBuffer2.position(this.f54700d);
        int capacity = byteBuffer2.capacity();
        ReadableByteChannel readableByteChannel = this.f54697a;
        if (capacity > 0) {
            readableByteChannel.read(byteBuffer2);
            this.f54700d = byteBuffer2.position();
        }
        byteBuffer2.position(this.f54701e);
        byteBuffer2.limit(this.f54700d);
        if (byteBuffer2.remaining() > byteBuffer.remaining()) {
            byteBuffer2.limit(byteBuffer.remaining() + byteBuffer2.position());
        }
        byteBuffer.put(byteBuffer2);
        this.f54701e = byteBuffer2.position();
        int read = readableByteChannel.read(byteBuffer);
        if (read > 0) {
            this.f54699c = true;
        } else if (read == -1 && byteBuffer.position() - position == 0) {
            return -1;
        }
        return byteBuffer.position() - position;
    }
}
