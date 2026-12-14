package Hh;

import android.os.Bundle;

/* renamed from: Hh.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0453i {

    /* renamed from: a, reason: collision with root package name */
    public final String f6556a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6557b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6558c = false;

    /* renamed from: d, reason: collision with root package name */
    public int f6559d = 1;

    /* renamed from: e, reason: collision with root package name */
    public int f6560e = 2;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6561f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6562g = false;

    public C0453i(String str) {
        this.f6556a = str;
    }

    public final ComponentCallbacks2C0456l a() {
        try {
            ComponentCallbacks2C0456l componentCallbacks2C0456l = (ComponentCallbacks2C0456l) ComponentCallbacks2C0456l.class.getDeclaredConstructor(null).newInstance(null);
            if (componentCallbacks2C0456l != null) {
                componentCallbacks2C0456l.setArguments(b());
                return componentCallbacks2C0456l;
            }
            throw new RuntimeException("The FlutterFragment subclass sent in the constructor (" + ComponentCallbacks2C0456l.class.getCanonicalName() + ") does not match the expected return type.");
        } catch (Exception e10) {
            throw new RuntimeException("Could not instantiate FlutterFragment subclass (" + ComponentCallbacks2C0456l.class.getName() + ")", e10);
        }
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString("cached_engine_id", this.f6556a);
        bundle.putBoolean("destroy_engine_with_fragment", this.f6557b);
        bundle.putBoolean("handle_deeplinking", this.f6558c);
        int i10 = this.f6559d;
        bundle.putString("flutterview_render_mode", i10 != 0 ? A.B.C(i10) : "surface");
        int i11 = this.f6560e;
        bundle.putString("flutterview_transparency_mode", i11 != 0 ? A.B.D(i11) : "transparent");
        bundle.putBoolean("should_attach_engine_to_activity", true);
        bundle.putBoolean("should_automatically_handle_on_back_pressed", this.f6561f);
        bundle.putBoolean("should_delay_first_android_view_draw", this.f6562g);
        return bundle;
    }

    public final void c(boolean z5) {
        this.f6557b = z5;
    }

    public final void d(Boolean bool) {
        this.f6558c = bool.booleanValue();
    }

    public final void e(int i10) {
        this.f6559d = i10;
    }

    public final void f() {
        this.f6561f = true;
    }

    public final void g(boolean z5) {
        this.f6562g = z5;
    }

    public final void h(int i10) {
        this.f6560e = i10;
    }
}
