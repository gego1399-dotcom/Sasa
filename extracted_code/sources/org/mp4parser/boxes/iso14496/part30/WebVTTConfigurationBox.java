package org.mp4parser.boxes.iso14496.part30;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class WebVTTConfigurationBox extends a {
    public static final String TYPE = "vttC";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    String config;

    static {
        ajc$preClinit();
    }

    public WebVTTConfigurationBox() {
        super(TYPE);
        this.config = "";
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("WebVTTConfigurationBox.java", WebVTTConfigurationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getConfig", "org.mp4parser.boxes.iso14496.part30.WebVTTConfigurationBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setConfig", "org.mp4parser.boxes.iso14496.part30.WebVTTConfigurationBox", "java.lang.String", "config", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.config = zm.a.s(byteBuffer.remaining(), byteBuffer);
    }

    public String getConfig() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.config;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(zm.a.e(this.config));
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.config);
    }

    public void setConfig(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.config = str;
    }
}
