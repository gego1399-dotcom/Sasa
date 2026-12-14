package jc;

import android.content.Context;
import android.os.RemoteException;
import ci.C1632k;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.maps.GoogleMapOptions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k extends DeferredLifecycleHelper {

    /* renamed from: e, reason: collision with root package name */
    public final f f50028e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f50029f;

    /* renamed from: g, reason: collision with root package name */
    public OnDelegateCreatedListener f50030g;

    /* renamed from: h, reason: collision with root package name */
    public final GoogleMapOptions f50031h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f50032i = new ArrayList();

    public k(f fVar, Context context, GoogleMapOptions googleMapOptions) {
        this.f50028e = fVar;
        this.f50029f = context;
        this.f50031h = googleMapOptions;
    }

    @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
    public final void createDelegate(OnDelegateCreatedListener onDelegateCreatedListener) {
        this.f50030g = onDelegateCreatedListener;
        if (onDelegateCreatedListener == null || getDelegate() != null) {
            return;
        }
        try {
            Context context = this.f50029f;
            synchronized (g.class) {
                g.F(context, 0, null);
            }
            kc.h L02 = kc.e.a(context, 0).L0(ObjectWrapper.wrap(context), this.f50031h);
            if (L02 == null) {
                return;
            }
            this.f50030g.onDelegateCreated(new j(this.f50028e, L02));
            ArrayList arrayList = this.f50032i;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((j) getDelegate()).a((C1632k) it.next());
            }
            arrayList.clear();
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        } catch (com.google.android.gms.common.b unused) {
        }
    }
}
