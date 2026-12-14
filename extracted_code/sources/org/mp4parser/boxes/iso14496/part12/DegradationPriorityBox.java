package org.mp4parser.boxes.iso14496.part12;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class DegradationPriorityBox extends c {
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    int[] priorities;

    static {
        ajc$preClinit();
    }

    public DegradationPriorityBox() {
        super("stdp");
        this.priorities = new int[0];
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("DegradationPriorityBox.java", DegradationPriorityBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getPriorities", "org.mp4parser.boxes.iso14496.part12.DegradationPriorityBox", "", "", "", "[I"));
        ajc$tjp_1 = aVar.e(aVar.d("setPriorities", "org.mp4parser.boxes.iso14496.part12.DegradationPriorityBox", "[I", "priorities", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.priorities = new int[byteBuffer.remaining() / 2];
        int i10 = 0;
        while (true) {
            int[] iArr = this.priorities;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = zm.a.u(byteBuffer);
            i10++;
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        for (int i10 : this.priorities) {
            zm.a.G(i10, byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (this.priorities.length * 2) + 4;
    }

    public int[] getPriorities() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.priorities;
    }

    public void setPriorities(int[] iArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, iArr));
        this.priorities = iArr;
    }
}
