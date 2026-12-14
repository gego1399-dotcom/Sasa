package ci;

import a4.C1123a;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.maps.model.ButtCap;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.CustomCap;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Dot;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.PinConfig;
import com.google.android.gms.maps.model.RoundCap;
import com.google.android.gms.maps.model.SquareCap;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kc.C4032a;
import lc.C4151b;

/* renamed from: ci.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1626h {
    public static CameraPosition a(T t9) {
        float f6 = (float) t9.f23859a;
        return new CameraPosition((LatLng) Preconditions.checkNotNull(m(t9.f23860b), "location must not be null."), (float) t9.f23862d, (float) t9.f23861c, f6);
    }

    public static io.flutter.plugin.platform.y b(V v10, float f6) {
        Point point;
        Object obj = v10.f23872a;
        if (obj instanceof W) {
            CameraPosition a2 = a(((W) obj).f23876a);
            Preconditions.checkNotNull(a2, "cameraPosition must not be null");
            try {
                C4032a Q7 = AbstractC2083t.Q();
                Parcel H02 = Q7.H0();
                ec.r.c(H02, a2);
                Parcel G02 = Q7.G0(7, H02);
                Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
                G02.recycle();
                return new io.flutter.plugin.platform.y(G03);
            } catch (RemoteException e10) {
                throw new lc.i((Throwable) e10);
            }
        }
        if (obj instanceof X) {
            C1646r0 c1646r0 = ((X) obj).f23877a;
            LatLng latLng = new LatLng(c1646r0.f24014a, c1646r0.f24015b);
            Preconditions.checkNotNull(latLng, "latLng must not be null");
            try {
                C4032a Q10 = AbstractC2083t.Q();
                Parcel H03 = Q10.H0();
                ec.r.c(H03, latLng);
                Parcel G04 = Q10.G0(8, H03);
                Ub.c G05 = ObjectWrapper.G0(G04.readStrongBinder());
                G04.recycle();
                return new io.flutter.plugin.platform.y(G05);
            } catch (RemoteException e11) {
                throw new lc.i((Throwable) e11);
            }
        }
        if (obj instanceof Z) {
            Z z5 = (Z) obj;
            C1646r0 c1646r02 = z5.f23880a;
            LatLng latLng2 = new LatLng(c1646r02.f24014a, c1646r02.f24015b);
            float f10 = (float) z5.f23881b;
            Preconditions.checkNotNull(latLng2, "latLng must not be null");
            try {
                C4032a Q11 = AbstractC2083t.Q();
                Parcel H04 = Q11.H0();
                ec.r.c(H04, latLng2);
                H04.writeFloat(f10);
                Parcel G06 = Q11.G0(9, H04);
                Ub.c G07 = ObjectWrapper.G0(G06.readStrongBinder());
                G06.recycle();
                return new io.flutter.plugin.platform.y(G07);
            } catch (RemoteException e12) {
                throw new lc.i((Throwable) e12);
            }
        }
        if (obj instanceof Y) {
            Y y6 = (Y) obj;
            C1648s0 c1648s0 = y6.f23878a;
            LatLngBounds latLngBounds = new LatLngBounds(m(c1648s0.f24024b), m(c1648s0.f24023a));
            int i10 = (int) (y6.f23879b * f6);
            Preconditions.checkNotNull(latLngBounds, "bounds must not be null");
            try {
                C4032a Q12 = AbstractC2083t.Q();
                Parcel H05 = Q12.H0();
                ec.r.c(H05, latLngBounds);
                H05.writeInt(i10);
                Parcel G08 = Q12.G0(10, H05);
                Ub.c G09 = ObjectWrapper.G0(G08.readStrongBinder());
                G08.recycle();
                return new io.flutter.plugin.platform.y(G09);
            } catch (RemoteException e13) {
                throw new lc.i((Throwable) e13);
            }
        }
        if (obj instanceof C1613a0) {
            C1613a0 c1613a0 = (C1613a0) obj;
            float f11 = ((float) c1613a0.f23886a) * f6;
            float f12 = ((float) c1613a0.f23887b) * f6;
            try {
                C4032a Q13 = AbstractC2083t.Q();
                Parcel H06 = Q13.H0();
                H06.writeFloat(f11);
                H06.writeFloat(f12);
                Parcel G010 = Q13.G0(3, H06);
                Ub.c G011 = ObjectWrapper.G0(G010.readStrongBinder());
                G010.recycle();
                return new io.flutter.plugin.platform.y(G011);
            } catch (RemoteException e14) {
                throw new lc.i((Throwable) e14);
            }
        }
        if (!(obj instanceof C1617c0)) {
            if (obj instanceof C1619d0) {
                float f13 = (float) ((C1619d0) obj).f23899a;
                try {
                    C4032a Q14 = AbstractC2083t.Q();
                    Parcel H07 = Q14.H0();
                    H07.writeFloat(f13);
                    Parcel G012 = Q14.G0(4, H07);
                    Ub.c G013 = ObjectWrapper.G0(G012.readStrongBinder());
                    G012.recycle();
                    return new io.flutter.plugin.platform.y(G013);
                } catch (RemoteException e15) {
                    throw new lc.i((Throwable) e15);
                }
            }
            if (!(obj instanceof C1615b0)) {
                throw new IllegalArgumentException("PlatformCameraUpdate's cameraUpdate field must be one of the PlatformCameraUpdate... case classes.");
            }
            if (((C1615b0) obj).f23891a) {
                try {
                    C4032a Q15 = AbstractC2083t.Q();
                    Parcel G014 = Q15.G0(2, Q15.H0());
                    Ub.c G015 = ObjectWrapper.G0(G014.readStrongBinder());
                    G014.recycle();
                    return new io.flutter.plugin.platform.y(G015);
                } catch (RemoteException e16) {
                    throw new lc.i((Throwable) e16);
                }
            }
            try {
                C4032a Q16 = AbstractC2083t.Q();
                Parcel G016 = Q16.G0(1, Q16.H0());
                Ub.c G017 = ObjectWrapper.G0(G016.readStrongBinder());
                G016.recycle();
                return new io.flutter.plugin.platform.y(G017);
            } catch (RemoteException e17) {
                throw new lc.i((Throwable) e17);
            }
        }
        C1617c0 c1617c0 = (C1617c0) obj;
        double d7 = c1617c0.f23892a;
        C1633k0 c1633k0 = c1617c0.f23893b;
        if (c1633k0 == null) {
            point = null;
        } else {
            double d8 = f6;
            point = new Point((int) (c1633k0.f23971a * d8), (int) (c1633k0.f23972b * d8));
        }
        if (point == null) {
            float f14 = (float) d7;
            try {
                C4032a Q17 = AbstractC2083t.Q();
                Parcel H08 = Q17.H0();
                H08.writeFloat(f14);
                Parcel G018 = Q17.G0(5, H08);
                Ub.c G019 = ObjectWrapper.G0(G018.readStrongBinder());
                G018.recycle();
                return new io.flutter.plugin.platform.y(G019);
            } catch (RemoteException e18) {
                throw new lc.i((Throwable) e18);
            }
        }
        float f15 = (float) d7;
        Preconditions.checkNotNull(point, "focus must not be null");
        try {
            C4032a Q18 = AbstractC2083t.Q();
            int i11 = point.x;
            int i12 = point.y;
            Parcel H09 = Q18.H0();
            H09.writeFloat(f15);
            H09.writeInt(i11);
            H09.writeInt(i12);
            Parcel G020 = Q18.G0(6, H09);
            Ub.c G021 = ObjectWrapper.G0(G020.readStrongBinder());
            G020.recycle();
            return new io.flutter.plugin.platform.y(G021);
        } catch (RemoteException e19) {
            throw new lc.i((Throwable) e19);
        }
    }

    public static Cap c(C1621e0 c1621e0, AssetManager assetManager, float f6) {
        EnumC1623f0 enumC1623f0 = c1621e0.f23900a;
        Double d7 = c1621e0.f23902c;
        int ordinal = enumC1623f0.ordinal();
        if (ordinal == 0) {
            return new ButtCap();
        }
        if (ordinal == 1) {
            return new RoundCap();
        }
        if (ordinal == 2) {
            return new SquareCap();
        }
        if (ordinal != 3) {
            throw new IncompatibleClassChangeError();
        }
        if (d7 != null) {
            return new CustomCap(p(c1621e0.f23901b, assetManager, f6, new C1123a(25)), d7.floatValue());
        }
        throw new IllegalArgumentException("A Custom Cap must specify a refWidth value.");
    }

    public static C1627h0 d(String str, We.a aVar) {
        int size = aVar.getSize();
        String[] strArr = new String[size];
        C1611G[] c1611gArr = (C1611G[]) aVar.b().toArray(new C1611G[size]);
        lc.e f6 = LatLngBounds.f();
        for (int i10 = 0; i10 < size; i10++) {
            C1611G c1611g = c1611gArr[i10];
            f6.b(c1611g.f23779a.f30728a);
            strArr[i10] = c1611g.f23782d;
        }
        C1646r0 n = n(aVar.getPosition());
        LatLngBounds a2 = f6.a();
        return new C1627h0(str, n, new C1648s0(n(a2.f30726b), n(a2.f30725a)), Arrays.asList(strArr));
    }

    public static PinConfig e(S s6, AssetManager assetManager, float f6, C1123a c1123a) {
        C1631j0 c1631j0 = s6.f23853a;
        PinConfig.Glyph glyph = null;
        Integer valueOf = c1631j0 == null ? null : Integer.valueOf((int) c1631j0.f23934a);
        C1631j0 c1631j02 = s6.f23854b;
        Integer valueOf2 = c1631j02 == null ? null : Integer.valueOf((int) c1631j02.f23934a);
        String str = s6.f23857e;
        if (str != null) {
            C1631j0 c1631j03 = s6.f23858f;
            Integer valueOf3 = c1631j03 != null ? Integer.valueOf((int) c1631j03.f23934a) : null;
            glyph = valueOf3 != null ? new PinConfig.Glyph(str, valueOf3.intValue()) : new PinConfig.Glyph(str, -16777216);
        } else {
            K k10 = s6.f23856d;
            if (k10 != null) {
                C4151b p10 = p(k10, assetManager, f6, c1123a);
                glyph = new PinConfig.Glyph();
                glyph.f30751c = -5041134;
                glyph.f30752d = -16777216;
                glyph.f30750b = p10;
            } else {
                C1631j0 c1631j04 = s6.f23855c;
                Integer valueOf4 = c1631j04 == null ? null : Integer.valueOf((int) c1631j04.f23934a);
                if (valueOf4 != null) {
                    glyph = new PinConfig.Glyph(valueOf4.intValue());
                }
            }
        }
        PinConfig.Glyph glyph2 = new PinConfig.Glyph(-5041134);
        int intValue = valueOf != null ? valueOf.intValue() : -1424587;
        int intValue2 = valueOf2 != null ? valueOf2.intValue() : -3857889;
        if (glyph == null) {
            glyph = glyph2;
        }
        return new PinConfig(intValue, intValue2, glyph);
    }

    public static String f(C1625g0 c1625g0, InterfaceC1616c interfaceC1616c) {
        interfaceC1616c.a(c1625g0.f23915a);
        interfaceC1616c.setFillColor((int) c1625g0.f23916b.f23934a);
        interfaceC1616c.setStrokeColor((int) c1625g0.f23917c.f23934a);
        interfaceC1616c.setStrokeWidth(c1625g0.f23919e);
        interfaceC1616c.setZIndex((float) c1625g0.f23920f);
        C1646r0 c1646r0 = c1625g0.f23921g;
        interfaceC1616c.g(new LatLng(c1646r0.f24014a, c1646r0.f24015b));
        interfaceC1616c.setRadius(c1625g0.f23922h);
        interfaceC1616c.setVisible(c1625g0.f23918d);
        return c1625g0.f23923i;
    }

    public static String g(C1637m0 c1637m0, InterfaceC1644q interfaceC1644q, AssetManager assetManager, float f6, C1123a c1123a) {
        double d7 = c1637m0.f23989h;
        Double d8 = c1637m0.f23986e;
        interfaceC1644q.setTransparency((float) d7);
        interfaceC1644q.setZIndex(c1637m0.f23991j);
        interfaceC1644q.setVisible(c1637m0.f23992k);
        C1633k0 c1633k0 = c1637m0.f23988g;
        if (c1633k0 != null) {
            interfaceC1644q.setAnchor((float) c1633k0.f23971a, (float) c1633k0.f23972b);
        }
        interfaceC1644q.setBearing((float) c1637m0.f23990i);
        interfaceC1644q.setClickable(c1637m0.f23993l);
        interfaceC1644q.a(p(c1637m0.f23983b, assetManager, f6, c1123a));
        C1646r0 c1646r0 = c1637m0.f23984c;
        if (c1646r0 != null) {
            if (d8 == null) {
                throw new C1628i("Invalid GroundOverlay", "Width is required when using a ground overlay with a position.", null);
            }
            LatLng latLng = new LatLng(c1646r0.f24014a, c1646r0.f24015b);
            Float valueOf = Float.valueOf(d8.floatValue());
            Double d10 = c1637m0.f23987f;
            interfaceC1644q.b(latLng, valueOf, d10 != null ? Float.valueOf(d10.floatValue()) : null);
        } else {
            C1648s0 c1648s0 = c1637m0.f23985d;
            if (c1648s0 != null) {
                interfaceC1644q.e(new LatLngBounds(m(c1648s0.f24024b), m(c1648s0.f24023a)));
            }
        }
        return c1637m0.f23982a;
    }

    public static String h(C1639n0 c1639n0, InterfaceC1651u interfaceC1651u) {
        List<K0> list = c1639n0.f23995b;
        ArrayList arrayList = new ArrayList(list.size());
        for (K0 k02 : list) {
            C1646r0 c1646r0 = k02.f23816a;
            arrayList.add(new bf.e(new LatLng(c1646r0.f24014a, c1646r0.f24015b), k02.f23817b));
        }
        interfaceC1651u.i(arrayList);
        C1641o0 c1641o0 = c1639n0.f23996c;
        if (c1641o0 != null) {
            List list2 = c1641o0.f24001a;
            int[] iArr = new int[list2.size()];
            for (int i10 = 0; i10 < list2.size(); i10++) {
                iArr[i10] = (int) ((C1631j0) list2.get(i10)).f23934a;
            }
            List list3 = c1641o0.f24002b;
            float[] fArr = new float[list3.size()];
            for (int i11 = 0; i11 < list3.size(); i11++) {
                fArr[i11] = ((Double) list3.get(i11)).floatValue();
            }
            interfaceC1651u.h(new E6.m(iArr, fArr, (int) c1641o0.f24003c));
        }
        Double d7 = c1639n0.f23999f;
        if (d7 != null) {
            interfaceC1651u.j(d7.doubleValue());
        }
        interfaceC1651u.g(c1639n0.f23997d);
        interfaceC1651u.c((int) c1639n0.f23998e);
        return c1639n0.f23994a;
    }

    public static void i(C1652u0 c1652u0, InterfaceC1638n interfaceC1638n) {
        int i10;
        U u = c1652u0.f24032b;
        if (u != null) {
            C1648s0 c1648s0 = u.f23864a;
            interfaceC1638n.g(c1648s0 == null ? null : new LatLngBounds(m(c1648s0.f24024b), m(c1648s0.f24023a)));
        }
        Boolean bool = c1652u0.f24031a;
        if (bool != null) {
            interfaceC1638n.setCompassEnabled(bool.booleanValue());
        }
        Boolean bool2 = c1652u0.f24035e;
        if (bool2 != null) {
            interfaceC1638n.setMapToolbarEnabled(bool2.booleanValue());
        }
        EnumC1654v0 enumC1654v0 = c1652u0.f24033c;
        if (enumC1654v0 != null) {
            int ordinal = enumC1654v0.ordinal();
            if (ordinal != 0) {
                i10 = 1;
                if (ordinal != 1) {
                    i10 = 2;
                    if (ordinal != 2) {
                        i10 = 3;
                        if (ordinal != 3) {
                            i10 = 4;
                            if (ordinal != 4) {
                                throw new IncompatibleClassChangeError();
                            }
                        }
                    }
                }
            } else {
                i10 = 0;
            }
            interfaceC1638n.setMapType(i10);
        }
        L0 l02 = c1652u0.f24034d;
        if (l02 != null) {
            Double d7 = l02.f23820a;
            Float valueOf = d7 == null ? null : Float.valueOf(d7.floatValue());
            Double d8 = l02.f23821b;
            interfaceC1638n.setMinMaxZoomPreference(valueOf, d8 != null ? Float.valueOf(d8.floatValue()) : null);
        }
        C1635l0 c1635l0 = c1652u0.n;
        if (c1635l0 != null) {
            interfaceC1638n.setPadding((float) c1635l0.f23975a, (float) c1635l0.f23977c, (float) c1635l0.f23976b, (float) c1635l0.f23978d);
        }
        Boolean bool3 = c1652u0.f24036f;
        if (bool3 != null) {
            interfaceC1638n.setRotateGesturesEnabled(bool3.booleanValue());
        }
        Boolean bool4 = c1652u0.f24037g;
        if (bool4 != null) {
            interfaceC1638n.setScrollGesturesEnabled(bool4.booleanValue());
        }
        Boolean bool5 = c1652u0.f24038h;
        if (bool5 != null) {
            interfaceC1638n.setTiltGesturesEnabled(bool5.booleanValue());
        }
        Boolean bool6 = c1652u0.f24039i;
        if (bool6 != null) {
            interfaceC1638n.setTrackCameraPosition(bool6.booleanValue());
        }
        Boolean bool7 = c1652u0.f24041k;
        if (bool7 != null) {
            interfaceC1638n.setZoomGesturesEnabled(bool7.booleanValue());
        }
        Boolean bool8 = c1652u0.f24046r;
        if (bool8 != null) {
            interfaceC1638n.f(bool8.booleanValue());
        }
        Boolean bool9 = c1652u0.f24042l;
        if (bool9 != null) {
            interfaceC1638n.setMyLocationEnabled(bool9.booleanValue());
        }
        Boolean bool10 = c1652u0.f24040j;
        if (bool10 != null) {
            interfaceC1638n.setZoomControlsEnabled(bool10.booleanValue());
        }
        Boolean bool11 = c1652u0.m;
        if (bool11 != null) {
            interfaceC1638n.setMyLocationButtonEnabled(bool11.booleanValue());
        }
        Boolean bool12 = c1652u0.f24043o;
        if (bool12 != null) {
            interfaceC1638n.setIndoorEnabled(bool12.booleanValue());
        }
        Boolean bool13 = c1652u0.f24044p;
        if (bool13 != null) {
            interfaceC1638n.setTrafficEnabled(bool13.booleanValue());
        }
        Boolean bool14 = c1652u0.f24045q;
        if (bool14 != null) {
            interfaceC1638n.setBuildingsEnabled(bool14.booleanValue());
        }
        String str = c1652u0.u;
        if (str != null) {
            interfaceC1638n.h(str);
        }
    }

    public static void j(x0 x0Var, I i10, AssetManager assetManager, float f6, C1123a c1123a) {
        int i11;
        i10.setAlpha((float) x0Var.f24067a);
        C1633k0 c1633k0 = x0Var.f24068b;
        i10.setAnchor((float) c1633k0.f23971a, (float) c1633k0.f23972b);
        i10.a(x0Var.f24069c);
        i10.setDraggable(x0Var.f24070d);
        i10.setFlat(x0Var.f24071e);
        i10.c(p(x0Var.f24072f, assetManager, f6, c1123a));
        C1643p0 c1643p0 = x0Var.f24073g;
        String str = c1643p0.f24007a;
        if (str != null) {
            i10.setInfoWindowText(str, c1643p0.f24008b);
        }
        C1633k0 c1633k02 = c1643p0.f24009c;
        i10.setInfoWindowAnchor((float) c1633k02.f23971a, (float) c1633k02.f23972b);
        C1646r0 c1646r0 = x0Var.f24074h;
        i10.b(new LatLng(c1646r0.f24014a, c1646r0.f24015b));
        i10.setRotation((float) x0Var.f24075i);
        i10.setVisible(x0Var.f24076j);
        i10.setZIndex((float) x0Var.f24077k);
        int ordinal = x0Var.n.ordinal();
        if (ordinal != 0) {
            i11 = 2;
            if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new IncompatibleClassChangeError();
                }
                i11 = 1;
            }
        } else {
            i11 = 0;
        }
        i10.d(i11);
    }

    public static String k(E0 e02, N0 n02) {
        n02.a(e02.f23757b);
        n02.setGeodesic(e02.f23759d);
        n02.setVisible(e02.f23762g);
        n02.setFillColor((int) e02.f23758c.f23934a);
        n02.setStrokeColor((int) e02.f23763h.f23934a);
        n02.setStrokeWidth(e02.f23764i);
        n02.setZIndex(e02.f23765j);
        n02.b(o(e02.f23760e));
        List list = e02.f23761f;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(o((List) it.next()));
        }
        n02.e(arrayList);
        return e02.f23756a;
    }

    public static String l(F0 f02, P0 p02, AssetManager assetManager, float f6) {
        int i10;
        ArrayList arrayList;
        p02.a(f02.f23768b);
        p02.setColor((int) f02.f23769c.f23934a);
        p02.c(c(f02.f23775i, assetManager, f6));
        p02.f(c(f02.f23774h, assetManager, f6));
        p02.setGeodesic(f02.f23770d);
        int ordinal = f02.f23771e.ordinal();
        if (ordinal == 0) {
            i10 = 0;
        } else if (ordinal == 1) {
            i10 = 1;
        } else {
            if (ordinal != 2) {
                throw new IncompatibleClassChangeError();
            }
            i10 = 2;
        }
        p02.setJointType(i10);
        p02.setVisible(f02.f23776j);
        p02.setWidth(f02.f23777k);
        p02.setZIndex(f02.f23778l);
        p02.b(o(f02.f23773g));
        List<B0> list = f02.f23772f;
        if (list.isEmpty()) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (B0 b0 : list) {
                C0 c0 = b0.f23744a;
                Double d7 = b0.f23745b;
                int ordinal2 = c0.ordinal();
                if (ordinal2 == 0) {
                    arrayList2.add(new Dot());
                } else if (ordinal2 == 1) {
                    arrayList2.add(new Dash(d7.floatValue()));
                } else if (ordinal2 == 2) {
                    arrayList2.add(new Gap(d7.floatValue()));
                }
            }
            arrayList = arrayList2;
        }
        p02.d(arrayList);
        return f02.f23767a;
    }

    public static LatLng m(C1646r0 c1646r0) {
        return new LatLng(c1646r0.f24014a, c1646r0.f24015b);
    }

    public static C1646r0 n(LatLng latLng) {
        return new C1646r0(latLng.f30723a, latLng.f30724b);
    }

    public static ArrayList o(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1646r0 c1646r0 = (C1646r0) it.next();
            arrayList.add(new LatLng(c1646r0.f24014a, c1646r0.f24015b));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01dc, code lost:
    
        r8 = java.lang.Double.valueOf(r0.doubleValue() * r10).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012c, code lost:
    
        r8 = java.lang.Double.valueOf(r2.doubleValue() * r10).intValue();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static lc.C4151b p(ci.K r8, android.content.res.AssetManager r9, float r10, a4.C1123a r11) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ci.AbstractC1626h.p(ci.K, android.content.res.AssetManager, float, a4.a):lc.b");
    }

    public static int q(G0 g02) {
        if (g02 == null) {
            return 0;
        }
        int ordinal = g02.ordinal();
        if (ordinal == 0) {
            return 1;
        }
        if (ordinal == 1) {
            return 2;
        }
        throw new IncompatibleClassChangeError();
    }

    public static Bitmap r(Bitmap bitmap, float f6) {
        return (Math.abs(f6 - 1.0f) <= 0.001f || f6 <= BitmapDescriptorFactory.HUE_RED) ? bitmap : s(bitmap, (int) (bitmap.getWidth() * f6), (int) (bitmap.getHeight() * f6));
    }

    public static Bitmap s(Bitmap bitmap, int i10, int i11) {
        return (i10 <= 0 || i11 <= 0) ? bitmap : (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) ? bitmap : Bitmap.createScaledBitmap(bitmap, i10, i11, true);
    }
}
