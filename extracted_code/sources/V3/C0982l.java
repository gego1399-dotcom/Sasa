package V3;

import Rj.InterfaceC0848d;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: V3.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0982l extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16667c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0983m f16668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0982l(C0983m c0983m, int i10) {
        super(0);
        this.f16667c = i10;
        this.f16668d = c0983m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16667c) {
            case 0:
                C0983m c0983m = this.f16668d;
                Context context = c0983m.f16669a;
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                return new c0(applicationContext instanceof Application ? (Application) applicationContext : null, c0983m, c0983m.a());
            default:
                C0983m c0983m2 = this.f16668d;
                if (!c0983m2.f16678j) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                }
                C1351z c1351z = c0983m2.f16676h;
                if (c1351z.f21754d == EnumC1343q.f21740a) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                }
                C0980j c0980j = new C0980j();
                c0980j.f16664a = c0983m2.f16677i.f51642b;
                c0980j.f16665b = c1351z;
                Em.X x10 = new Em.X(c0983m2.getViewModelStore(), c0980j, c0983m2.getDefaultViewModelCreationExtras());
                InterfaceC0848d D10 = A2.k.D(C0981k.class);
                String u = D10.u();
                if (u != null) {
                    return ((C0981k) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u))).f16666y;
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }
}
