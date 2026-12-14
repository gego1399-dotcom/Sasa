package hb;

import Rh.C;
import android.content.Context;
import android.net.ConnectivityManager;
import ib.AbstractC3712B;
import ib.AbstractC3713C;
import ib.AbstractC3714D;
import ib.AbstractC3715E;
import ib.AbstractC3716F;
import ib.AbstractC3717G;
import ib.AbstractC3720J;
import ib.AbstractC3722a;
import ib.AbstractC3745x;
import ib.AbstractC3747z;
import ib.C3723b;
import ib.C3724c;
import ib.C3725d;
import ib.C3726e;
import ib.C3727f;
import ib.C3728g;
import ib.C3729h;
import ib.C3730i;
import ib.C3731j;
import ib.C3732k;
import ib.C3733l;
import ib.C3734m;
import ib.C3735n;
import ib.C3736o;
import ib.C3737p;
import ib.C3739r;
import ib.C3740s;
import ib.C3741t;
import ib.C3742u;
import ib.C3744w;
import java.net.MalformedURLException;
import java.net.URL;
import kb.InterfaceC4031f;
import nc.J0;
import ue.d;

/* loaded from: classes.dex */
public final class b implements InterfaceC4031f {

    /* renamed from: a, reason: collision with root package name */
    public final J0 f46204a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f46205b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f46206c;

    /* renamed from: d, reason: collision with root package name */
    public final URL f46207d;

    /* renamed from: e, reason: collision with root package name */
    public final tb.a f46208e;

    /* renamed from: f, reason: collision with root package name */
    public final tb.a f46209f;

    /* renamed from: g, reason: collision with root package name */
    public final int f46210g;

    public b(Context context, tb.a aVar, tb.a aVar2) {
        d dVar = new d();
        C3724c c3724c = C3724c.f47038a;
        dVar.a(AbstractC3745x.class, c3724c);
        dVar.a(C3734m.class, c3724c);
        C3731j c3731j = C3731j.f47063a;
        dVar.a(AbstractC3717G.class, c3731j);
        dVar.a(C3742u.class, c3731j);
        C3725d c3725d = C3725d.f47040a;
        dVar.a(AbstractC3747z.class, c3725d);
        dVar.a(C3735n.class, c3725d);
        C3723b c3723b = C3723b.f47026a;
        dVar.a(AbstractC3722a.class, c3723b);
        dVar.a(C3733l.class, c3723b);
        C3730i c3730i = C3730i.f47053a;
        dVar.a(AbstractC3716F.class, c3730i);
        dVar.a(C3741t.class, c3730i);
        C3726e c3726e = C3726e.f47043a;
        dVar.a(AbstractC3712B.class, c3726e);
        dVar.a(C3736o.class, c3726e);
        C3729h c3729h = C3729h.f47051a;
        dVar.a(AbstractC3715E.class, c3729h);
        dVar.a(C3740s.class, c3729h);
        C3728g c3728g = C3728g.f47049a;
        dVar.a(AbstractC3714D.class, c3728g);
        dVar.a(C3739r.class, c3728g);
        C3732k c3732k = C3732k.f47071a;
        dVar.a(AbstractC3720J.class, c3732k);
        dVar.a(C3744w.class, c3732k);
        C3727f c3727f = C3727f.f47046a;
        dVar.a(AbstractC3713C.class, c3727f);
        dVar.a(C3737p.class, c3727f);
        dVar.f55487d = true;
        this.f46204a = new J0(13, dVar);
        this.f46206c = context;
        this.f46205b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f46207d = b(a.f46198c);
        this.f46208e = aVar2;
        this.f46209f = aVar;
        this.f46210g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(C.p("Invalid url: ", str), e10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        if (((ib.EnumC3718H) ib.EnumC3718H.f47018a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final jb.h a(jb.h r7) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb.b.a(jb.h):jb.h");
    }
}
