package org.mp4parser.boxes.apple;

import com.huawei.hms.flutter.map.constants.Param;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class TrackProductionApertureDimensionsAtom extends c {
    public static final String TYPE = "prof";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    double height;
    double width;

    static {
        ajc$preClinit();
    }

    public TrackProductionApertureDimensionsAtom() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TrackProductionApertureDimensionsAtom.java", TrackProductionApertureDimensionsAtom.class);
        ajc$tjp_0 = aVar.e(aVar.d("getWidth", "org.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "", "", "", "double"));
        ajc$tjp_1 = aVar.e(aVar.d("setWidth", "org.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "double", Param.WIDTH, "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getHeight", "org.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "", "", "", "double"));
        ajc$tjp_3 = aVar.e(aVar.d("setHeight", "org.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "double", Param.HEIGHT, "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.width = zm.a.p(byteBuffer);
        this.height = zm.a.p(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.D(byteBuffer, this.width);
        zm.a.D(byteBuffer, this.height);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 12L;
    }

    public double getHeight() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.height;
    }

    public double getWidth() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.width;
    }

    public void setHeight(double d7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Double(d7)));
        this.height = d7;
    }

    public void setWidth(double d7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Double(d7)));
        this.width = d7;
    }
}
