package org.mp4parser.boxes.microsoft;

import mi.AbstractC4307q;
import org.mp4parser.boxes.UserBox;
import org.mp4parser.boxes.iso23001.part7.AbstractTrackEncryptionBox;

/* loaded from: classes4.dex */
public class PiffTrackEncryptionBox extends AbstractTrackEncryptionBox {
    private static /* synthetic */ sm.a ajc$tjp_0;

    static {
        ajc$preClinit();
    }

    public PiffTrackEncryptionBox() {
        super(UserBox.TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("PiffTrackEncryptionBox.java", PiffTrackEncryptionBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getFlags", "org.mp4parser.boxes.microsoft.PiffTrackEncryptionBox", "", "", "", "int"));
    }

    @Override // org.mp4parser.support.c
    public int getFlags() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return 0;
    }

    @Override // org.mp4parser.support.a
    public byte[] getUserType() {
        return new byte[]{-119, 116, -37, -50, 123, -25, 76, 81, -124, -7, 113, 72, -7, -120, 37, 84};
    }
}
