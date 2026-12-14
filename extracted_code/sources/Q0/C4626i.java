package q0;

import android.os.Bundle;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.r;
import i4.q;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import o4.C4488a;

/* renamed from: q0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4626i implements InterfaceC4623f, m4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4624g f54238a;

    /* renamed from: b, reason: collision with root package name */
    public final m4.e f54239b;

    /* renamed from: c, reason: collision with root package name */
    public final C1351z f54240c;

    /* renamed from: d, reason: collision with root package name */
    public final m4.d f54241d;

    public C4626i(C4624g c4624g) {
        this.f54238a = c4624g;
        m4.e eVar = new m4.e(new C4488a(this, new q(2, this)));
        this.f54239b = eVar;
        this.f54240c = new C1351z(this, false);
        this.f54241d = eVar.f51642b;
        Object f6 = c4624g.f("androidx.savedstate.SavedStateRegistry");
        eVar.b(f6 instanceof Bundle ? (Bundle) f6 : null);
        c4624g.a("androidx.savedstate.SavedStateRegistry", new com.deliveryhero.perseus.e(24, this));
    }

    @Override // q0.InterfaceC4623f
    public final InterfaceC4622e a(String str, Function0 function0) {
        return this.f54238a.a(str, function0);
    }

    @Override // q0.InterfaceC4623f
    public final boolean d(Object obj) {
        return this.f54238a.d(obj);
    }

    @Override // q0.InterfaceC4623f
    public final Map e() {
        return this.f54238a.e();
    }

    @Override // q0.InterfaceC4623f
    public final Object f(String str) {
        return this.f54238a.f(str);
    }

    @Override // androidx.lifecycle.InterfaceC1349x
    public final r getLifecycle() {
        return this.f54240c;
    }

    @Override // m4.f
    public final m4.d getSavedStateRegistry() {
        return this.f54241d;
    }
}
