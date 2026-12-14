package dc;

import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: dc.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2934t extends B.O0 {

    /* renamed from: b, reason: collision with root package name */
    public V2.r f42260b;

    public final C2936u b3(XmlResourceParser xmlResourceParser) {
        V2.r rVar = this.f42260b;
        try {
            xmlResourceParser.next();
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (xmlResourceParser.getEventType() == 2) {
                    String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.US);
                    if (lowerCase.equals("screenname")) {
                        String attributeValue = xmlResourceParser.getAttributeValue(null, "name");
                        String trim = xmlResourceParser.nextText().trim();
                        if (!TextUtils.isEmpty(attributeValue) && !TextUtils.isEmpty(trim)) {
                            rVar.getClass();
                        }
                    } else if (lowerCase.equals("string")) {
                        String attributeValue2 = xmlResourceParser.getAttributeValue(null, "name");
                        String trim2 = xmlResourceParser.nextText().trim();
                        if (!TextUtils.isEmpty(attributeValue2) && trim2 != null) {
                            rVar.v(attributeValue2, trim2);
                        }
                    } else if (lowerCase.equals("bool")) {
                        String attributeValue3 = xmlResourceParser.getAttributeValue(null, "name");
                        String trim3 = xmlResourceParser.nextText().trim();
                        if (!TextUtils.isEmpty(attributeValue3) && !TextUtils.isEmpty(trim3)) {
                            try {
                                rVar.t(attributeValue3, Boolean.parseBoolean(trim3));
                            } catch (NumberFormatException e10) {
                                R2("Error parsing bool configuration value", trim3, e10);
                            }
                        }
                    } else if (lowerCase.equals("integer")) {
                        String attributeValue4 = xmlResourceParser.getAttributeValue(null, "name");
                        String trim4 = xmlResourceParser.nextText().trim();
                        if (!TextUtils.isEmpty(attributeValue4) && !TextUtils.isEmpty(trim4)) {
                            try {
                                rVar.u(Integer.parseInt(trim4), attributeValue4);
                            } catch (NumberFormatException e11) {
                                R2("Error parsing int configuration value", trim4, e11);
                            }
                        }
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e12) {
            e = e12;
            X2(e, "Error parsing tracker configuration file");
            return (C2936u) rVar.f16521c;
        } catch (XmlPullParserException e13) {
            e = e13;
            X2(e, "Error parsing tracker configuration file");
            return (C2936u) rVar.f16521c;
        }
        return (C2936u) rVar.f16521c;
    }
}
