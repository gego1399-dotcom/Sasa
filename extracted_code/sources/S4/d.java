package S4;

import O4.C0638e;
import O4.z;
import W4.o;
import android.net.ConnectivityManager;
import fl.EnumC3320a;
import gl.C3441c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d implements T4.d {

    /* renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f15000a;

    public d(ConnectivityManager connectivityManager) {
        this.f15000a = connectivityManager;
    }

    @Override // T4.d
    public final boolean a(o workSpec) {
        Intrinsics.d(workSpec, "workSpec");
        return (workSpec.f17592j.a() == null && workSpec.f17592j.f11116a == z.f11162a) ? false : true;
    }

    @Override // T4.d
    public final C3441c b(C0638e constraints) {
        Intrinsics.d(constraints, "constraints");
        return new C3441c(new I4.j(constraints, this, null, 3), Aj.l.f841a, -2, EnumC3320a.f44789a);
    }
}
