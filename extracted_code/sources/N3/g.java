package N3;

import android.text.Layout;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public String f10541a;

    /* renamed from: b, reason: collision with root package name */
    public int f10542b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10543c;

    /* renamed from: d, reason: collision with root package name */
    public int f10544d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10545e;

    /* renamed from: k, reason: collision with root package name */
    public float f10551k;

    /* renamed from: l, reason: collision with root package name */
    public String f10552l;

    /* renamed from: o, reason: collision with root package name */
    public Layout.Alignment f10553o;

    /* renamed from: p, reason: collision with root package name */
    public Layout.Alignment f10554p;

    /* renamed from: r, reason: collision with root package name */
    public b f10556r;

    /* renamed from: t, reason: collision with root package name */
    public String f10558t;
    public String u;

    /* renamed from: f, reason: collision with root package name */
    public int f10546f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f10547g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f10548h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f10549i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f10550j = -1;
    public int m = -1;
    public int n = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f10555q = -1;

    /* renamed from: s, reason: collision with root package name */
    public float f10557s = Float.MAX_VALUE;

    public final void a(g gVar) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f10543c && gVar.f10543c) {
                this.f10542b = gVar.f10542b;
                this.f10543c = true;
            }
            if (this.f10548h == -1) {
                this.f10548h = gVar.f10548h;
            }
            if (this.f10549i == -1) {
                this.f10549i = gVar.f10549i;
            }
            if (this.f10541a == null && (str = gVar.f10541a) != null) {
                this.f10541a = str;
            }
            if (this.f10546f == -1) {
                this.f10546f = gVar.f10546f;
            }
            if (this.f10547g == -1) {
                this.f10547g = gVar.f10547g;
            }
            if (this.n == -1) {
                this.n = gVar.n;
            }
            if (this.f10553o == null && (alignment2 = gVar.f10553o) != null) {
                this.f10553o = alignment2;
            }
            if (this.f10554p == null && (alignment = gVar.f10554p) != null) {
                this.f10554p = alignment;
            }
            if (this.f10555q == -1) {
                this.f10555q = gVar.f10555q;
            }
            if (this.f10550j == -1) {
                this.f10550j = gVar.f10550j;
                this.f10551k = gVar.f10551k;
            }
            if (this.f10556r == null) {
                this.f10556r = gVar.f10556r;
            }
            if (this.f10557s == Float.MAX_VALUE) {
                this.f10557s = gVar.f10557s;
            }
            if (this.f10558t == null) {
                this.f10558t = gVar.f10558t;
            }
            if (this.u == null) {
                this.u = gVar.u;
            }
            if (!this.f10545e && gVar.f10545e) {
                this.f10544d = gVar.f10544d;
                this.f10545e = true;
            }
            if (this.m != -1 || (i10 = gVar.m) == -1) {
                return;
            }
            this.m = i10;
        }
    }
}
