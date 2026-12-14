package io.sentry;

/* loaded from: classes.dex */
public final class SentryFeedbackOptions {

    /* renamed from: a, reason: collision with root package name */
    public boolean f47939a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f47940b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f47941c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f47942d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f47943e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f47944f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f47945g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f47946h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f47947i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f47948j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f47949k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f47950l;
    public CharSequence m;
    public CharSequence n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f47951o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f47952p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f47953q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f47954r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f47955s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f47956t;
    public CharSequence u;

    /* renamed from: v, reason: collision with root package name */
    public CharSequence f47957v;

    /* renamed from: w, reason: collision with root package name */
    public Z0 f47958w;

    /* renamed from: x, reason: collision with root package name */
    public InterfaceC3802a1 f47959x;

    /* renamed from: y, reason: collision with root package name */
    public io.sentry.util.g f47960y;

    /* loaded from: classes4.dex */
    public interface OptionsConfigurator {
        void a();
    }

    public final boolean a() {
        return this.f47941c;
    }

    public final boolean b() {
        return this.f47946h;
    }

    public final boolean c() {
        return this.f47939a;
    }

    public final boolean d() {
        return this.f47944f;
    }

    public final boolean e() {
        return this.f47942d;
    }

    public final boolean f() {
        return this.f47940b;
    }

    public final boolean g() {
        return this.f47943e;
    }

    public final boolean h() {
        return this.f47945g;
    }

    public final void i(boolean z5) {
        this.f47941c = z5;
    }

    public final void j(boolean z5) {
        this.f47946h = z5;
    }

    public final void k(boolean z5) {
        this.f47939a = z5;
    }

    public final void l(boolean z5) {
        this.f47944f = z5;
    }

    public final void m(boolean z5) {
        this.f47942d = z5;
    }

    public final void n(boolean z5) {
        this.f47940b = z5;
    }

    public final void o(boolean z5) {
        this.f47943e = z5;
    }

    public final void p(boolean z5) {
        this.f47945g = z5;
    }

    public final String toString() {
        return "SentryFeedbackOptions{isNameRequired=" + this.f47939a + ", showName=" + this.f47940b + ", isEmailRequired=" + this.f47941c + ", showEmail=" + this.f47942d + ", useSentryUser=" + this.f47943e + ", showBranding=" + this.f47944f + ", useShakeGesture=" + this.f47945g + ", enableScreenshot=" + this.f47946h + ", formTitle='" + ((Object) this.f47947i) + "', submitButtonLabel='" + ((Object) this.f47948j) + "', cancelButtonLabel='" + ((Object) this.f47949k) + "', nameLabel='" + ((Object) this.f47950l) + "', namePlaceholder='" + ((Object) this.m) + "', emailLabel='" + ((Object) this.n) + "', emailPlaceholder='" + ((Object) this.f47951o) + "', isRequiredLabel='" + ((Object) this.f47952p) + "', messageLabel='" + ((Object) this.f47953q) + "', messagePlaceholder='" + ((Object) this.f47954r) + "', addScreenshotButtonLabel='" + ((Object) this.f47956t) + "', removeScreenshotButtonLabel='" + ((Object) this.u) + "', screenshotTooLargeMessageText='" + ((Object) this.f47957v) + "'}";
    }
}
