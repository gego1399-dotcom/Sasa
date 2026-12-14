package org.mp4parser.boxes.iso14496.part14;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.boxes.iso14496.part1.objectdescriptors.ESDescriptor;
import sm.a;

/* loaded from: classes4.dex */
public class ESDescriptorBox extends AbstractDescriptorBox {
    public static final String TYPE = "esds";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;

    static {
        ajc$preClinit();
    }

    public ESDescriptorBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("ESDescriptorBox.java", ESDescriptorBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getEsDescriptor", "org.mp4parser.boxes.iso14496.part14.ESDescriptorBox", "", "", "", "org.mp4parser.boxes.iso14496.part1.objectdescriptors.ESDescriptor"));
        ajc$tjp_1 = aVar.e(aVar.d("setEsDescriptor", "org.mp4parser.boxes.iso14496.part14.ESDescriptorBox", "org.mp4parser.boxes.iso14496.part1.objectdescriptors.ESDescriptor", "esDescriptor", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("equals", "org.mp4parser.boxes.iso14496.part14.ESDescriptorBox", "java.lang.Object", "o", "", "boolean"));
        ajc$tjp_3 = aVar.e(aVar.d("hashCode", "org.mp4parser.boxes.iso14496.part14.ESDescriptorBox", "", "", "", "int"));
    }

    public boolean equals(Object obj) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_2, this, this, obj));
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ByteBuffer byteBuffer = this.data;
        ByteBuffer byteBuffer2 = ((ESDescriptorBox) obj).data;
        return byteBuffer != null ? byteBuffer.equals(byteBuffer2) : byteBuffer2 == null;
    }

    @Override // org.mp4parser.boxes.iso14496.part14.AbstractDescriptorBox, org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        ESDescriptor esDescriptor = getEsDescriptor();
        if (esDescriptor != null) {
            byteBuffer.put((ByteBuffer) esDescriptor.serialize().rewind());
        } else {
            byteBuffer.put(this.data.duplicate());
        }
    }

    @Override // org.mp4parser.boxes.iso14496.part14.AbstractDescriptorBox, org.mp4parser.support.a
    public long getContentSize() {
        return (getEsDescriptor() != null ? r0.getSize() : this.data.remaining()) + 4;
    }

    public ESDescriptor getEsDescriptor() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return (ESDescriptor) super.getDescriptor();
    }

    public int hashCode() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_3, this, this));
        ByteBuffer byteBuffer = this.data;
        if (byteBuffer != null) {
            return byteBuffer.hashCode();
        }
        return 0;
    }

    public void setEsDescriptor(ESDescriptor eSDescriptor) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, eSDescriptor));
        super.setDescriptor(eSDescriptor);
    }
}
