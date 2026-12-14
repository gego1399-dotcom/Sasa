package He;

import gb.C3365a;
import kotlin.jvm.internal.Intrinsics;
import ye.InterfaceC5344b;

/* renamed from: He.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0431l {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC5344b f6480a;

    public C0431l(InterfaceC5344b transportFactoryProvider) {
        Intrinsics.d(transportFactoryProvider, "transportFactoryProvider");
        this.f6480a = transportFactoryProvider;
    }

    public final void a(P p10) {
        ((jb.o) ((gb.g) this.f6480a.get())).a("FIREBASE_APPQUALITY_SESSION", new gb.c("json"), new D3.d(this)).l(new C3365a(p10, gb.d.f45283a, null), new io.sentry.android.core.performance.d(3));
    }
}
