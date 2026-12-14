package id;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: id.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3756d {

    /* renamed from: d, reason: collision with root package name */
    public long f47131d;

    /* renamed from: e, reason: collision with root package name */
    public long f47132e;

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f47128a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);

    /* renamed from: b, reason: collision with root package name */
    public final int f47129b = 16;

    /* renamed from: c, reason: collision with root package name */
    public final int f47130c = 16;

    /* renamed from: f, reason: collision with root package name */
    public int f47133f = 0;

    public C3756d() {
        long j10 = 0;
        this.f47131d = j10;
        this.f47132e = j10;
    }

    public final void a() {
        ByteBuffer byteBuffer = this.f47128a;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f47130c) {
            b(byteBuffer);
        }
        byteBuffer.compact();
    }

    public final void b(ByteBuffer byteBuffer) {
        long j10 = byteBuffer.getLong();
        long j11 = byteBuffer.getLong();
        long rotateLeft = (Long.rotateLeft(j10 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f47131d;
        this.f47131d = rotateLeft;
        long rotateLeft2 = Long.rotateLeft(rotateLeft, 27);
        long j12 = this.f47132e;
        this.f47131d = ((rotateLeft2 + j12) * 5) + 1390208809;
        long rotateLeft3 = (Long.rotateLeft(j11 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j12;
        this.f47132e = rotateLeft3;
        this.f47132e = ((Long.rotateLeft(rotateLeft3, 31) + this.f47131d) * 5) + 944331445;
        this.f47133f += 16;
    }

    public final C3756d c(byte[] bArr) {
        ByteBuffer order = ByteBuffer.wrap(bArr, 0, bArr.length).order(ByteOrder.LITTLE_ENDIAN);
        int remaining = order.remaining();
        ByteBuffer byteBuffer = this.f47128a;
        if (remaining <= byteBuffer.remaining()) {
            byteBuffer.put(order);
            if (byteBuffer.remaining() < 8) {
                a();
            }
            return this;
        }
        int position = this.f47129b - byteBuffer.position();
        for (int i10 = 0; i10 < position; i10++) {
            byteBuffer.put(order.get());
        }
        a();
        while (order.remaining() >= this.f47130c) {
            b(order);
        }
        byteBuffer.put(order);
        return this;
    }
}
