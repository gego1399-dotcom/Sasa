package a3;

import C2.P;
import P4.y;
import androidx.media3.common.DrmInitData;
import java.math.RoundingMode;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import z2.C5387m;
import z2.F;

/* loaded from: classes3.dex */
public final class h extends AbstractC1122d {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f19775e;

    /* renamed from: f, reason: collision with root package name */
    public int f19776f;

    /* renamed from: g, reason: collision with root package name */
    public int f19777g;

    /* renamed from: h, reason: collision with root package name */
    public long f19778h;

    /* renamed from: i, reason: collision with root package name */
    public long f19779i;

    /* renamed from: j, reason: collision with root package name */
    public long f19780j;

    /* renamed from: k, reason: collision with root package name */
    public int f19781k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f19782l;
    public C1119a m;

    public h(String str) {
        super(null, str, "SmoothStreamingMedia");
        this.f19781k = -1;
        this.m = null;
        this.f19775e = new LinkedList();
    }

    @Override // a3.AbstractC1122d
    public final void a(Object obj) {
        if (obj instanceof C1120b) {
            this.f19775e.add((C1120b) obj);
        } else if (obj instanceof C1119a) {
            y.x(this.m == null);
            this.m = (C1119a) obj;
        }
    }

    @Override // a3.AbstractC1122d
    public final Object b() {
        C1119a c1119a;
        long Z10;
        LinkedList linkedList = this.f19775e;
        int size = linkedList.size();
        C1120b[] c1120bArr = new C1120b[size];
        linkedList.toArray(c1120bArr);
        C1119a c1119a2 = this.m;
        if (c1119a2 != null) {
            DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(c1119a2.f19742a, null, "video/mp4", c1119a2.f19743b));
            for (int i10 = 0; i10 < size; i10++) {
                C1120b c1120b = c1120bArr[i10];
                int i11 = c1120b.f19745a;
                if (i11 == 2 || i11 == 1) {
                    androidx.media3.common.b[] bVarArr = c1120b.f19754j;
                    for (int i12 = 0; i12 < bVarArr.length; i12++) {
                        C5387m a2 = bVarArr[i12].a();
                        a2.f58929q = drmInitData;
                        bVarArr[i12] = new androidx.media3.common.b(a2);
                    }
                }
            }
        }
        int i13 = this.f19776f;
        int i14 = this.f19777g;
        long j10 = this.f19778h;
        long j11 = this.f19779i;
        long j12 = this.f19780j;
        int i15 = this.f19781k;
        boolean z5 = this.f19782l;
        C1119a c1119a3 = this.m;
        long j13 = -9223372036854775807L;
        if (j11 == 0) {
            c1119a = c1119a3;
            Z10 = -9223372036854775807L;
        } else {
            String str = P.f2293a;
            c1119a = c1119a3;
            Z10 = P.Z(j11, 1000000L, j10, RoundingMode.DOWN);
        }
        if (j12 != 0) {
            String str2 = P.f2293a;
            j13 = P.Z(j12, 1000000L, j10, RoundingMode.DOWN);
        }
        return new C1121c(i13, i14, Z10, j13, i15, z5, c1119a, c1120bArr);
    }

    @Override // a3.AbstractC1122d
    public final void j(XmlPullParser xmlPullParser) {
        this.f19776f = AbstractC1122d.i(xmlPullParser, "MajorVersion");
        this.f19777g = AbstractC1122d.i(xmlPullParser, "MinorVersion");
        this.f19778h = AbstractC1122d.h(xmlPullParser, "TimeScale", 10000000L);
        String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
        if (attributeValue == null) {
            throw new e("Duration");
        }
        try {
            this.f19779i = Long.parseLong(attributeValue);
            this.f19780j = AbstractC1122d.h(xmlPullParser, "DVRWindowLength", 0L);
            this.f19781k = AbstractC1122d.g(xmlPullParser, "LookaheadCount");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
            this.f19782l = attributeValue2 != null ? Boolean.parseBoolean(attributeValue2) : false;
            l(Long.valueOf(this.f19778h), "TimeScale");
        } catch (NumberFormatException e10) {
            throw F.b(null, e10);
        }
    }
}
