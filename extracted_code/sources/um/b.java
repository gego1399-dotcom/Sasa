package um;

import A.B;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat;

/* loaded from: classes4.dex */
public final class b extends e implements ym.a {
    public ArrayList m;

    public static CencSampleAuxiliaryDataFormat c(long j10, ByteBuffer byteBuffer, int i10) {
        CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = new CencSampleAuxiliaryDataFormat();
        if (j10 > 0) {
            byte[] bArr = new byte[i10];
            cencSampleAuxiliaryDataFormat.iv = bArr;
            byteBuffer.get(bArr);
            if (j10 > i10) {
                cencSampleAuxiliaryDataFormat.pairs = new CencSampleAuxiliaryDataFormat.Pair[zm.a.u(byteBuffer)];
                int i11 = 0;
                while (true) {
                    CencSampleAuxiliaryDataFormat.Pair[] pairArr = cencSampleAuxiliaryDataFormat.pairs;
                    if (i11 >= pairArr.length) {
                        break;
                    }
                    pairArr[i11] = cencSampleAuxiliaryDataFormat.createPair(zm.a.u(byteBuffer), zm.a.x(byteBuffer));
                    i11++;
                }
            }
        }
        return cencSampleAuxiliaryDataFormat;
    }

    @Override // ym.a
    public final ArrayList R1() {
        return this.m;
    }

    @Override // um.a, um.h
    public final String getName() {
        return B.q(new StringBuilder("enc("), this.f56476a, ")");
    }

    public final String toString() {
        return B.q(new StringBuilder("CencMp4TrackImpl{handler='"), this.f56492k, "'}");
    }
}
