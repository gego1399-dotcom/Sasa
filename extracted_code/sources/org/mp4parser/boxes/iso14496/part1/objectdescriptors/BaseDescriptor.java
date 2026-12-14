package org.mp4parser.boxes.iso14496.part1.objectdescriptors;

import j0.f;
import java.io.IOException;
import java.nio.ByteBuffer;
import zm.a;

@Descriptor(tags = {0})
/* loaded from: classes4.dex */
public abstract class BaseDescriptor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    int sizeBytes;
    int sizeOfInstance;
    int tag;

    public abstract int getContentSize();

    public int getSize() {
        return getSizeSize() + getContentSize() + 1;
    }

    public int getSizeSize() {
        int contentSize = getContentSize();
        int i10 = 0;
        while (true) {
            if (contentSize <= 0 && i10 >= this.sizeBytes) {
                return i10;
            }
            contentSize >>>= 7;
            i10++;
        }
    }

    public int getTag() {
        return this.tag;
    }

    public final void parse(int i10, ByteBuffer byteBuffer) throws IOException {
        this.tag = i10;
        int z5 = a.z(byteBuffer);
        this.sizeOfInstance = z5 & 127;
        int i11 = 1;
        while ((z5 >>> 7) == 1) {
            z5 = a.a(byteBuffer.get());
            i11++;
            this.sizeOfInstance = (this.sizeOfInstance << 7) | (z5 & 127);
        }
        this.sizeBytes = i11;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(this.sizeOfInstance);
        parseDetail(slice);
        byteBuffer.position(byteBuffer.position() + this.sizeOfInstance);
    }

    public abstract void parseDetail(ByteBuffer byteBuffer) throws IOException;

    public abstract ByteBuffer serialize();

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BaseDescriptor{tag=");
        sb2.append(this.tag);
        sb2.append(", sizeOfInstance=");
        return f.j(sb2, this.sizeOfInstance, '}');
    }

    public void writeSize(ByteBuffer byteBuffer, int i10) {
        int position = byteBuffer.position();
        int i11 = 0;
        while (true) {
            if (i10 <= 0 && i11 >= this.sizeBytes) {
                byteBuffer.position(getSizeSize() + position);
                return;
            }
            i11++;
            if (i10 > 0) {
                byteBuffer.put((getSizeSize() + position) - i11, (byte) (i10 & 127));
            } else {
                byteBuffer.put((getSizeSize() + position) - i11, Byte.MIN_VALUE);
            }
            i10 >>>= 7;
        }
    }
}
