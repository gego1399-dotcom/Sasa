package org.mp4parser.boxes.iso14496.part1.objectdescriptors;

import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class BitReaderBuffer {
    private ByteBuffer buffer;
    int initialPos;
    int position;

    public BitReaderBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        this.initialPos = byteBuffer.position();
    }

    public int byteSync() {
        int i10 = 8 - (this.position % 8);
        if (i10 == 8) {
            i10 = 0;
        }
        readBits(i10);
        return i10;
    }

    public int getPosition() {
        return this.position;
    }

    public int readBits(int i10) {
        int readBits;
        int i11 = this.buffer.get((this.position / 8) + this.initialPos);
        if (i11 < 0) {
            i11 += 256;
        }
        int i12 = this.position;
        int i13 = 8 - (i12 % 8);
        if (i10 <= i13) {
            readBits = ((i11 << (i12 % 8)) & 255) >> ((i13 - i10) + (i12 % 8));
            this.position = i12 + i10;
        } else {
            int i14 = i10 - i13;
            readBits = (readBits(i13) << i14) + readBits(i14);
        }
        this.buffer.position(this.initialPos + ((int) Math.ceil(this.position / 8.0d)));
        return readBits;
    }

    public boolean readBool() {
        return readBits(1) == 1;
    }

    public int remainingBits() {
        return (this.buffer.limit() * 8) - this.position;
    }
}
