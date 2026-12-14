package io.flutter.plugin.platform;

import Hh.ComponentCallbacks2C0456l;
import Hh.InterfaceC0448d;
import R1.I0;
import R1.J0;
import R1.L0;
import android.app.Activity;
import android.os.Build;
import android.view.Window;
import androidx.fragment.app.N;
import androidx.recyclerview.widget.LinearLayoutManager;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f47424a;

    /* renamed from: b, reason: collision with root package name */
    public final Ae.d f47425b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0448d f47426c;

    /* renamed from: d, reason: collision with root package name */
    public Id.a f47427d;

    /* renamed from: e, reason: collision with root package name */
    public int f47428e;

    public g(N n, Ae.d dVar, ComponentCallbacks2C0456l componentCallbacks2C0456l) {
        Zg.a aVar = new Zg.a(14, this);
        this.f47424a = n;
        this.f47425b = dVar;
        dVar.f804b = aVar;
        this.f47426c = componentCallbacks2C0456l;
        this.f47428e = 1280;
    }

    public final void a(Id.a aVar) {
        Window window = this.f47424a.getWindow();
        C3.c cVar = new C3.c(window.getDecorView());
        int i10 = Build.VERSION.SDK_INT;
        A2.k l02 = i10 >= 35 ? new L0(window, cVar) : i10 >= 30 ? new J0(window, cVar) : new I0(window, cVar);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 30) {
            window.addFlags(LinearLayoutManager.INVALID_OFFSET);
            window.clearFlags(201326592);
        }
        int i12 = aVar.f7869a;
        if (i12 != 0) {
            int d7 = AbstractC3328c.d(i12);
            if (d7 == 0) {
                l02.X(false);
            } else if (d7 == 1) {
                l02.X(true);
            }
        }
        Integer num = (Integer) aVar.f7871c;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = (Boolean) aVar.f7872d;
        if (bool != null && i11 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        int i13 = aVar.f7870b;
        if (i13 != 0) {
            int d8 = AbstractC3328c.d(i13);
            if (d8 == 0) {
                l02.W(false);
            } else if (d8 == 1) {
                l02.W(true);
            }
        }
        Integer num2 = (Integer) aVar.f7873e;
        if (num2 != null) {
            window.setNavigationBarColor(num2.intValue());
        }
        Integer num3 = (Integer) aVar.f7874f;
        if (num3 != null && i11 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = (Boolean) aVar.f7875g;
        if (bool2 != null && i11 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f47427d = aVar;
    }

    public final void b() {
        this.f47424a.getWindow().getDecorView().setSystemUiVisibility(this.f47428e);
        Id.a aVar = this.f47427d;
        if (aVar != null) {
            a(aVar);
        }
    }
}
