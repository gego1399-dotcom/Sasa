package Hh;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.Serializable;
import java.util.Arrays;

/* renamed from: Hh.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0455k {

    /* renamed from: f, reason: collision with root package name */
    public Serializable f6578f;

    /* renamed from: g, reason: collision with root package name */
    public Object f6579g = "/";

    /* renamed from: c, reason: collision with root package name */
    public boolean f6575c = false;

    /* renamed from: a, reason: collision with root package name */
    public int f6573a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f6574b = 2;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6576d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6577e = false;

    public C0455k(String str) {
        this.f6578f = str;
    }

    public ComponentCallbacks2C0456l a() {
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

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString("cached_engine_group_id", (String) this.f6578f);
        bundle.putString("dart_entrypoint", "main");
        bundle.putString("initial_route", (String) this.f6579g);
        bundle.putBoolean("handle_deeplinking", this.f6575c);
        int i10 = this.f6573a;
        bundle.putString("flutterview_render_mode", i10 != 0 ? A.B.C(i10) : "surface");
        int i11 = this.f6574b;
        bundle.putString("flutterview_transparency_mode", i11 != 0 ? A.B.D(i11) : "transparent");
        bundle.putBoolean("should_attach_engine_to_activity", true);
        bundle.putBoolean("destroy_engine_with_fragment", true);
        bundle.putBoolean("should_automatically_handle_on_back_pressed", this.f6576d);
        bundle.putBoolean("should_delay_first_android_view_draw", this.f6577e);
        return bundle;
    }

    public void c(boolean z5) {
        this.f6575c = z5;
    }

    public void d(String str) {
        this.f6579g = str;
    }

    public void e(int i10) {
        this.f6573a = i10;
    }

    public void f() {
        this.f6573a = -1;
        this.f6574b = LinearLayoutManager.INVALID_OFFSET;
        this.f6575c = false;
        this.f6576d = false;
        this.f6577e = false;
        int[] iArr = (int[]) this.f6578f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }

    public void g() {
        this.f6576d = true;
    }

    public void h(boolean z5) {
        this.f6577e = z5;
    }

    public void i(int i10) {
        this.f6574b = i10;
    }
}
