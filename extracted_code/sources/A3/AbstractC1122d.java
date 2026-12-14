package a3;

import android.util.Pair;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import z2.F;

/* renamed from: a3.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1122d {

    /* renamed from: a, reason: collision with root package name */
    public final String f19767a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19768b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC1122d f19769c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f19770d = new LinkedList();

    public AbstractC1122d(AbstractC1122d abstractC1122d, String str, String str2) {
        this.f19769c = abstractC1122d;
        this.f19767a = str;
        this.f19768b = str2;
    }

    public static int g(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return -1;
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e10) {
            throw F.b(null, e10);
        }
    }

    public static long h(XmlPullParser xmlPullParser, String str, long j10) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j10;
        }
        try {
            return Long.parseLong(attributeValue);
        } catch (NumberFormatException e10) {
            throw F.b(null, e10);
        }
    }

    public static int i(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            throw new e(str);
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e10) {
            throw F.b(null, e10);
        }
    }

    public void a(Object obj) {
    }

    public abstract Object b();

    public final Object c(String str) {
        int i10 = 0;
        while (true) {
            LinkedList linkedList = this.f19770d;
            if (i10 >= linkedList.size()) {
                AbstractC1122d abstractC1122d = this.f19769c;
                if (abstractC1122d == null) {
                    return null;
                }
                return abstractC1122d.c(str);
            }
            Pair pair = (Pair) linkedList.get(i10);
            if (((String) pair.first).equals(str)) {
                return pair.second;
            }
            i10++;
        }
    }

    public boolean d(String str) {
        return false;
    }

    public final Object e(XmlPullParser xmlPullParser) {
        boolean z5 = false;
        int i10 = 0;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            AbstractC1122d abstractC1122d = null;
            if (eventType == 1) {
                return null;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (this.f19768b.equals(name)) {
                    j(xmlPullParser);
                    z5 = true;
                } else if (z5) {
                    if (i10 > 0) {
                        i10++;
                    } else if (d(name)) {
                        j(xmlPullParser);
                    } else {
                        boolean equals = "QualityLevel".equals(name);
                        String str = this.f19767a;
                        if (equals) {
                            abstractC1122d = new g(this, str, "QualityLevel");
                        } else if ("Protection".equals(name)) {
                            abstractC1122d = new f(this, str, "Protection");
                        } else if ("StreamIndex".equals(name)) {
                            abstractC1122d = new i(this, str);
                        }
                        if (abstractC1122d == null) {
                            i10 = 1;
                        } else {
                            a(abstractC1122d.e(xmlPullParser));
                        }
                    }
                }
            } else if (eventType != 3) {
                if (eventType == 4 && z5 && i10 == 0) {
                    k(xmlPullParser);
                }
            } else if (!z5) {
                continue;
            } else if (i10 > 0) {
                i10--;
            } else {
                String name2 = xmlPullParser.getName();
                f(xmlPullParser);
                if (!d(name2)) {
                    return b();
                }
            }
            xmlPullParser.next();
        }
    }

    public void f(XmlPullParser xmlPullParser) {
    }

    public abstract void j(XmlPullParser xmlPullParser);

    public void k(XmlPullParser xmlPullParser) {
    }

    public final void l(Object obj, String str) {
        this.f19770d.add(Pair.create(str, obj));
    }
}
