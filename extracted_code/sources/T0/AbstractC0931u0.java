package T0;

import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function2;
import oi.C4529e;

/* renamed from: T0.u0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0931u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0.P0 f15462a = new h0.P0(O.f15281j);

    /* renamed from: b, reason: collision with root package name */
    public static final h0.P0 f15463b = new h0.P0(O.f15282k);

    /* renamed from: c, reason: collision with root package name */
    public static final h0.P0 f15464c = new h0.P0(O.m);

    /* renamed from: d, reason: collision with root package name */
    public static final h0.P0 f15465d = new h0.P0(O.f15283l);

    /* renamed from: e, reason: collision with root package name */
    public static final h0.P0 f15466e = new h0.P0(O.f15284o);

    /* renamed from: f, reason: collision with root package name */
    public static final h0.P0 f15467f = new h0.P0(O.n);

    /* renamed from: g, reason: collision with root package name */
    public static final h0.P0 f15468g = new h0.P0(O.u);

    /* renamed from: h, reason: collision with root package name */
    public static final h0.P0 f15469h = new h0.P0(O.f15286q);

    /* renamed from: i, reason: collision with root package name */
    public static final h0.P0 f15470i = new h0.P0(O.f15287r);

    /* renamed from: j, reason: collision with root package name */
    public static final h0.P0 f15471j = new h0.P0(O.f15289t);

    /* renamed from: k, reason: collision with root package name */
    public static final h0.P0 f15472k = new h0.P0(O.f15288s);

    /* renamed from: l, reason: collision with root package name */
    public static final h0.P0 f15473l = new h0.P0(O.f15290v);
    public static final h0.P0 m = new h0.P0(O.f15291w);
    public static final h0.P0 n = new h0.P0(O.f15292x);

    /* renamed from: o, reason: collision with root package name */
    public static final h0.P0 f15474o = new h0.P0(O.f15270B);

    /* renamed from: p, reason: collision with root package name */
    public static final h0.P0 f15475p = new h0.P0(O.f15269A);

    /* renamed from: q, reason: collision with root package name */
    public static final h0.P0 f15476q = new h0.P0(O.f15271C);

    /* renamed from: r, reason: collision with root package name */
    public static final h0.P0 f15477r = new h0.P0(O.f15272D);

    /* renamed from: s, reason: collision with root package name */
    public static final h0.P0 f15478s = new h0.P0(O.f15273E);

    /* renamed from: t, reason: collision with root package name */
    public static final h0.P0 f15479t = new h0.P0(O.f15274F);
    public static final h0.P0 u = new h0.P0(O.f15293y);

    /* renamed from: v, reason: collision with root package name */
    public static final h0.C f15480v = new h0.C(O.f15294z);

    /* renamed from: w, reason: collision with root package name */
    public static final h0.P0 f15481w = new h0.P0(O.f15285p);

    public static final void a(S0.u0 u0Var, C0892a0 c0892a0, Function2 function2, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1925803616);
        int i11 = i10 | (c3507s.f(u0Var) ? 4 : 2) | (c3507s.f(c0892a0) ? 32 : 16) | (c3507s.h(function2) ? 256 : 128);
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            C4529e a2 = f15462a.a(u0Var.getAccessibilityManager());
            C4529e a10 = f15463b.a(u0Var.getAutofill());
            C4529e a11 = f15465d.a(u0Var.getAutofillManager());
            C4529e a12 = f15464c.a(u0Var.getAutofillTree());
            C4529e a13 = f15466e.a(u0Var.getClipboardManager());
            C4529e a14 = f15467f.a(u0Var.getClipboard());
            C4529e a15 = f15469h.a(u0Var.getDensity());
            C4529e a16 = f15470i.a(u0Var.getFocusOwner());
            C4529e a17 = f15471j.a(u0Var.getFontLoader());
            a17.f53558c = false;
            C4529e a18 = f15472k.a(u0Var.getFontFamilyResolver());
            a18.f53558c = false;
            C3474b.b(new C4529e[]{a2, a10, a11, a12, a13, a14, a15, a16, a17, a18, f15473l.a(u0Var.getHapticFeedBack()), m.a(u0Var.getInputModeManager()), n.a(u0Var.getLayoutDirection()), f15474o.a(u0Var.getTextInputService()), f15475p.a(u0Var.getSoftwareKeyboardController()), f15476q.a(u0Var.getTextToolbar()), f15477r.a(c0892a0), f15478s.a(u0Var.getViewConfiguration()), f15479t.a(u0Var.getWindowInfo()), u.a(u0Var.getPointerIconService()), f15468g.a(u0Var.getGraphicsContext())}, function2, c3507s, ((i11 >> 3) & 112) | 8);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new P(u0Var, c0892a0, function2, i10, 1);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
