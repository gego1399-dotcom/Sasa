package ci;

import android.content.res.AssetManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.PolylineOptions;
import dc.C2914i0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f23844a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f23845b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final C1658z f23846c;

    /* renamed from: d, reason: collision with root package name */
    public C2914i0 f23847d;

    /* renamed from: e, reason: collision with root package name */
    public final float f23848e;

    /* renamed from: f, reason: collision with root package name */
    public final AssetManager f23849f;

    public Q0(C1658z c1658z, AssetManager assetManager, float f6) {
        this.f23849f = assetManager;
        this.f23846c = c1658z;
        this.f23848e = f6;
    }

    public final void a(List list) {
        ec.l jVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            F0 f02 = (F0) it.next();
            float f6 = this.f23848e;
            C1612a c1612a = new C1612a(f6, 2);
            String l10 = AbstractC1626h.l(f02, c1612a, this.f23849f, f6);
            PolylineOptions polylineOptions = (PolylineOptions) c1612a.f23885d;
            boolean z5 = c1612a.f23884c;
            C2914i0 c2914i0 = this.f23847d;
            c2914i0.getClass();
            try {
                Preconditions.checkNotNull(polylineOptions, "PolylineOptions must not be null");
                kc.g gVar = (kc.g) c2914i0.f42131c;
                Parcel H02 = gVar.H0();
                ec.r.c(H02, polylineOptions);
                Parcel G02 = gVar.G0(9, H02);
                IBinder readStrongBinder = G02.readStrongBinder();
                int i10 = ec.k.f44015b;
                if (readStrongBinder == null) {
                    jVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
                    jVar = queryLocalInterface instanceof ec.l ? (ec.l) queryLocalInterface : new ec.j(readStrongBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate", 3);
                }
                G02.recycle();
                lc.h hVar = new lc.h(jVar);
                this.f23844a.put(l10, new O0(hVar, z5, f6));
                this.f23845b.put(hVar.a(), l10);
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        }
    }
}
