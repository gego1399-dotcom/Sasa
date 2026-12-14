package R6;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13755a;

    /* renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.o f13756b;

    public c(Context context, com.bumptech.glide.o oVar) {
        this.f13755a = context.getApplicationContext();
        this.f13756b = oVar;
    }

    @Override // R6.i
    public final void onDestroy() {
    }

    @Override // R6.i
    public final void onStart() {
        p s6 = p.s(this.f13755a);
        com.bumptech.glide.o oVar = this.f13756b;
        synchronized (s6) {
            ((HashSet) s6.f13782d).add(oVar);
            s6.w();
        }
    }

    @Override // R6.i
    public final void onStop() {
        p s6 = p.s(this.f13755a);
        com.bumptech.glide.o oVar = this.f13756b;
        synchronized (s6) {
            ((HashSet) s6.f13782d).remove(oVar);
            if (s6.f13780b && ((HashSet) s6.f13782d).isEmpty()) {
                A6.c cVar = (A6.c) s6.f13781c;
                ((ConnectivityManager) ((E6.n) cVar.f656c).get()).unregisterNetworkCallback((o) cVar.f657d);
                s6.f13780b = false;
            }
        }
    }
}
