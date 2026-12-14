package org.mp4parser.boxes.iso14496.part1.objectdescriptors;

import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class BitWriterBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ByteBuffer buffer;
    int initialPos;
    int position = 0;

    public BitWriterBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        this.initialPos = byteBuffer.position();
    }

    public void writeBits(int i10, int i11) {
        int i12 = this.position;
        int i13 = 8 - (i12 % 8);
        if (i11 <= i13) {
            int i14 = this.buffer.get((i12 / 8) + this.initialPos);
            if (i14 < 0) {
                i14 += 256;
            }
            int i15 = i14 + (i10 << (i13 - i11));
            ByteBuffer byteBuffer = this.buffer;
            int i16 = (this.position / 8) + this.initialPos;
            if (i15 > 127) {
                i15 -= 256;
            }
            byteBuffer.put(i16, (byte) i15);
            this.position += i11;
        } else {
            int i17 = i11 - i13;
            writeBits(i10 >> i17, i13);
            writeBits(i10 & ((1 << i17) - 1), i17);
        }
        ByteBuffer byteBuffer2 = this.buffer;
        int i18 = this.initialPos;
        int i19 = this.position;
        byteBuffer2.position((i19 / 8) + i18 + (i19 % 8 <= 0 ? 0 : 1));
    }

    public void writeBool(boolean z5) {
        writeBits(z5 ? 1 : 0, 1);
    }
}
