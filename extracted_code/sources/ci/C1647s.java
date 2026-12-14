package ci;

import a4.C1123a;
import android.content.res.AssetManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import dc.C2914i0;
import ec.InterfaceC3192A;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: ci.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1647s {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f24016a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f24017b;

    /* renamed from: c, reason: collision with root package name */
    public final C1658z f24018c;

    /* renamed from: d, reason: collision with root package name */
    public C2914i0 f24019d;

    /* renamed from: e, reason: collision with root package name */
    public final AssetManager f24020e;

    /* renamed from: f, reason: collision with root package name */
    public final float f24021f;

    /* renamed from: g, reason: collision with root package name */
    public final C1123a f24022g;

    public C1647s(C1658z c1658z, AssetManager assetManager, float f6) {
        C1123a c1123a = new C1123a(25);
        this.f24016a = new HashMap();
        this.f24017b = new HashMap();
        this.f24018c = c1658z;
        this.f24020e = assetManager;
        this.f24021f = f6;
        this.f24022g = c1123a;
    }

    public final void a(List list) {
        InterfaceC3192A yVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1637m0 c1637m0 = (C1637m0) it.next();
            W2.o oVar = new W2.o(20);
            String g8 = AbstractC1626h.g(c1637m0, oVar, this.f24020e, this.f24021f, this.f24022g);
            GroundOverlayOptions groundOverlayOptions = (GroundOverlayOptions) oVar.f17407b;
            C2914i0 c2914i0 = this.f24019d;
            c2914i0.getClass();
            try {
                Preconditions.checkNotNull(groundOverlayOptions, "GroundOverlayOptions must not be null.");
                kc.g gVar = (kc.g) c2914i0.f42131c;
                Parcel H02 = gVar.H0();
                ec.r.c(H02, groundOverlayOptions);
                Parcel G02 = gVar.G0(12, H02);
                IBinder readStrongBinder = G02.readStrongBinder();
                int i10 = ec.z.f44020b;
                if (readStrongBinder == null) {
                    yVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
                    yVar = queryLocalInterface instanceof InterfaceC3192A ? (InterfaceC3192A) queryLocalInterface : new ec.y(readStrongBinder, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate", 3);
                }
                G02.recycle();
                lc.d dVar = yVar != null ? new lc.d(yVar) : null;
                if (dVar != null) {
                    this.f24016a.put(g8, new C1642p(dVar, c1637m0.f23985d != null));
                    this.f24017b.put(dVar.b(), g8);
                }
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        }
    }
}
