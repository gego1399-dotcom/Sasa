package K2;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class V extends A2.q {

    /* renamed from: i, reason: collision with root package name */
    public static final int f8958i = Float.floatToIntBits(Float.NaN);

    public static void f(int i10, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i10 * 4.656612875245797E-10d));
        if (floatToIntBits == f8958i) {
            floatToIntBits = Float.floatToIntBits(BitmapDescriptorFactory.HUE_RED);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // A2.q
    public final A2.m a(A2.m mVar) {
        int i10 = mVar.f569c;
        if (i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 2) {
            return i10 != 4 ? new A2.m(mVar.f567a, mVar.f568b, 4) : A2.m.f566e;
        }
        throw new A2.o(mVar);
    }

    @Override // A2.p
    public final void l(ByteBuffer byteBuffer) {
        ByteBuffer e10;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i10 = limit - position;
        int i11 = this.f574b.f569c;
        if (i11 == 2) {
            e10 = e(i10 * 2);
            while (position < limit) {
                f(((byteBuffer.get(position) & 255) << 16) | ((byteBuffer.get(position + 1) & 255) << 24), e10);
                position += 2;
            }
        } else if (i11 == 1342177280) {
            e10 = e((i10 / 3) * 4);
            while (position < limit) {
                f(((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), e10);
                position += 3;
            }
        } else if (i11 == 1610612736) {
            e10 = e(i10);
            while (position < limit) {
                f((byteBuffer.get(position + 3) & 255) | ((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), e10);
                position += 4;
            }
        } else if (i11 == 21) {
            e10 = e((i10 / 3) * 4);
            while (position < limit) {
                f(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), e10);
                position += 3;
            }
        } else {
            if (i11 != 22) {
                throw new IllegalStateException();
            }
            e10 = e(i10);
            while (position < limit) {
                f((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), e10);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        e10.flip();
    }
}
