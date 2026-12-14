package ci;

import com.google.android.gms.maps.model.AdvancedMarkerOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import lc.C4151b;

/* renamed from: ci.G, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1611G implements I {

    /* renamed from: a, reason: collision with root package name */
    public final MarkerOptions f23779a;

    /* renamed from: b, reason: collision with root package name */
    public final AdvancedMarkerOptions f23780b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23781c;

    /* renamed from: d, reason: collision with root package name */
    public final String f23782d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f23783e;

    public C1611G(String str, String str2, A0 a02) {
        if (a02.ordinal() != 1) {
            this.f23779a = new MarkerOptions();
            this.f23780b = null;
        } else {
            AdvancedMarkerOptions advancedMarkerOptions = new AdvancedMarkerOptions();
            this.f23780b = advancedMarkerOptions;
            this.f23779a = advancedMarkerOptions;
        }
        this.f23782d = str;
        this.f23781c = str2;
    }

    @Override // ci.I
    public final void a(boolean z5) {
        this.f23783e = z5;
    }

    @Override // ci.I
    public final void b(LatLng latLng) {
        this.f23779a.M0(latLng);
    }

    @Override // ci.I
    public final void c(C4151b c4151b) {
        this.f23779a.K0(c4151b);
    }

    @Override // ci.I
    public final void d(int i10) {
        AdvancedMarkerOptions advancedMarkerOptions = this.f23780b;
        if (advancedMarkerOptions != null) {
            advancedMarkerOptions.f30740o = i10;
        }
    }

    public final Float e() {
        return Float.valueOf(this.f23779a.n);
    }

    public final void f(MarkerOptions markerOptions) {
        MarkerOptions markerOptions2 = this.f23779a;
        markerOptions.f(markerOptions2.m);
        markerOptions.R(markerOptions2.f30732e, markerOptions2.f30733f);
        markerOptions.c0(markerOptions2.f30734g);
        markerOptions.x0(markerOptions2.f30736i);
        markerOptions.K0(markerOptions2.f30731d);
        markerOptions.L0(markerOptions2.f30738k, markerOptions2.f30739l);
        markerOptions.R0(markerOptions2.f30729b);
        markerOptions.P0(markerOptions2.f30730c);
        markerOptions.M0(markerOptions2.f30728a);
        markerOptions.O0(markerOptions2.f30737j);
        markerOptions.S0(markerOptions2.f30735h);
        markerOptions.V0(markerOptions2.n);
    }

    @Override // ci.I
    public final void setAlpha(float f6) {
        this.f23779a.f(f6);
    }

    @Override // ci.I
    public final void setAnchor(float f6, float f10) {
        this.f23779a.R(f6, f10);
    }

    @Override // ci.I
    public final void setDraggable(boolean z5) {
        this.f23779a.c0(z5);
    }

    @Override // ci.I
    public final void setFlat(boolean z5) {
        this.f23779a.x0(z5);
    }

    @Override // ci.I
    public final void setInfoWindowAnchor(float f6, float f10) {
        this.f23779a.L0(f6, f10);
    }

    @Override // ci.I
    public final void setInfoWindowText(String str, String str2) {
        MarkerOptions markerOptions = this.f23779a;
        markerOptions.R0(str);
        markerOptions.P0(str2);
    }

    @Override // ci.I
    public final void setRotation(float f6) {
        this.f23779a.O0(f6);
    }

    @Override // ci.I
    public final void setVisible(boolean z5) {
        this.f23779a.S0(z5);
    }

    @Override // ci.I
    public final void setZIndex(float f6) {
        this.f23779a.V0(f6);
    }
}
