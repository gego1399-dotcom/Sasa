package T0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class Q implements ComponentCallbacks2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Configuration f15303a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y0.c f15304b;

    public Q(Configuration configuration, Y0.c cVar) {
        this.f15303a = configuration;
        this.f15304b = cVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f15303a;
        int updateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.f15304b.f18584a.entrySet().iterator();
        while (it.hasNext()) {
            Y0.a aVar = (Y0.a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (aVar == null || Configuration.needNewResources(updateFrom, aVar.f18581b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f15304b.f18584a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        this.f15304b.f18584a.clear();
    }
}
