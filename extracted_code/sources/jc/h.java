package jc;

import android.graphics.Bitmap;
import android.os.Parcel;
import ci.C1632k;
import com.google.android.gms.dynamic.ObjectWrapper;
import dc.C2914i0;
import ec.AbstractBinderC3197e;
import ec.r;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class h extends Yb.h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f50021b = 5;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f50022q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C2914i0 c2914i0, Va.j jVar) {
        super("com.google.android.gms.maps.internal.ISnapshotReadyCallback", 4);
        this.f50022q = jVar;
        Objects.requireNonNull(c2914i0);
    }

    @Override // Yb.h
    public final boolean H0(int i10, Parcel parcel, Parcel parcel2) {
        switch (this.f50021b) {
            case 0:
                if (i10 == 1) {
                    ec.f I02 = AbstractBinderC3197e.I0(parcel.readStrongBinder());
                    r.b(parcel);
                    boolean d7 = ((d) this.f50022q).d(new lc.f(I02));
                    parcel2.writeNoException();
                    parcel2.writeInt(d7 ? 1 : 0);
                    break;
                }
                break;
            case 1:
                e eVar = (e) this.f50022q;
                if (i10 == 1) {
                    ec.f I03 = AbstractBinderC3197e.I0(parcel.readStrongBinder());
                    r.b(parcel);
                    eVar.e(new lc.f(I03));
                } else if (i10 == 2) {
                    ec.f I04 = AbstractBinderC3197e.I0(parcel.readStrongBinder());
                    r.b(parcel);
                    eVar.c(new lc.f(I04));
                } else if (i10 == 3) {
                    ec.f I05 = AbstractBinderC3197e.I0(parcel.readStrongBinder());
                    r.b(parcel);
                    eVar.b(new lc.f(I05));
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i10 == 1) {
                    ec.f I06 = AbstractBinderC3197e.I0(parcel.readStrongBinder());
                    r.b(parcel);
                    ((b) this.f50022q).i(new lc.f(I06));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i10 == 1) {
                    ec.f I07 = AbstractBinderC3197e.I0(parcel.readStrongBinder());
                    r.b(parcel);
                    ((c) this.f50022q).a(new lc.f(I07));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                HashMap hashMap = ((Ze.b) this.f50022q).f19316a;
                if (i10 == 1) {
                    ec.f I08 = AbstractBinderC3197e.I0(parcel.readStrongBinder());
                    r.b(parcel);
                    Ub.c wrap = ObjectWrapper.wrap(null);
                    parcel2.writeNoException();
                    r.d(parcel2, wrap);
                    break;
                } else if (i10 == 2) {
                    ec.f I09 = AbstractBinderC3197e.I0(parcel.readStrongBinder());
                    r.b(parcel);
                    Ub.c wrap2 = ObjectWrapper.wrap(null);
                    parcel2.writeNoException();
                    r.d(parcel2, wrap2);
                    break;
                }
                break;
            case 5:
                Va.j jVar = (Va.j) this.f50022q;
                if (i10 == 1) {
                    Bitmap bitmap = (Bitmap) r.a(parcel, Bitmap.CREATOR);
                    r.b(parcel);
                    jVar.i(bitmap);
                } else if (i10 == 2) {
                    Ub.c G02 = ObjectWrapper.G0(parcel.readStrongBinder());
                    r.b(parcel);
                    jVar.i((Bitmap) ObjectWrapper.unwrap(G02));
                }
                parcel2.writeNoException();
                break;
            default:
                if (i10 == 1) {
                    ((a) this.f50022q).onCameraIdle();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C2914i0 c2914i0, Ze.b bVar) {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter", 4);
        this.f50022q = bVar;
        Objects.requireNonNull(c2914i0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C2914i0 c2914i0, C1632k c1632k) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", 4);
        this.f50022q = c1632k;
        Objects.requireNonNull(c2914i0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C2914i0 c2914i0, b bVar) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowClickListener", 4);
        this.f50022q = bVar;
        Objects.requireNonNull(c2914i0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C2914i0 c2914i0, c cVar) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowLongClickListener", 4);
        this.f50022q = cVar;
        Objects.requireNonNull(c2914i0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C2914i0 c2914i0, d dVar) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", 4);
        this.f50022q = dVar;
        Objects.requireNonNull(c2914i0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C2914i0 c2914i0, e eVar) {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener", 4);
        this.f50022q = eVar;
        Objects.requireNonNull(c2914i0);
    }
}
