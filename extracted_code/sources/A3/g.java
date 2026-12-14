package a3;

import C2.AbstractC0211d;
import C2.P;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import jd.C3937e;
import k3.AbstractC4010a;
import org.mp4parser.boxes.dolby.AC3SpecificBox;
import org.mp4parser.boxes.dolby.EC3SpecificBox;
import org.mp4parser.boxes.sampleentry.AudioSampleEntry;
import org.xmlpull.v1.XmlPullParser;
import z2.C5387m;
import z2.E;

/* loaded from: classes3.dex */
public final class g extends AbstractC1122d {

    /* renamed from: e, reason: collision with root package name */
    public androidx.media3.common.b f19774e;

    public static ArrayList m(String str) {
        byte[][] bArr;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String str2 = P.f2293a;
            byte[] b7 = C3937e.a().g().b(str);
            byte[] bArr2 = AbstractC0211d.f2328a;
            if (b7.length > 4) {
                int i10 = 0;
                while (true) {
                    byte[] bArr3 = AbstractC0211d.f2328a;
                    if (i10 >= 4) {
                        ArrayList arrayList2 = new ArrayList();
                        int i11 = 0;
                        do {
                            arrayList2.add(Integer.valueOf(i11));
                            i11 += 4;
                            int length = b7.length - 4;
                            while (true) {
                                if (i11 > length) {
                                    i11 = -1;
                                    break;
                                }
                                if (b7.length - i11 > 4) {
                                    int i12 = 0;
                                    while (true) {
                                        byte[] bArr4 = AbstractC0211d.f2328a;
                                        if (i12 >= 4) {
                                            break;
                                        }
                                        if (b7[i11 + i12] != bArr4[i12]) {
                                            break;
                                        }
                                        i12++;
                                    }
                                }
                                i11++;
                            }
                        } while (i11 != -1);
                        byte[][] bArr5 = new byte[arrayList2.size()][];
                        int i13 = 0;
                        while (i13 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList2.get(i13)).intValue();
                            int intValue2 = (i13 < arrayList2.size() + (-1) ? ((Integer) arrayList2.get(i13 + 1)).intValue() : b7.length) - intValue;
                            byte[] bArr6 = new byte[intValue2];
                            System.arraycopy(b7, intValue, bArr6, 0, intValue2);
                            bArr5[i13] = bArr6;
                            i13++;
                        }
                        bArr = bArr5;
                    } else {
                        if (b7[i10] != bArr3[i10]) {
                            break;
                        }
                        i10++;
                    }
                }
            }
            bArr = null;
            if (bArr == null) {
                arrayList.add(b7);
                return arrayList;
            }
            Collections.addAll(arrayList, bArr);
        }
        return arrayList;
    }

    @Override // a3.AbstractC1122d
    public final Object b() {
        return this.f19774e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    @Override // a3.AbstractC1122d
    public final void j(XmlPullParser xmlPullParser) {
        int i10;
        C5387m c5387m = new C5387m();
        String attributeValue = xmlPullParser.getAttributeValue(null, "FourCC");
        if (attributeValue == null) {
            throw new e("FourCC");
        }
        String str = (attributeValue.equalsIgnoreCase("H264") || attributeValue.equalsIgnoreCase("X264") || attributeValue.equalsIgnoreCase("AVC1") || attributeValue.equalsIgnoreCase("DAVC")) ? "video/avc" : (attributeValue.equalsIgnoreCase("AAC") || attributeValue.equalsIgnoreCase("AACL") || attributeValue.equalsIgnoreCase("AACH") || attributeValue.equalsIgnoreCase("AACP")) ? "audio/mp4a-latm" : (attributeValue.equalsIgnoreCase("TTML") || attributeValue.equalsIgnoreCase("DFXP")) ? "application/ttml+xml" : (attributeValue.equalsIgnoreCase(AudioSampleEntry.TYPE8) || attributeValue.equalsIgnoreCase(AC3SpecificBox.TYPE)) ? "audio/ac3" : (attributeValue.equalsIgnoreCase(AudioSampleEntry.TYPE9) || attributeValue.equalsIgnoreCase(EC3SpecificBox.TYPE)) ? "audio/eac3" : attributeValue.equalsIgnoreCase("dtsc") ? "audio/vnd.dts" : (attributeValue.equalsIgnoreCase(AudioSampleEntry.TYPE12) || attributeValue.equalsIgnoreCase(AudioSampleEntry.TYPE11)) ? "audio/vnd.dts.hd" : attributeValue.equalsIgnoreCase(AudioSampleEntry.TYPE13) ? "audio/vnd.dts.hd;profile=lbr" : attributeValue.equalsIgnoreCase("opus") ? "audio/opus" : null;
        int intValue = ((Integer) c("Type")).intValue();
        if (intValue == 2) {
            ArrayList m = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            c5387m.f58926l = E.p("video/mp4");
            c5387m.f58932t = AbstractC1122d.i(xmlPullParser, "MaxWidth");
            c5387m.u = AbstractC1122d.i(xmlPullParser, "MaxHeight");
            c5387m.f58928p = m;
        } else if (intValue == 1) {
            if (str == null) {
                str = "audio/mp4a-latm";
            }
            int i11 = AbstractC1122d.i(xmlPullParser, "Channels");
            int i12 = AbstractC1122d.i(xmlPullParser, "SamplingRate");
            ArrayList m6 = m(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
            boolean isEmpty = m6.isEmpty();
            ArrayList arrayList = m6;
            if (isEmpty) {
                arrayList = m6;
                if ("audio/mp4a-latm".equals(str)) {
                    arrayList = Collections.singletonList(AbstractC4010a.a(i12, i11));
                }
            }
            c5387m.f58926l = E.p("audio/mp4");
            c5387m.f58905E = i11;
            c5387m.f58906F = i12;
            c5387m.f58928p = arrayList;
        } else if (intValue == 3) {
            String str2 = (String) c("Subtype");
            if (str2 != null) {
                if (str2.equals("CAPT")) {
                    i10 = 64;
                } else if (str2.equals("DESC")) {
                    i10 = 1024;
                }
                c5387m.f58926l = E.p("application/mp4");
                c5387m.f58920f = i10;
            }
            i10 = 0;
            c5387m.f58926l = E.p("application/mp4");
            c5387m.f58920f = i10;
        } else {
            c5387m.f58926l = E.p("application/mp4");
        }
        c5387m.f58915a = xmlPullParser.getAttributeValue(null, "Index");
        c5387m.f58916b = (String) c("Name");
        c5387m.m = E.p(str);
        c5387m.f58922h = AbstractC1122d.i(xmlPullParser, "Bitrate");
        c5387m.f58918d = (String) c("Language");
        this.f19774e = new androidx.media3.common.b(c5387m);
    }
}
