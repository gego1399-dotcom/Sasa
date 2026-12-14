package z2;

import hd.l0;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public class V {

    /* renamed from: a, reason: collision with root package name */
    public int f58815a = Integer.MAX_VALUE;

    /* renamed from: b, reason: collision with root package name */
    public int f58816b = Integer.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f58817c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f58818d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f58819e = Integer.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public int f58820f = Integer.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    public boolean f58821g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f58822h = true;

    /* renamed from: i, reason: collision with root package name */
    public hd.J f58823i;

    /* renamed from: j, reason: collision with root package name */
    public hd.J f58824j;

    /* renamed from: k, reason: collision with root package name */
    public hd.J f58825k;

    /* renamed from: l, reason: collision with root package name */
    public hd.J f58826l;
    public hd.J m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f58827o;

    /* renamed from: p, reason: collision with root package name */
    public hd.J f58828p;

    /* renamed from: q, reason: collision with root package name */
    public U f58829q;

    /* renamed from: r, reason: collision with root package name */
    public hd.J f58830r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f58831s;

    /* renamed from: t, reason: collision with root package name */
    public hd.J f58832t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public HashMap f58833v;

    /* renamed from: w, reason: collision with root package name */
    public HashSet f58834w;

    public V() {
        hd.F f6 = hd.J.f46228b;
        l0 l0Var = l0.f46302e;
        this.f58823i = l0Var;
        this.f58824j = l0Var;
        this.f58825k = l0Var;
        this.f58826l = l0Var;
        this.m = l0Var;
        this.n = Integer.MAX_VALUE;
        this.f58827o = Integer.MAX_VALUE;
        this.f58828p = l0Var;
        this.f58829q = U.f58814a;
        this.f58830r = l0Var;
        this.f58831s = true;
        this.f58832t = l0Var;
        this.u = false;
        this.f58833v = new HashMap();
        this.f58834w = new HashSet();
    }

    public W a() {
        return new W(this);
    }

    public final void b(W w6) {
        this.f58815a = w6.f58835a;
        this.f58816b = w6.f58836b;
        this.f58817c = w6.f58837c;
        this.f58818d = w6.f58838d;
        this.f58819e = w6.f58839e;
        this.f58820f = w6.f58840f;
        this.f58821g = w6.f58841g;
        this.f58822h = w6.f58842h;
        this.f58824j = w6.f58844j;
        this.f58823i = w6.f58843i;
        this.f58825k = w6.f58845k;
        this.f58826l = w6.f58846l;
        this.m = w6.m;
        this.n = w6.n;
        this.f58827o = w6.f58847o;
        this.f58828p = w6.f58848p;
        this.f58829q = w6.f58849q;
        this.f58830r = w6.f58850r;
        this.f58831s = w6.f58852t;
        this.f58832t = w6.f58851s;
        this.u = w6.u;
        this.f58834w = new HashSet(w6.f58854w);
        this.f58833v = new HashMap(w6.f58853v);
    }

    public void c(int i10) {
        this.f58834w.add(Integer.valueOf(i10));
    }
}
