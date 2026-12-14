package hi;

import F2.InterfaceC0374g;
import android.content.Context;
import android.net.Uri;
import c3.C1572p;
import c3.InterfaceC1549B;
import g0.AbstractC3328c;
import hd.l0;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import nc.C4421w;
import z2.C5373B;
import z2.C5391q;
import z2.C5392s;
import z2.C5393t;
import z2.C5394u;
import z2.C5395v;
import z2.C5396w;
import z2.C5398y;

/* renamed from: hi.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3603c extends s {

    /* renamed from: b, reason: collision with root package name */
    public final int f46392b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f46393c;

    public C3603c(String str, int i10, HashMap hashMap) {
        super(str, 0);
        this.f46392b = i10;
        this.f46393c = hashMap;
    }

    @Override // hi.s
    public final C5398y d() {
        C5391q c5391q = new C5391q();
        new C4421w();
        List list = Collections.EMPTY_LIST;
        l0 l0Var = l0.f46302e;
        C5393t c5393t = new C5393t();
        C5396w c5396w = C5396w.f58970a;
        String str = this.f46426a;
        Uri parse = str == null ? null : Uri.parse(str);
        int d7 = AbstractC3328c.d(this.f46392b);
        String str2 = d7 != 1 ? d7 != 2 ? d7 != 3 ? null : "application/x-mpegURL" : "application/dash+xml" : "application/vnd.ms-sstr+xml";
        if (str2 == null) {
            str2 = null;
        }
        return new C5398y("", new C5392s(c5391q), parse != null ? new C5395v(parse, str2, null, list, null, l0Var, -9223372036854775807L) : null, new C5394u(c5393t), C5373B.f58735B, c5396w);
    }

    @Override // hi.s
    public final InterfaceC1549B e(Context context) {
        F2.o oVar = new F2.o();
        HashMap hashMap = this.f46393c;
        oVar.f4865b = (hashMap.isEmpty() || !hashMap.containsKey("User-Agent")) ? "ExoPlayer" : (String) hashMap.get("User-Agent");
        oVar.f4868e = true;
        if (!hashMap.isEmpty()) {
            oVar.b(hashMap);
        }
        F2.m mVar = new F2.m(context, oVar);
        C1572p c1572p = new C1572p(context);
        c1572p.f23497b = mVar;
        Ih.d dVar = c1572p.f23496a;
        if (mVar != ((InterfaceC0374g) dVar.f8112e)) {
            dVar.f8112e = mVar;
            ((HashMap) dVar.f8109b).clear();
            ((HashMap) dVar.f8110c).clear();
        }
        return c1572p;
    }
}
