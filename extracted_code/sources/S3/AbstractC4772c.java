package s3;

import C2.AbstractC0209b;
import F.S0;
import hd.E;
import hd.J;
import hd.l0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import z2.F;

/* renamed from: s3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4772c {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f54739a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f54740b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f54741c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if (str.contains(f54739a[i10] + "=\"1\"")) {
                return true;
            }
        }
        return false;
    }

    public static S0 b(String str) {
        try {
            return c(str);
        } catch (NumberFormatException | XmlPullParserException | F unused) {
            AbstractC0209b.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r6 == (-1)) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static F.S0 c(java.lang.String r19) {
        /*
            org.xmlpull.v1.XmlPullParserFactory r0 = org.xmlpull.v1.XmlPullParserFactory.newInstance()
            org.xmlpull.v1.XmlPullParser r0 = r0.newPullParser()
            java.io.StringReader r1 = new java.io.StringReader
            r2 = r19
            r1.<init>(r2)
            r0.setInput(r1)
            r0.next()
            java.lang.String r1 = "x:xmpmeta"
            boolean r2 = im.c.F(r0, r1)
            r3 = 0
            if (r2 == 0) goto Ld1
            hd.F r2 = hd.J.f46228b
            hd.l0 r2 = hd.l0.f46302e
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = r4
        L28:
            r0.next()
            java.lang.String r8 = "rdf:Description"
            boolean r8 = im.c.F(r0, r8)
            if (r8 == 0) goto L9b
            r2 = 0
            r6 = r2
        L35:
            r7 = 4
            if (r6 >= r7) goto Lc8
            java.lang.String[] r8 = s3.AbstractC4772c.f54739a
            r8 = r8[r6]
            java.lang.String r8 = im.c.w(r0, r8)
            if (r8 == 0) goto L98
            int r6 = java.lang.Integer.parseInt(r8)
            r8 = 1
            if (r6 != r8) goto Lc8
            r6 = r2
        L4a:
            if (r6 >= r7) goto L60
            java.lang.String[] r8 = s3.AbstractC4772c.f54740b
            r8 = r8[r6]
            java.lang.String r8 = im.c.w(r0, r8)
            if (r8 == 0) goto L62
            long r6 = java.lang.Long.parseLong(r8)
            r8 = -1
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 != 0) goto L65
        L60:
            r6 = r4
            goto L65
        L62:
            int r6 = r6 + 1
            goto L4a
        L65:
            r8 = 2
            if (r2 >= r8) goto L93
            java.lang.String[] r8 = s3.AbstractC4772c.f54741c
            r8 = r8[r2]
            java.lang.String r8 = im.c.w(r0, r8)
            if (r8 == 0) goto L90
            long r11 = java.lang.Long.parseLong(r8)
            s3.b r13 = new s3.b
            r15 = 0
            r17 = 0
            java.lang.String r14 = "image/jpeg"
            r13.<init>(r14, r15, r17)
            r2 = r13
            s3.b r9 = new s3.b
            java.lang.String r10 = "video/mp4"
            r13 = 0
            r9.<init>(r10, r11, r13)
            hd.l0 r2 = hd.J.I(r2, r9)
            goto Lbc
        L90:
            int r2 = r2 + 1
            goto L65
        L93:
            hd.F r2 = hd.J.f46228b
            hd.l0 r2 = hd.l0.f46302e
            goto Lbc
        L98:
            int r6 = r6 + 1
            goto L35
        L9b:
            java.lang.String r8 = "Container:Directory"
            boolean r8 = im.c.F(r0, r8)
            if (r8 == 0) goto Lac
            java.lang.String r2 = "Container"
            java.lang.String r8 = "Item"
            hd.l0 r2 = d(r0, r2, r8)
            goto Lbc
        Lac:
            java.lang.String r8 = "GContainer:Directory"
            boolean r8 = im.c.F(r0, r8)
            if (r8 == 0) goto Lbc
            java.lang.String r2 = "GContainer"
            java.lang.String r8 = "GContainerItem"
            hd.l0 r2 = d(r0, r2, r8)
        Lbc:
            boolean r8 = im.c.C(r0, r1)
            if (r8 == 0) goto L28
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lc9
        Lc8:
            return r3
        Lc9:
            F.S0 r0 = new F.S0
            r1 = 8
            r0.<init>(r6, r2, r1)
            return r0
        Ld1:
            java.lang.String r0 = "Couldn't find xmp metadata"
            z2.F r0 = z2.F.a(r3, r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s3.AbstractC4772c.c(java.lang.String):F.S0");
    }

    public static l0 d(XmlPullParser xmlPullParser, String str, String str2) {
        E z5 = J.z();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (im.c.F(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String w6 = im.c.w(xmlPullParser, concat3);
                String w10 = im.c.w(xmlPullParser, concat4);
                String w11 = im.c.w(xmlPullParser, concat5);
                String w12 = im.c.w(xmlPullParser, concat6);
                if (w6 == null || w10 == null) {
                    return l0.f46302e;
                }
                z5.b(new C4771b(w6, w11 != null ? Long.parseLong(w11) : 0L, w12 != null ? Long.parseLong(w12) : 0L));
            }
        } while (!im.c.C(xmlPullParser, concat2));
        return z5.g();
    }
}
