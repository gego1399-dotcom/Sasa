package I;

import R1.C0761i;
import R1.H0;
import android.view.View;
import com.talabat.R;
import java.util.WeakHashMap;
import y.C5253K;

/* loaded from: classes3.dex */
public final class q0 {

    /* renamed from: v, reason: collision with root package name */
    public static final WeakHashMap f6868v = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final C0458a f6869a = C0460c.b(4, "captionBar");

    /* renamed from: b, reason: collision with root package name */
    public final C0458a f6870b;

    /* renamed from: c, reason: collision with root package name */
    public final C0458a f6871c;

    /* renamed from: d, reason: collision with root package name */
    public final C0458a f6872d;

    /* renamed from: e, reason: collision with root package name */
    public final C0458a f6873e;

    /* renamed from: f, reason: collision with root package name */
    public final C0458a f6874f;

    /* renamed from: g, reason: collision with root package name */
    public final C0458a f6875g;

    /* renamed from: h, reason: collision with root package name */
    public final C0458a f6876h;

    /* renamed from: i, reason: collision with root package name */
    public final C0458a f6877i;

    /* renamed from: j, reason: collision with root package name */
    public final o0 f6878j;

    /* renamed from: k, reason: collision with root package name */
    public final m0 f6879k;

    /* renamed from: l, reason: collision with root package name */
    public final o0 f6880l;
    public final o0 m;
    public final o0 n;

    /* renamed from: o, reason: collision with root package name */
    public final o0 f6881o;

    /* renamed from: p, reason: collision with root package name */
    public final o0 f6882p;

    /* renamed from: q, reason: collision with root package name */
    public final o0 f6883q;

    /* renamed from: r, reason: collision with root package name */
    public final o0 f6884r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f6885s;

    /* renamed from: t, reason: collision with root package name */
    public int f6886t;
    public final P u;

    public q0(View view) {
        C0458a b7 = C0460c.b(128, "displayCutout");
        this.f6870b = b7;
        C0458a b8 = C0460c.b(8, "ime");
        this.f6871c = b8;
        C0458a b10 = C0460c.b(32, "mandatorySystemGestures");
        this.f6872d = b10;
        this.f6873e = C0460c.b(2, "navigationBars");
        this.f6874f = C0460c.b(1, "statusBars");
        C0458a b11 = C0460c.b(519, "systemBars");
        this.f6875g = b11;
        C0458a b12 = C0460c.b(16, "systemGestures");
        this.f6876h = b12;
        C0458a b13 = C0460c.b(64, "tappableElement");
        this.f6877i = b13;
        o0 o0Var = new o0(new U(0, 0, 0, 0), "waterfall");
        this.f6878j = o0Var;
        this.f6879k = new m0(new m0(b11, b8), b7);
        new m0(new m0(new m0(b13, b10), b12), o0Var);
        this.f6880l = C0460c.d(4, "captionBarIgnoringVisibility");
        this.m = C0460c.d(2, "navigationBarsIgnoringVisibility");
        this.n = C0460c.d(1, "statusBarsIgnoringVisibility");
        this.f6881o = C0460c.d(519, "systemBarsIgnoringVisibility");
        this.f6882p = C0460c.d(64, "tappableElementIgnoringVisibility");
        this.f6883q = C0460c.d(8, "imeAnimationTarget");
        this.f6884r = C0460c.d(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f6885s = bool != null ? bool.booleanValue() : false;
        this.u = new P(this);
    }

    public static void a(q0 q0Var, H0 h02) {
        boolean z5 = false;
        q0Var.f6869a.f(h02, 0);
        q0Var.f6871c.f(h02, 0);
        q0Var.f6870b.f(h02, 0);
        q0Var.f6873e.f(h02, 0);
        q0Var.f6874f.f(h02, 0);
        q0Var.f6875g.f(h02, 0);
        q0Var.f6876h.f(h02, 0);
        q0Var.f6877i.f(h02, 0);
        q0Var.f6872d.f(h02, 0);
        q0Var.f6880l.f(AbstractC0461d.i(h02.f13098a.j(4)));
        q0Var.m.f(AbstractC0461d.i(h02.f13098a.j(2)));
        q0Var.n.f(AbstractC0461d.i(h02.f13098a.j(1)));
        q0Var.f6881o.f(AbstractC0461d.i(h02.f13098a.j(519)));
        q0Var.f6882p.f(AbstractC0461d.i(h02.f13098a.j(64)));
        C0761i h6 = h02.f13098a.h();
        if (h6 != null) {
            q0Var.f6878j.f(AbstractC0461d.i(h6.e()));
        }
        synchronized (r0.n.f54460c) {
            C5253K c5253k = r0.n.f54467j.f54432h;
            if (c5253k != null) {
                if (c5253k.h()) {
                    z5 = true;
                }
            }
        }
        if (z5) {
            r0.n.a();
        }
    }
}
