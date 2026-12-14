package z2;

import android.net.Uri;
import hd.l0;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import nc.C4421w;

/* renamed from: z2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5398y {

    /* renamed from: a, reason: collision with root package name */
    public final String f58971a;

    /* renamed from: b, reason: collision with root package name */
    public final C5395v f58972b;

    /* renamed from: c, reason: collision with root package name */
    public final C5394u f58973c;

    /* renamed from: d, reason: collision with root package name */
    public final C5373B f58974d;

    /* renamed from: e, reason: collision with root package name */
    public final C5392s f58975e;

    /* renamed from: f, reason: collision with root package name */
    public final C5396w f58976f;

    static {
        C5391q c5391q = new C5391q();
        hd.F f6 = hd.J.f46228b;
        l0 l0Var = l0.f46302e;
        List list = Collections.EMPTY_LIST;
        l0 l0Var2 = l0.f46302e;
        C5393t c5393t = new C5393t();
        C5396w c5396w = C5396w.f58970a;
        c5391q.a();
        c5393t.a();
        C5373B c5373b = C5373B.f58735B;
        j0.f.q(0, 1, 2, 3, 4);
        C2.P.L(5);
    }

    public C5398y(String str, C5392s c5392s, C5395v c5395v, C5394u c5394u, C5373B c5373b, C5396w c5396w) {
        this.f58971a = str;
        this.f58972b = c5395v;
        this.f58973c = c5394u;
        this.f58974d = c5373b;
        this.f58975e = c5392s;
        this.f58976f = c5396w;
    }

    public static C5398y b(Uri uri) {
        C5391q c5391q = new C5391q();
        hd.F f6 = hd.J.f46228b;
        l0 l0Var = l0.f46302e;
        List list = Collections.EMPTY_LIST;
        l0 l0Var2 = l0.f46302e;
        C5393t c5393t = new C5393t();
        return new C5398y("", new C5392s(c5391q), uri != null ? new C5395v(uri, null, null, list, null, l0Var2, -9223372036854775807L) : null, new C5394u(c5393t), C5373B.f58735B, C5396w.f58970a);
    }

    public final C5390p a() {
        C5390p c5390p = new C5390p();
        c5390p.f58943d = new C5391q();
        c5390p.f58944e = new C4421w();
        c5390p.f58945f = Collections.EMPTY_LIST;
        c5390p.f58947h = l0.f46302e;
        c5390p.f58950k = new C5393t();
        c5390p.f58951l = C5396w.f58970a;
        c5390p.f58948i = -9223372036854775807L;
        C5391q c5391q = new C5391q();
        c5391q.f58952a = this.f58975e.f58953a;
        c5390p.f58943d = c5391q;
        c5390p.f58940a = this.f58971a;
        c5390p.f58949j = this.f58974d;
        c5390p.f58950k = this.f58973c.a();
        c5390p.f58951l = this.f58976f;
        C5395v c5395v = this.f58972b;
        if (c5395v != null) {
            c5390p.f58946g = c5395v.f58967d;
            c5390p.f58942c = c5395v.f58965b;
            c5390p.f58941b = c5395v.f58964a;
            c5390p.f58945f = c5395v.f58966c;
            c5390p.f58947h = c5395v.f58968e;
            c5390p.f58944e = new C4421w();
            c5390p.f58948i = c5395v.f58969f;
        }
        return c5390p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5398y)) {
            return false;
        }
        C5398y c5398y = (C5398y) obj;
        return Objects.equals(this.f58971a, c5398y.f58971a) && this.f58975e.equals(c5398y.f58975e) && Objects.equals(this.f58972b, c5398y.f58972b) && this.f58973c.equals(c5398y.f58973c) && Objects.equals(this.f58974d, c5398y.f58974d) && Objects.equals(this.f58976f, c5398y.f58976f);
    }

    public final int hashCode() {
        int hashCode = this.f58971a.hashCode() * 31;
        C5395v c5395v = this.f58972b;
        int hashCode2 = (this.f58974d.hashCode() + ((this.f58975e.hashCode() + ((this.f58973c.hashCode() + ((hashCode + (c5395v != null ? c5395v.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f58976f.getClass();
        return hashCode2;
    }
}
