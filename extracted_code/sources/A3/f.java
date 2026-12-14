package a3;

import A.B;
import E3.y;
import android.util.Base64;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public final class f extends AbstractC1122d {

    /* renamed from: e, reason: collision with root package name */
    public boolean f19771e;

    /* renamed from: f, reason: collision with root package name */
    public UUID f19772f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f19773g;

    @Override // a3.AbstractC1122d
    public final Object b() {
        UUID uuid = this.f19772f;
        byte[] u = io.sentry.config.a.u(uuid, null, this.f19773g);
        byte[] bArr = this.f19773g;
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < bArr.length; i10 += 2) {
            sb2.append((char) bArr[i10]);
        }
        String sb3 = sb2.toString();
        byte[] decode = Base64.decode(sb3.substring(sb3.indexOf("<KID>") + 5, sb3.indexOf("</KID>")), 0);
        byte b7 = decode[0];
        decode[0] = decode[3];
        decode[3] = b7;
        byte b8 = decode[1];
        decode[1] = decode[2];
        decode[2] = b8;
        byte b10 = decode[4];
        decode[4] = decode[5];
        decode[5] = b10;
        byte b11 = decode[6];
        decode[6] = decode[7];
        decode[7] = b11;
        return new C1119a(uuid, u, new y[]{new y(true, null, 8, decode, 0, 0, null)});
    }

    @Override // a3.AbstractC1122d
    public final boolean d(String str) {
        return "ProtectionHeader".equals(str);
    }

    @Override // a3.AbstractC1122d
    public final void f(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f19771e = false;
        }
    }

    @Override // a3.AbstractC1122d
    public final void j(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f19771e = true;
            String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
            if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                attributeValue = B.i(1, 1, attributeValue);
            }
            this.f19772f = UUID.fromString(attributeValue);
        }
    }

    @Override // a3.AbstractC1122d
    public final void k(XmlPullParser xmlPullParser) {
        if (this.f19771e) {
            this.f19773g = Base64.decode(xmlPullParser.getText(), 0);
        }
    }
}
