package Y;

import A0.F;
import A0.M;
import B5.K;
import D4.AbstractC0258f;
import Q0.InterfaceC0716w;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.room.I;
import ci.A0;
import ci.C1632k;
import ci.C1640o;
import ci.InterfaceC1638n;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.D;
import d1.J;
import d1.L;
import h0.H0;
import i1.q;
import i1.w;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import o1.EnumC4473j;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class k implements InterfaceC1638n {

    /* renamed from: a, reason: collision with root package name */
    public boolean f18540a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18541b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f18542c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f18543d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f18544e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f18545f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f18546g;

    /* renamed from: h, reason: collision with root package name */
    public Object f18547h;

    /* renamed from: i, reason: collision with root package name */
    public Object f18548i;

    /* renamed from: j, reason: collision with root package name */
    public Object f18549j;

    /* renamed from: k, reason: collision with root package name */
    public Object f18550k;

    /* renamed from: l, reason: collision with root package name */
    public Object f18551l;
    public Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public Object f18552o;

    /* renamed from: p, reason: collision with root package name */
    public Object f18553p;

    /* renamed from: q, reason: collision with root package name */
    public Object f18554q;

    public k() {
        this.f18546g = new GoogleMapOptions();
        this.f18540a = false;
        this.f18541b = false;
        this.f18542c = false;
        this.f18543d = true;
        this.f18544e = false;
        this.f18545f = true;
        this.f18553p = new Rect(0, 0, 0, 0);
    }

    public C1632k a(int i10, Context context, Sh.f fVar, K k10, A0 a02) {
        C1632k c1632k = new C1632k(i10, context, fVar, k10, (GoogleMapOptions) this.f18546g, a02);
        ((C1640o) c1632k.f23963r.f1509b).f24000a.a(c1632k);
        jc.f fVar2 = c1632k.f23952e;
        fVar2.getClass();
        Preconditions.checkMainThread("getMapAsync() must be called on the main thread");
        Preconditions.checkNotNull(c1632k, "callback must not be null.");
        jc.k kVar = fVar2.f50018a;
        if (kVar.getDelegate() != null) {
            ((jc.j) kVar.getDelegate()).a(c1632k);
        } else {
            kVar.f50032i.add(c1632k);
        }
        c1632k.setMyLocationEnabled(this.f18541b);
        c1632k.setMyLocationButtonEnabled(this.f18542c);
        c1632k.f23958k = this.f18543d;
        c1632k.setTrafficEnabled(this.f18544e);
        c1632k.m = this.f18545f;
        c1632k.f23954g = this.f18540a;
        List list = (List) this.f18548i;
        c1632k.f23938D = list;
        if (c1632k.f23953f != null && list != null) {
            c1632k.f23965t.a(list);
        }
        List list2 = (List) this.f18547h;
        c1632k.f23937C = list2;
        if (c1632k.f23953f != null && list2 != null) {
            c1632k.f23964s.a(list2);
        }
        List list3 = (List) this.f18549j;
        c1632k.f23939E = list3;
        if (c1632k.f23953f != null && list3 != null) {
            c1632k.u.b(list3);
        }
        List list4 = (List) this.f18550k;
        c1632k.f23940F = list4;
        if (c1632k.f23953f != null && list4 != null) {
            c1632k.f23966v.a(list4);
        }
        List list5 = (List) this.f18551l;
        c1632k.f23941G = list5;
        if (c1632k.f23953f != null && list5 != null) {
            c1632k.f23967w.a(list5);
        }
        List list6 = (List) this.m;
        c1632k.f23942H = list6;
        if (c1632k.f23953f != null && list6 != null) {
            c1632k.f23968x.f(list6);
        }
        Rect rect = (Rect) this.f18553p;
        c1632k.setPadding(rect.top, rect.left, rect.bottom, rect.right);
        List list7 = (List) this.n;
        c1632k.f23943I = list7;
        if (c1632k.f23953f != null && list7 != null) {
            c1632k.f23969y.s(list7);
        }
        List list8 = (List) this.f18552o;
        c1632k.f23944J = list8;
        if (c1632k.f23953f != null && list8 != null) {
            c1632k.f23970z.a(list8);
        }
        c1632k.h((String) this.f18554q);
        return c1632k;
    }

    public void b(CameraPosition cameraPosition) {
        ((GoogleMapOptions) this.f18546g).f30676d = cameraPosition;
    }

    public void c(List list) {
        this.f18551l = list;
    }

    public void d(List list) {
        this.f18548i = list;
    }

    public void e(List list) {
        this.f18552o = list;
    }

    @Override // ci.InterfaceC1638n
    public void f(boolean z5) {
        ((GoogleMapOptions) this.f18546g).f30683k = Boolean.valueOf(z5);
    }

    @Override // ci.InterfaceC1638n
    public void g(LatLngBounds latLngBounds) {
        ((GoogleMapOptions) this.f18546g).f30686p = latLngBounds;
    }

    @Override // ci.InterfaceC1638n
    public void h(String str) {
        this.f18554q = str;
    }

    public void i(List list) {
        this.m = list;
    }

    public void j(List list) {
        this.f18547h = list;
    }

    public void k(List list) {
        this.f18549j = list;
    }

    public void l(List list) {
        this.f18550k = list;
    }

    public void m(List list) {
        this.n = list;
    }

    public void n(String str) {
        ((GoogleMapOptions) this.f18546g).f30689s = str;
    }

    public void o() {
        i iVar;
        boolean z5;
        float[] fArr;
        float f6;
        int i10;
        Matrix matrix = (Matrix) this.f18554q;
        float[] fArr2 = (float[]) this.f18553p;
        i iVar2 = (i) this.f18547h;
        InputMethodManager J02 = iVar2.J0();
        View view = (View) iVar2.f18534a;
        if (!J02.isActive(view) || ((w) this.f18549j) == null || ((q) this.f18551l) == null || ((J) this.f18550k) == null || ((C5365c) this.m) == null || ((C5365c) this.n) == null) {
            return;
        }
        F.d(fArr2);
        InterfaceC0716w interfaceC0716w = (InterfaceC0716w) ((H0) ((a) this.f18546g).f18512a.f18539r).getValue();
        if (interfaceC0716w != null) {
            if (!interfaceC0716w.f()) {
                interfaceC0716w = null;
            }
            if (interfaceC0716w != null) {
                interfaceC0716w.D(fArr2);
            }
        }
        Unit unit = Unit.INSTANCE;
        C5365c c5365c = (C5365c) this.n;
        Intrinsics.checkNotNull(c5365c);
        float f10 = -c5365c.f58660a;
        C5365c c5365c2 = (C5365c) this.n;
        Intrinsics.checkNotNull(c5365c2);
        F.f(fArr2, f10, -c5365c2.f58661b);
        M.s(matrix, fArr2);
        CursorAnchorInfo.Builder builder = (CursorAnchorInfo.Builder) this.f18552o;
        w wVar = (w) this.f18549j;
        Intrinsics.checkNotNull(wVar);
        q qVar = (q) this.f18551l;
        Intrinsics.checkNotNull(qVar);
        J j10 = (J) this.f18550k;
        Intrinsics.checkNotNull(j10);
        C5365c c5365c3 = (C5365c) this.m;
        Intrinsics.checkNotNull(c5365c3);
        C5365c c5365c4 = (C5365c) this.n;
        Intrinsics.checkNotNull(c5365c4);
        boolean z6 = this.f18542c;
        boolean z10 = this.f18543d;
        boolean z11 = this.f18544e;
        boolean z12 = this.f18545f;
        builder.reset();
        builder.setMatrix(matrix);
        long j11 = wVar.f46638b;
        L l10 = wVar.f46639c;
        int f11 = L.f(j11);
        builder.setSelectionRange(f11, L.e(wVar.f46638b));
        if (!z6 || f11 < 0) {
            iVar = iVar2;
            z5 = z12;
        } else {
            int r5 = qVar.r(f11);
            C5365c c2 = j10.c(r5);
            float T7 = I.T(c2.f58660a, BitmapDescriptorFactory.HUE_RED, (int) (j10.f41637c >> 32));
            boolean u = K0.c.u(c5365c3, T7, c2.f58661b);
            boolean u6 = K0.c.u(c5365c3, T7, c2.f58663d);
            iVar = iVar2;
            boolean z13 = j10.a(r5) == EnumC4473j.f53336b;
            int i11 = (u || u6) ? 1 : 0;
            if (!u || !u6) {
                i11 |= 2;
            }
            if (z13) {
                i11 |= 4;
            }
            int i12 = i11;
            float f12 = c2.f58661b;
            float f13 = c2.f58663d;
            z5 = z12;
            builder = builder;
            builder.setInsertionMarkerLocation(T7, f12, f13, f13, i12);
        }
        if (z10) {
            int f14 = l10 != null ? L.f(l10.f41647a) : -1;
            int e10 = l10 != null ? L.e(l10.f41647a) : -1;
            if (f14 >= 0 && f14 < e10) {
                builder.setComposingText(f14, wVar.f46637a.f41673b.subSequence(f14, e10));
                int r6 = qVar.r(f14);
                int r7 = qVar.r(e10);
                float[] fArr3 = new float[(r7 - r6) * 4];
                j10.f41636b.a(D.b(r6, r7), fArr3);
                int i13 = f14;
                while (i13 < e10) {
                    int r10 = qVar.r(i13);
                    int i14 = (r10 - r6) * 4;
                    float f15 = fArr3[i14];
                    float f16 = fArr3[i14 + 1];
                    float f17 = fArr3[i14 + 2];
                    float f18 = fArr3[i14 + 3];
                    int i15 = e10;
                    int i16 = (c5365c3.f58660a < f17 ? 1 : 0) & (f15 < c5365c3.f58662c ? 1 : 0) & (c5365c3.f58661b < f18 ? 1 : 0) & (f16 < c5365c3.f58663d ? 1 : 0);
                    if (!K0.c.u(c5365c3, f15, f16) || !K0.c.u(c5365c3, f17, f18)) {
                        i16 |= 2;
                    }
                    int i17 = i16;
                    if (j10.a(r10) == EnumC4473j.f53336b) {
                        i10 = i17 | 4;
                        fArr = fArr3;
                        f6 = f16;
                    } else {
                        fArr = fArr3;
                        f6 = f16;
                        i10 = i17;
                    }
                    builder.addCharacterBounds(i13, f15, f6, f17, f18, i10);
                    i13++;
                    fArr3 = fArr;
                    e10 = i15;
                }
            }
        }
        int i18 = Build.VERSION.SDK_INT;
        if (i18 >= 33 && z11) {
            AbstractC0258f.m(builder, c5365c4);
        }
        if (i18 >= 34 && z5) {
            Qf.b.c(builder, j10, c5365c3);
        }
        iVar.J0().updateCursorAnchorInfo(view, builder.build());
        this.f18541b = false;
    }

    @Override // ci.InterfaceC1638n
    public void setBuildingsEnabled(boolean z5) {
        this.f18545f = z5;
    }

    @Override // ci.InterfaceC1638n
    public void setCompassEnabled(boolean z5) {
        ((GoogleMapOptions) this.f18546g).f30678f = Boolean.valueOf(z5);
    }

    @Override // ci.InterfaceC1638n
    public void setIndoorEnabled(boolean z5) {
        this.f18543d = z5;
    }

    @Override // ci.InterfaceC1638n
    public void setMapToolbarEnabled(boolean z5) {
        ((GoogleMapOptions) this.f18546g).f30684l = Boolean.valueOf(z5);
    }

    @Override // ci.InterfaceC1638n
    public void setMapType(int i10) {
        ((GoogleMapOptions) this.f18546g).f30675c = i10;
    }

    @Override // ci.InterfaceC1638n
    public void setMinMaxZoomPreference(Float f6, Float f10) {
        GoogleMapOptions googleMapOptions = (GoogleMapOptions) this.f18546g;
        if (f6 != null) {
            googleMapOptions.n = f6;
        }
        if (f10 != null) {
            googleMapOptions.f30685o = f10;
        }
    }

    @Override // ci.InterfaceC1638n
    public void setMyLocationButtonEnabled(boolean z5) {
        this.f18542c = z5;
    }

    @Override // ci.InterfaceC1638n
    public void setMyLocationEnabled(boolean z5) {
        this.f18541b = z5;
    }

    @Override // ci.InterfaceC1638n
    public void setPadding(float f6, float f10, float f11, float f12) {
        this.f18553p = new Rect((int) f10, (int) f6, (int) f12, (int) f11);
    }

    @Override // ci.InterfaceC1638n
    public void setRotateGesturesEnabled(boolean z5) {
        ((GoogleMapOptions) this.f18546g).f30682j = Boolean.valueOf(z5);
    }

    @Override // ci.InterfaceC1638n
    public void setScrollGesturesEnabled(boolean z5) {
        ((GoogleMapOptions) this.f18546g).f30679g = Boolean.valueOf(z5);
    }

    @Override // ci.InterfaceC1638n
    public void setTiltGesturesEnabled(boolean z5) {
        ((GoogleMapOptions) this.f18546g).f30681i = Boolean.valueOf(z5);
    }

    @Override // ci.InterfaceC1638n
    public void setTrackCameraPosition(boolean z5) {
        this.f18540a = z5;
    }

    @Override // ci.InterfaceC1638n
    public void setTrafficEnabled(boolean z5) {
        this.f18544e = z5;
    }

    @Override // ci.InterfaceC1638n
    public void setZoomControlsEnabled(boolean z5) {
        ((GoogleMapOptions) this.f18546g).f30677e = Boolean.valueOf(z5);
    }

    @Override // ci.InterfaceC1638n
    public void setZoomGesturesEnabled(boolean z5) {
        ((GoogleMapOptions) this.f18546g).f30680h = Boolean.valueOf(z5);
    }

    public k(a aVar, i iVar) {
        this.f18546g = aVar;
        this.f18547h = iVar;
        this.f18548i = new Object();
        this.f18552o = new CursorAnchorInfo.Builder();
        this.f18553p = F.a();
        this.f18554q = new Matrix();
    }
}
