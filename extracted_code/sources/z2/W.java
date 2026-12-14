package z2;

import hd.AbstractC3588u;

/* loaded from: classes.dex */
public class W {

    /* renamed from: a, reason: collision with root package name */
    public final int f58835a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58836b;

    /* renamed from: c, reason: collision with root package name */
    public final int f58837c;

    /* renamed from: d, reason: collision with root package name */
    public final int f58838d;

    /* renamed from: e, reason: collision with root package name */
    public final int f58839e;

    /* renamed from: f, reason: collision with root package name */
    public final int f58840f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f58841g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f58842h;

    /* renamed from: i, reason: collision with root package name */
    public final hd.J f58843i;

    /* renamed from: j, reason: collision with root package name */
    public final hd.J f58844j;

    /* renamed from: k, reason: collision with root package name */
    public final hd.J f58845k;

    /* renamed from: l, reason: collision with root package name */
    public final hd.J f58846l;
    public final hd.J m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final int f58847o;

    /* renamed from: p, reason: collision with root package name */
    public final hd.J f58848p;

    /* renamed from: q, reason: collision with root package name */
    public final U f58849q;

    /* renamed from: r, reason: collision with root package name */
    public final hd.J f58850r;

    /* renamed from: s, reason: collision with root package name */
    public final hd.J f58851s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f58852t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final hd.N f58853v;

    /* renamed from: w, reason: collision with root package name */
    public final hd.S f58854w;

    static {
        new W(new V());
        C2.P.L(1);
        C2.P.L(2);
        C2.P.L(3);
        C2.P.L(4);
        j0.f.q(5, 6, 7, 8, 9);
        j0.f.q(10, 11, 12, 13, 14);
        j0.f.q(15, 16, 17, 18, 19);
        j0.f.q(20, 21, 22, 23, 24);
        j0.f.q(25, 26, 27, 28, 29);
        j0.f.q(30, 31, 32, 33, 34);
        C2.P.L(35);
        C2.P.L(36);
        C2.P.L(37);
        C2.P.L(38);
    }

    public W(V v10) {
        this.f58835a = v10.f58815a;
        this.f58836b = v10.f58816b;
        this.f58837c = v10.f58817c;
        this.f58838d = v10.f58818d;
        this.f58839e = v10.f58819e;
        this.f58840f = v10.f58820f;
        this.f58841g = v10.f58821g;
        this.f58842h = v10.f58822h;
        this.f58843i = v10.f58823i;
        this.f58844j = v10.f58824j;
        this.f58845k = v10.f58825k;
        this.f58846l = v10.f58826l;
        this.n = v10.n;
        this.m = v10.m;
        this.f58847o = v10.f58827o;
        this.f58848p = v10.f58828p;
        this.f58849q = v10.f58829q;
        this.f58850r = v10.f58830r;
        this.f58852t = v10.f58831s;
        this.f58851s = v10.f58832t;
        this.u = v10.u;
        this.f58853v = hd.N.b(v10.f58833v);
        this.f58854w = hd.S.A(v10.f58834w);
    }

    public V a() {
        V v10 = new V();
        v10.b(this);
        return v10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        W w6 = (W) obj;
        if (this.f58835a != w6.f58835a || this.f58836b != w6.f58836b || this.f58837c != w6.f58837c || this.f58838d != w6.f58838d || this.f58842h != w6.f58842h || this.f58839e != w6.f58839e || this.f58840f != w6.f58840f || this.f58841g != w6.f58841g || !this.f58843i.equals(w6.f58843i) || !this.f58844j.equals(w6.f58844j) || !this.f58845k.equals(w6.f58845k) || !this.f58846l.equals(w6.f58846l) || this.n != w6.n || !this.m.equals(w6.m) || this.f58847o != w6.f58847o || !this.f58848p.equals(w6.f58848p) || !this.f58849q.equals(w6.f58849q) || !this.f58851s.equals(w6.f58851s) || !this.f58850r.equals(w6.f58850r) || this.f58852t != w6.f58852t || this.u != w6.u) {
            return false;
        }
        hd.N n = w6.f58853v;
        hd.N n3 = this.f58853v;
        n3.getClass();
        return AbstractC3588u.f(n, n3) && this.f58854w.equals(w6.f58854w);
    }

    public int hashCode() {
        int hashCode = (this.f58848p.hashCode() + ((((this.m.hashCode() + ((((this.f58846l.hashCode() + ((this.f58845k.hashCode() + ((this.f58844j.hashCode() + ((this.f58843i.hashCode() + ((((((((((((((((this.f58835a + 31) * 31) + this.f58836b) * 31) + this.f58837c) * 31) + this.f58838d) * 28629151) + (this.f58842h ? 1 : 0)) * 31) + this.f58839e) * 31) + this.f58840f) * 31) + (this.f58841g ? 1 : 0)) * 31)) * 31)) * 31)) * 961)) * 961) + this.n) * 31)) * 31) + this.f58847o) * 31)) * 31;
        this.f58849q.getClass();
        return this.f58854w.hashCode() + ((this.f58853v.hashCode() + ((((this.f58851s.hashCode() + ((((this.f58850r.hashCode() + ((hashCode + 29791) * 961)) * 961) + (this.f58852t ? 1 : 0)) * 31)) * 28629151) + (this.u ? 1 : 0)) * 31)) * 31);
    }
}
