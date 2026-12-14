package ci;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: ci.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1612a implements InterfaceC1616c, N0, P0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23882a;

    /* renamed from: b, reason: collision with root package name */
    public final float f23883b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23884c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractSafeParcelable f23885d;

    public C1612a(float f6, int i10) {
        this.f23882a = i10;
        switch (i10) {
            case 1:
                this.f23885d = new PolygonOptions();
                this.f23883b = f6;
                break;
            case 2:
                this.f23885d = new PolylineOptions();
                this.f23883b = f6;
                break;
            default:
                this.f23885d = new CircleOptions();
                this.f23883b = f6;
                break;
        }
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void a(boolean z5) {
        switch (this.f23882a) {
            case 0:
                this.f23884c = z5;
                ((CircleOptions) this.f23885d).f30705h = z5;
                break;
            case 1:
                this.f23884c = z5;
                ((PolygonOptions) this.f23885d).f30761i = z5;
                break;
            default:
                this.f23884c = z5;
                ((PolylineOptions) this.f23885d).f30770g = z5;
                break;
        }
    }

    @Override // ci.N0
    public void b(ArrayList arrayList) {
        switch (this.f23882a) {
            case 1:
                PolygonOptions polygonOptions = (PolygonOptions) this.f23885d;
                polygonOptions.getClass();
                Preconditions.checkNotNull(arrayList, "points must not be null.");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    polygonOptions.f30753a.add((LatLng) it.next());
                }
                break;
            default:
                PolylineOptions polylineOptions = (PolylineOptions) this.f23885d;
                polylineOptions.getClass();
                Preconditions.checkNotNull(arrayList, "points must not be null.");
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    polylineOptions.f30764a.add((LatLng) it2.next());
                }
                break;
        }
    }

    @Override // ci.P0
    public void c(Cap cap) {
        PolylineOptions polylineOptions = (PolylineOptions) this.f23885d;
        polylineOptions.getClass();
        polylineOptions.f30772i = (Cap) Preconditions.checkNotNull(cap, "endCap must not be null");
    }

    @Override // ci.P0
    public void d(ArrayList arrayList) {
        ((PolylineOptions) this.f23885d).f30774k = arrayList;
    }

    @Override // ci.N0
    public void e(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            PolygonOptions polygonOptions = (PolygonOptions) this.f23885d;
            polygonOptions.getClass();
            Preconditions.checkNotNull(list, "points must not be null.");
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add((LatLng) it2.next());
            }
            polygonOptions.f30754b.add(arrayList2);
        }
    }

    @Override // ci.P0
    public void f(Cap cap) {
        PolylineOptions polylineOptions = (PolylineOptions) this.f23885d;
        polylineOptions.getClass();
        polylineOptions.f30771h = (Cap) Preconditions.checkNotNull(cap, "startCap must not be null");
    }

    @Override // ci.InterfaceC1616c
    public void g(LatLng latLng) {
        CircleOptions circleOptions = (CircleOptions) this.f23885d;
        circleOptions.getClass();
        Preconditions.checkNotNull(latLng, "center must not be null.");
        circleOptions.f30698a = latLng;
    }

    @Override // ci.P0
    public void setColor(int i10) {
        ((PolylineOptions) this.f23885d).f30766c = i10;
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public void setFillColor(int i10) {
        switch (this.f23882a) {
            case 0:
                ((CircleOptions) this.f23885d).f30702e = i10;
                break;
            default:
                ((PolygonOptions) this.f23885d).f30757e = i10;
                break;
        }
    }

    @Override // ci.N0
    public void setGeodesic(boolean z5) {
        switch (this.f23882a) {
            case 1:
                ((PolygonOptions) this.f23885d).f30760h = z5;
                break;
            default:
                ((PolylineOptions) this.f23885d).f30769f = z5;
                break;
        }
    }

    @Override // ci.P0
    public void setJointType(int i10) {
        ((PolylineOptions) this.f23885d).f30773j = i10;
    }

    @Override // ci.InterfaceC1616c
    public void setRadius(double d7) {
        ((CircleOptions) this.f23885d).f30699b = d7;
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public void setStrokeColor(int i10) {
        switch (this.f23882a) {
            case 0:
                ((CircleOptions) this.f23885d).f30701d = i10;
                break;
            default:
                ((PolygonOptions) this.f23885d).f30756d = i10;
                break;
        }
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public void setStrokeWidth(float f6) {
        switch (this.f23882a) {
            case 0:
                ((CircleOptions) this.f23885d).f30700c = f6 * this.f23883b;
                break;
            default:
                ((PolygonOptions) this.f23885d).f30755c = f6 * this.f23883b;
                break;
        }
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void setVisible(boolean z5) {
        switch (this.f23882a) {
            case 0:
                ((CircleOptions) this.f23885d).f30704g = z5;
                break;
            case 1:
                ((PolygonOptions) this.f23885d).f30759g = z5;
                break;
            default:
                ((PolylineOptions) this.f23885d).f30768e = z5;
                break;
        }
    }

    @Override // ci.P0
    public void setWidth(float f6) {
        ((PolylineOptions) this.f23885d).f30765b = f6 * this.f23883b;
    }

    @Override // ci.InterfaceC1616c, ci.N0
    public final void setZIndex(float f6) {
        switch (this.f23882a) {
            case 0:
                ((CircleOptions) this.f23885d).f30703f = f6;
                break;
            case 1:
                ((PolygonOptions) this.f23885d).f30758f = f6;
                break;
            default:
                ((PolylineOptions) this.f23885d).f30767d = f6;
                break;
        }
    }
}
