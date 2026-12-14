package Rd;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* renamed from: Rd.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0793c implements se.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0793c f14112a = new C0793c();

    /* renamed from: b, reason: collision with root package name */
    public static final se.c f14113b = se.c.a("key");

    /* renamed from: c, reason: collision with root package name */
    public static final se.c f14114c = se.c.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        se.e eVar = (se.e) obj2;
        G g8 = (G) ((x0) obj);
        eVar.f(f14113b, g8.f13978a);
        eVar.f(f14114c, g8.f13979b);
    }
}
