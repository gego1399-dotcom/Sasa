package org.mp4parser.boxes.iso14496.part1.objectdescriptors;

import j0.f;
import java.io.IOException;
import java.nio.ByteBuffer;
import zm.a;

@Descriptor(tags = {6})
/* loaded from: classes4.dex */
public class SLConfigDescriptor extends BaseDescriptor {
    int predefined;

    public SLConfigDescriptor() {
        this.tag = 6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.predefined == ((SLConfigDescriptor) obj).predefined;
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public int getContentSize() {
        return 1;
    }

    public int getPredefined() {
        return this.predefined;
    }

    public int hashCode() {
        return this.predefined;
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public void parseDetail(ByteBuffer byteBuffer) throws IOException {
        this.predefined = a.z(byteBuffer);
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public ByteBuffer serialize() {
        ByteBuffer allocate = ByteBuffer.allocate(getSize());
        a.J(6, allocate);
        writeSize(allocate, getContentSize());
        allocate.put((byte) (this.predefined & 255));
        return allocate;
    }

    public void setPredefined(int i10) {
        this.predefined = i10;
    }

    @Override // org.mp4parser.boxes.iso14496.part1.objectdescriptors.BaseDescriptor
    public String toString() {
        return f.j(new StringBuilder("SLConfigDescriptor{predefined="), this.predefined, '}');
    }
}
