package A0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import dc.C2918k0;

/* renamed from: A0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ComponentCallbacks2C0061e implements ComponentCallbacks2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f290a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f291b;

    public /* synthetic */ ComponentCallbacks2C0061e(int i10, Object obj) {
        this.f290a = i10;
        this.f291b = obj;
    }

    private final void a(Configuration configuration) {
    }

    private final void b(Configuration configuration) {
    }

    private final void c() {
    }

    private final void d() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i10 = this.f290a;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        int i10 = this.f290a;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        switch (this.f290a) {
            case 0:
                if (i10 >= 40) {
                    ((C0063g) this.f291b).getClass();
                    break;
                }
                break;
            default:
                if (i10 == 20) {
                    ((C2918k0) this.f291b).f42148d.execute(new Dc.f(27, this));
                    break;
                }
                break;
        }
    }
}
