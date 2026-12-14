package a3;

import java.util.ArrayList;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import z2.F;

/* loaded from: classes3.dex */
public final class i extends AbstractC1122d {

    /* renamed from: e, reason: collision with root package name */
    public final String f19783e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f19784f;

    /* renamed from: g, reason: collision with root package name */
    public int f19785g;

    /* renamed from: h, reason: collision with root package name */
    public String f19786h;

    /* renamed from: i, reason: collision with root package name */
    public long f19787i;

    /* renamed from: j, reason: collision with root package name */
    public String f19788j;

    /* renamed from: k, reason: collision with root package name */
    public String f19789k;

    /* renamed from: l, reason: collision with root package name */
    public int f19790l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f19791o;

    /* renamed from: p, reason: collision with root package name */
    public String f19792p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f19793q;

    /* renamed from: r, reason: collision with root package name */
    public long f19794r;

    public i(AbstractC1122d abstractC1122d, String str) {
        super(abstractC1122d, str, "StreamIndex");
        this.f19783e = str;
        this.f19784f = new LinkedList();
    }

    @Override // a3.AbstractC1122d
    public final void a(Object obj) {
        if (obj instanceof androidx.media3.common.b) {
            this.f19784f.add((androidx.media3.common.b) obj);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v0 a3.b, still in use, count: 2, list:
          (r3v0 a3.b) from 0x0082: MOVE (r26v0 a3.b) = (r3v0 a3.b)
          (r3v0 a3.b) from 0x004e: MOVE (r26v4 a3.b) = (r3v0 a3.b)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // a3.AbstractC1122d
    public final java.lang.Object b() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.i.b():java.lang.Object");
    }

    @Override // a3.AbstractC1122d
    public final boolean d(String str) {
        return "c".equals(str);
    }

    @Override // a3.AbstractC1122d
    public final void j(XmlPullParser xmlPullParser) {
        int i10 = 1;
        if (!"c".equals(xmlPullParser.getName())) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new e("Type");
            }
            if (!"audio".equalsIgnoreCase(attributeValue)) {
                if ("video".equalsIgnoreCase(attributeValue)) {
                    i10 = 2;
                } else {
                    if (!"text".equalsIgnoreCase(attributeValue)) {
                        throw F.b("Invalid key value[" + attributeValue + "]", null);
                    }
                    i10 = 3;
                }
            }
            this.f19785g = i10;
            l(Integer.valueOf(i10), "Type");
            if (this.f19785g == 3) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                if (attributeValue2 == null) {
                    throw new e("Subtype");
                }
                this.f19786h = attributeValue2;
            } else {
                this.f19786h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            l(this.f19786h, "Subtype");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
            this.f19788j = attributeValue3;
            l(attributeValue3, "Name");
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
            if (attributeValue4 == null) {
                throw new e("Url");
            }
            this.f19789k = attributeValue4;
            this.f19790l = AbstractC1122d.g(xmlPullParser, "MaxWidth");
            this.m = AbstractC1122d.g(xmlPullParser, "MaxHeight");
            this.n = AbstractC1122d.g(xmlPullParser, "DisplayWidth");
            this.f19791o = AbstractC1122d.g(xmlPullParser, "DisplayHeight");
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
            this.f19792p = attributeValue5;
            l(attributeValue5, "Language");
            long g8 = AbstractC1122d.g(xmlPullParser, "TimeScale");
            this.f19787i = g8;
            if (g8 == -1) {
                this.f19787i = ((Long) c("TimeScale")).longValue();
            }
            this.f19793q = new ArrayList();
            return;
        }
        int size = this.f19793q.size();
        long h6 = AbstractC1122d.h(xmlPullParser, "t", -9223372036854775807L);
        if (h6 == -9223372036854775807L) {
            if (size == 0) {
                h6 = 0;
            } else {
                if (this.f19794r == -1) {
                    throw F.b("Unable to infer start time", null);
                }
                h6 = this.f19794r + ((Long) this.f19793q.get(size - 1)).longValue();
            }
        }
        this.f19793q.add(Long.valueOf(h6));
        this.f19794r = AbstractC1122d.h(xmlPullParser, "d", -9223372036854775807L);
        long h10 = AbstractC1122d.h(xmlPullParser, "r", 1L);
        if (h10 > 1 && this.f19794r == -9223372036854775807L) {
            throw F.b("Repeated chunk with unspecified duration", null);
        }
        while (true) {
            long j10 = i10;
            if (j10 >= h10) {
                return;
            }
            this.f19793q.add(Long.valueOf((this.f19794r * j10) + h6));
            i10++;
        }
    }
}
