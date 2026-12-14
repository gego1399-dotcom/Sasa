package z2;

import android.net.Uri;
import java.util.List;
import nc.C4421w;

/* renamed from: z2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5390p {

    /* renamed from: a, reason: collision with root package name */
    public String f58940a;

    /* renamed from: b, reason: collision with root package name */
    public Uri f58941b;

    /* renamed from: c, reason: collision with root package name */
    public String f58942c;

    /* renamed from: d, reason: collision with root package name */
    public C5391q f58943d;

    /* renamed from: e, reason: collision with root package name */
    public C4421w f58944e;

    /* renamed from: f, reason: collision with root package name */
    public List f58945f;

    /* renamed from: g, reason: collision with root package name */
    public String f58946g;

    /* renamed from: h, reason: collision with root package name */
    public hd.J f58947h;

    /* renamed from: i, reason: collision with root package name */
    public long f58948i;

    /* renamed from: j, reason: collision with root package name */
    public C5373B f58949j;

    /* renamed from: k, reason: collision with root package name */
    public C5393t f58950k;

    /* renamed from: l, reason: collision with root package name */
    public C5396w f58951l;

    public final C5398y a() {
        C5395v c5395v;
        this.f58944e.getClass();
        Uri uri = this.f58941b;
        if (uri != null) {
            String str = this.f58942c;
            this.f58944e.getClass();
            c5395v = new C5395v(uri, str, null, this.f58945f, this.f58946g, this.f58947h, this.f58948i);
        } else {
            c5395v = null;
        }
        String str2 = this.f58940a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        C5391q c5391q = this.f58943d;
        c5391q.getClass();
        C5392s c5392s = new C5392s(c5391q);
        C5393t c5393t = this.f58950k;
        c5393t.getClass();
        C5394u c5394u = new C5394u(c5393t);
        C5373B c5373b = this.f58949j;
        if (c5373b == null) {
            c5373b = C5373B.f58735B;
        }
        return new C5398y(str3, c5392s, c5395v, c5394u, c5373b, this.f58951l);
    }
}
