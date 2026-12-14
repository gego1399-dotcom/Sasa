package L6;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class i implements k, C6.g, com.bumptech.glide.load.data.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9752a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteBuffer f9753b;

    public i(int i10) {
        this.f9752a = i10;
        switch (i10) {
            case 2:
                this.f9753b = ByteBuffer.allocate(4);
                break;
            default:
                this.f9753b = ByteBuffer.allocate(8);
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.g
    public void a() {
    }

    @Override // C6.g
    public void b(byte[] bArr, Object obj, MessageDigest messageDigest) {
        switch (this.f9752a) {
            case 1:
                Long l10 = (Long) obj;
                messageDigest.update(bArr);
                synchronized (this.f9753b) {
                    this.f9753b.position(0);
                    messageDigest.update(this.f9753b.putLong(l10.longValue()).array());
                }
                return;
            default:
                Integer num = (Integer) obj;
                if (num == null) {
                    return;
                }
                messageDigest.update(bArr);
                synchronized (this.f9753b) {
                    this.f9753b.position(0);
                    messageDigest.update(this.f9753b.putInt(num.intValue()).array());
                }
                return;
        }
    }

    @Override // L6.k
    public int c() {
        return (n() << 8) | n();
    }

    @Override // com.bumptech.glide.load.data.g
    public Object d() {
        ByteBuffer byteBuffer = this.f9753b;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // L6.k
    public int l(int i10, byte[] bArr) {
        ByteBuffer byteBuffer = this.f9753b;
        int min = Math.min(i10, byteBuffer.remaining());
        if (min == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, min);
        return min;
    }

    @Override // L6.k
    public short n() {
        ByteBuffer byteBuffer = this.f9753b;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new j();
    }

    @Override // L6.k
    public long skip(long j10) {
        ByteBuffer byteBuffer = this.f9753b;
        int min = (int) Math.min(byteBuffer.remaining(), j10);
        byteBuffer.position(byteBuffer.position() + min);
        return min;
    }

    public i(int i10, ByteBuffer byteBuffer) {
        this.f9752a = i10;
        switch (i10) {
            case 3:
                this.f9753b = byteBuffer;
                break;
            default:
                this.f9753b = byteBuffer;
                byteBuffer.order(ByteOrder.BIG_ENDIAN);
                break;
        }
    }
}
