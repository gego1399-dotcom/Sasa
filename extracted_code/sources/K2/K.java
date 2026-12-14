package K2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class K extends A2.q {

    /* renamed from: i, reason: collision with root package name */
    public int[] f8866i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f8867j;

    @Override // A2.q
    public final A2.m a(A2.m mVar) {
        int i10 = mVar.f569c;
        int[] iArr = this.f8866i;
        if (iArr == null) {
            return A2.m.f566e;
        }
        int i11 = mVar.f568b;
        if (!C2.P.M(i10)) {
            throw new A2.o(mVar);
        }
        boolean z5 = i11 != iArr.length;
        int i12 = 0;
        while (i12 < iArr.length) {
            int i13 = iArr[i12];
            if (i13 >= i11) {
                throw new A2.o("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", mVar);
            }
            z5 |= i13 != i12;
            i12++;
        }
        return z5 ? new A2.m(mVar.f567a, iArr.length, i10) : A2.m.f566e;
    }

    @Override // A2.q
    public final void b() {
        this.f8867j = this.f8866i;
    }

    @Override // A2.q
    public final void d() {
        this.f8867j = null;
        this.f8866i = null;
    }

    @Override // A2.p
    public final void l(ByteBuffer byteBuffer) {
        int[] iArr = this.f8867j;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer e10 = e(((limit - position) / this.f574b.f570d) * this.f575c.f570d);
        while (position < limit) {
            for (int i10 : iArr) {
                int v10 = (C2.P.v(this.f574b.f569c) * i10) + position;
                int i11 = this.f574b.f569c;
                if (i11 != 2) {
                    if (i11 == 3) {
                        e10.put(byteBuffer.get(v10));
                    } else if (i11 != 4) {
                        if (i11 != 21) {
                            if (i11 != 22) {
                                if (i11 != 268435456) {
                                    if (i11 != 1342177280) {
                                        if (i11 != 1610612736) {
                                            throw new IllegalStateException("Unexpected encoding: " + this.f574b.f569c);
                                        }
                                    }
                                }
                            }
                            e10.putInt(byteBuffer.getInt(v10));
                        }
                        ByteOrder order = byteBuffer.order();
                        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                        byte b7 = byteBuffer.get(order == byteOrder ? v10 : v10 + 2);
                        byte b8 = byteBuffer.get(v10 + 1);
                        if (byteBuffer.order() == byteOrder) {
                            v10 += 2;
                        }
                        int i12 = ((((b7 << 24) & (-16777216)) | ((b8 << 16) & 16711680)) | ((byteBuffer.get(v10) << 8) & 65280)) >> 8;
                        P4.y.i("Value out of range of 24-bit integer: %s", Integer.toHexString(i12), (i12 & (-16777216)) == 0 || (i12 & (-8388608)) == -8388608);
                        P4.y.k(e10.remaining() >= 3);
                        e10.put((byte) (e10.order() == byteOrder ? (i12 & 16711680) >> 16 : i12 & 255)).put((byte) ((i12 & 65280) >> 8)).put((byte) (e10.order() == byteOrder ? i12 & 255 : (i12 & 16711680) >> 16));
                    } else {
                        e10.putFloat(byteBuffer.getFloat(v10));
                    }
                }
                e10.putShort(byteBuffer.getShort(v10));
            }
            position += this.f574b.f570d;
        }
        byteBuffer.position(limit);
        e10.flip();
    }
}
