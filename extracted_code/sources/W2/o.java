package W2;

import C2.P;
import Qk.AbstractC0744z;
import V7.C1001f;
import a3.C1121c;
import a4.C1123a;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import android.content.Context;
import android.graphics.Region;
import android.location.Location;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.UserManager;
import c5.C1582a;
import c5.C1583b;
import c5.C1585d;
import c8.C1598a;
import ci.InterfaceC1644q;
import ci.InterfaceC1651u;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.component.ApmPaymentContextHandler;
import com.checkout.components.interfaces.component.PaymentStateWriter;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.rememberme.CheckoutRememberMeFactory;
import com.fingerprintjs.android.fpjs_pro_internal.InterfaceC2026z0;
import com.fingerprintjs.android.fpjs_pro_internal.K0;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.internal.identity.AbstractC2105k;
import com.google.android.gms.internal.identity.C2104j;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.gms.internal.identity.T;
import com.google.android.gms.internal.identity.zzj;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import de.C2957h;
import hd.C3587t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import lc.C4151b;
import o2.C4479d;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import rh.InterfaceC4723b;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class o implements PaymentStateWriter, ApmPaymentContextHandler, ge.c, Zk.b, g3.r, InterfaceC4723b, InterfaceC1644q, InterfaceC1651u, InterfaceC2026z0, K0, RemoteCall {

    /* renamed from: c, reason: collision with root package name */
    public static int f17399c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f17400d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f17401e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static int f17402f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f17403g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static int f17404h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f17405i = 1;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17406a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17407b;

    public /* synthetic */ o(int i10, Object obj) {
        this.f17406a = i10;
        this.f17407b = obj;
    }

    public static int l() {
        int i10 = f17402f;
        int i11 = i10 % 5903301;
        f17402f = i10 + 1;
        if (i11 != 0) {
            return f17403g;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f17403g = elapsedRealtime;
        return elapsedRealtime;
    }

    public static final /* synthetic */ UserManager m(o oVar) {
        int i10 = f17401e;
        f17400d = ((i10 ^ 43) + ((i10 & 43) << 1)) % 128;
        UserManager userManager = (UserManager) oVar.f17407b;
        int i11 = ((i10 | 67) << 1) - (i10 ^ 67);
        f17400d = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 60 / 0;
        }
        return userManager;
    }

    @Override // ci.InterfaceC1644q
    public void a(C4151b c4151b) {
        GroundOverlayOptions groundOverlayOptions = (GroundOverlayOptions) this.f17407b;
        groundOverlayOptions.getClass();
        Preconditions.checkNotNull(c4151b, "imageDescriptor must not be null");
        groundOverlayOptions.f30711a = c4151b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        C4874j c4874j = (C4874j) obj2;
        switch (this.f17406a) {
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                ((BiConsumer) this.f17407b).accept((Api.AnyClient) obj, c4874j);
                return;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                Api api = C2104j.m;
                ((com.google.android.gms.internal.identity.F) obj).j((LastLocationRequest) this.f17407b, c4874j);
                return;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                com.google.android.gms.internal.identity.F f6 = (com.google.android.gms.internal.identity.F) obj;
                Api api2 = C2104j.m;
                Location location = (Location) this.f17407b;
                f6.getClass();
                if (!f6.i(com.google.android.gms.location.n.f30647e)) {
                    T t9 = (T) f6.getService();
                    Parcel I02 = t9.I0();
                    AbstractC2105k.b(I02, location);
                    t9.L0(13, I02);
                    c4874j.b(null);
                    return;
                }
                T t10 = (T) f6.getService();
                com.google.android.gms.internal.identity.u uVar = new com.google.android.gms.internal.identity.u(null, c4874j);
                Parcel I03 = t10.I0();
                AbstractC2105k.b(I03, location);
                I03.writeStrongBinder(uVar);
                t10.L0(85, I03);
                return;
            default:
                com.google.android.gms.internal.identity.F f10 = (com.google.android.gms.internal.identity.F) obj;
                Api api3 = C2104j.m;
                ListenerHolder.ListenerKey listenerKey = ((ListenerHolder) this.f17407b).getListenerKey();
                if (listenerKey != null) {
                    synchronized (f10.f29493M) {
                        try {
                            com.google.android.gms.internal.identity.w wVar = (com.google.android.gms.internal.identity.w) f10.f29493M.remove(listenerKey);
                            if (wVar == null) {
                                c4874j.b(Boolean.FALSE);
                                return;
                            }
                            synchronized (wVar) {
                                wVar.f29532q.clear();
                            }
                            T t11 = (T) f10.getService();
                            zzj zzjVar = new zzj(2, null, wVar, new com.google.android.gms.internal.identity.r(Boolean.TRUE, c4874j));
                            Parcel I04 = t11.I0();
                            AbstractC2105k.b(I04, zzjVar);
                            t11.L0(75, I04);
                            return;
                        } finally {
                        }
                    }
                }
                return;
        }
    }

    @Override // ci.InterfaceC1644q
    public void b(LatLng latLng, Float f6, Float f10) {
        GroundOverlayOptions groundOverlayOptions = (GroundOverlayOptions) this.f17407b;
        if (f10 == null) {
            float floatValue = f6.floatValue();
            Preconditions.checkState(groundOverlayOptions.f30715e == null, "Position has already been set using positionFromBounds");
            Preconditions.checkArgument(true, "Location must be specified");
            Preconditions.checkArgument(floatValue >= BitmapDescriptorFactory.HUE_RED, "Width must be non-negative");
            groundOverlayOptions.f30712b = latLng;
            groundOverlayOptions.f30713c = floatValue;
            groundOverlayOptions.f30714d = -1.0f;
            return;
        }
        float floatValue2 = f6.floatValue();
        float floatValue3 = f10.floatValue();
        Preconditions.checkState(groundOverlayOptions.f30715e == null, "Position has already been set using positionFromBounds");
        Preconditions.checkArgument(true, "Location must be specified");
        Preconditions.checkArgument(floatValue2 >= BitmapDescriptorFactory.HUE_RED, "Width must be non-negative");
        Preconditions.checkArgument(floatValue3 >= BitmapDescriptorFactory.HUE_RED, "Height must be non-negative");
        groundOverlayOptions.f30712b = latLng;
        groundOverlayOptions.f30713c = floatValue2;
        groundOverlayOptions.f30714d = floatValue3;
    }

    @Override // ci.InterfaceC1651u
    public void c(int i10) {
        ((bf.b) this.f17407b).f23098b = i10;
        if (10 > i10 || i10 >= 51) {
            throw new IllegalArgumentException("Radius not within bounds.");
        }
    }

    @Override // Zk.b
    public Iterable d(Object obj) {
        Zj.o oVar = (Zj.o) this.f17407b;
        Collection k10 = ((InterfaceC1186e) obj).v().k();
        Intrinsics.c(k10, "it.typeConstructor.supertypes");
        ArrayList arrayList = new ArrayList();
        Iterator it = k10.iterator();
        while (it.hasNext()) {
            InterfaceC1188g j10 = ((AbstractC0744z) it.next()).x().j();
            InterfaceC1188g c32 = j10 != null ? j10.c3() : null;
            InterfaceC1186e interfaceC1186e = c32 instanceof InterfaceC1186e ? (InterfaceC1186e) c32 : null;
            nk.j f6 = interfaceC1186e != null ? oVar.f(interfaceC1186e) : null;
            if (f6 != null) {
                arrayList.add(f6);
            }
        }
        return arrayList;
    }

    @Override // ci.InterfaceC1644q
    public void e(LatLngBounds latLngBounds) {
        GroundOverlayOptions groundOverlayOptions = (GroundOverlayOptions) this.f17407b;
        LatLng latLng = groundOverlayOptions.f30712b;
        Preconditions.checkState(latLng == null, "Position has already been set using position: ".concat(String.valueOf(latLng)));
        groundOverlayOptions.f30715e = latLngBounds;
    }

    @Override // ge.c
    public Object f(C2957h c2957h, Object obj, Object obj2) {
        Integer num = (Integer) obj2;
        return Integer.valueOf(((ge.d) this.f17407b).s(c2957h) == null ? num.intValue() + 1 : num.intValue());
    }

    @Override // ci.InterfaceC1651u
    public void g(double d7) {
        ((bf.b) this.f17407b).f23100d = d7;
        if (0.0d > d7 || d7 > 1.0d) {
            throw new IllegalArgumentException("Opacity must be in range [0, 1]");
        }
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f17406a) {
            case 15:
                Environment environment = (Environment) ((o) this.f17407b).f17407b;
                if (environment != null) {
                    return environment;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            case 16:
                C1598a c1598a = (C1598a) this.f17407b;
                return new CheckoutRememberMeFactory(c1598a.f23590a, c1598a.f23591b, c1598a.f23592c);
            default:
                ((C1123a) this.f17407b).getClass();
                return new P9.m(3);
        }
    }

    @Override // ci.InterfaceC1651u
    public void h(E6.m mVar) {
        bf.b bVar = (bf.b) this.f17407b;
        bVar.getClass();
        bVar.f23099c = mVar;
    }

    @Override // ci.InterfaceC1651u
    public void i(ArrayList arrayList) {
        bf.b bVar = (bf.b) this.f17407b;
        bVar.getClass();
        bVar.f23097a = arrayList;
        if (!(!arrayList.isEmpty())) {
            throw new IllegalArgumentException("No input points.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    @Override // com.checkout.components.interfaces.component.ApmPaymentContextHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(java.lang.String r18, java.util.Map r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W2.o.invoke(java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ci.InterfaceC1651u
    public void j(double d7) {
        ((bf.b) this.f17407b).f23101e = d7;
    }

    @Override // g3.r
    public Object k(Uri uri, F2.j jVar) {
        try {
            XmlPullParser newPullParser = ((XmlPullParserFactory) this.f17407b).newPullParser();
            newPullParser.setInput(jVar, null);
            return (C1121c) new a3.h(uri.toString()).e(newPullParser);
        } catch (XmlPullParserException e10) {
            if (e10.getDetail() instanceof IOException) {
                throw ((IOException) e10.getDetail());
            }
            throw z2.F.b(null, e10);
        }
    }

    public void n(String str, String str2) {
        C2111q c2111q = (C2111q) this.f17407b;
        String a2 = p.a(str.trim());
        String trim = str2.trim();
        c2111q.getClass();
        Vb.c.g(a2, trim);
        C3587t c3587t = (C3587t) c2111q.f29522b;
        if (c3587t == null) {
            c3587t = C3587t.a();
            c2111q.f29522b = c3587t;
        }
        hd.B b7 = (hd.B) c3587t.get(a2);
        if (b7 == null) {
            b7 = hd.J.A(4);
            C3587t c3587t2 = (C3587t) c2111q.f29522b;
            if (c3587t2 == null) {
                c3587t2 = C3587t.a();
                c2111q.f29522b = c3587t2;
            }
            c3587t2.put(a2, b7);
        }
        b7.a(trim);
    }

    public void o(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = (String) list.get(i10);
            String str2 = P.f2293a;
            String[] split = str.split(":\\s?", 2);
            if (split.length == 2) {
                n(split[0], split[1]);
            }
        }
    }

    public Rf.a p() {
        C1583b c2;
        A6.c cVar = (A6.c) this.f17407b;
        C1585d c1585d = (C1585d) cVar.f657d;
        synchronized (c1585d) {
            cVar.c(true);
            c2 = c1585d.c(((C1582a) cVar.f655b).f23538a);
        }
        if (c2 == null) {
            return null;
        }
        return new Rf.a(c2, 2);
    }

    public C4479d q(Context context) {
        Intrinsics.d(context, "context");
        return ((Km.f) this.f17407b).w(context);
    }

    public Boolean r() {
        return (Boolean) ((Km.f) this.f17407b).f9361c;
    }

    @Override // ci.InterfaceC1644q
    public void setAnchor(float f6, float f10) {
        GroundOverlayOptions groundOverlayOptions = (GroundOverlayOptions) this.f17407b;
        groundOverlayOptions.f30720j = f6;
        groundOverlayOptions.f30721k = f10;
    }

    @Override // ci.InterfaceC1644q
    public void setBearing(float f6) {
        ((GroundOverlayOptions) this.f17407b).f30716f = ((f6 % 360.0f) + 360.0f) % 360.0f;
    }

    @Override // ci.InterfaceC1644q
    public void setClickable(boolean z5) {
        ((GroundOverlayOptions) this.f17407b).f30722l = z5;
    }

    @Override // ci.InterfaceC1644q
    public void setTransparency(float f6) {
        GroundOverlayOptions groundOverlayOptions = (GroundOverlayOptions) this.f17407b;
        groundOverlayOptions.getClass();
        boolean z5 = false;
        if (f6 >= BitmapDescriptorFactory.HUE_RED && f6 <= 1.0f) {
            z5 = true;
        }
        Preconditions.checkArgument(z5, "Transparency must be in the range [0..1]");
        groundOverlayOptions.f30719i = f6;
    }

    @Override // ci.InterfaceC1644q
    public void setVisible(boolean z5) {
        ((GroundOverlayOptions) this.f17407b).f30718h = z5;
    }

    @Override // ci.InterfaceC1644q
    public void setZIndex(float f6) {
        ((GroundOverlayOptions) this.f17407b).f30717g = f6;
    }

    @Override // com.checkout.components.interfaces.component.PaymentStateWriter
    public void writeInProgress() {
        ((C1001f) this.f17407b).invoke(PaymentState.InProgress.INSTANCE);
    }

    public o(W7.k kVar, G8.p pVar, G8.w wVar) {
        this.f17406a = 2;
        this.f17407b = LazyKt.lazy(new B5.A(kVar, pVar, wVar, this));
    }

    public o(Environment environment) {
        this.f17406a = 14;
        Intrinsics.d(environment, "environment");
        this.f17407b = environment;
    }

    public o(Boolean bool, Set set) {
        this.f17406a = 18;
        this.f17407b = new Km.f(null, bool, set, null, null, 7);
    }

    public o(int i10) {
        this.f17406a = i10;
        switch (i10) {
            case 6:
                this.f17407b = new Handler(Looper.getMainLooper());
                return;
            case 9:
                this.f17407b = new HashSet();
                return;
            case 10:
                this.f17407b = new Region();
                return;
            case 11:
                try {
                    this.f17407b = XmlPullParserFactory.newInstance();
                    return;
                } catch (XmlPullParserException e10) {
                    throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
                }
            case 20:
                this.f17407b = new GroundOverlayOptions();
                return;
            case 21:
                bf.b bVar = new bf.b();
                bVar.f23098b = 20;
                bVar.f23099c = bf.d.f23104l;
                bVar.f23100d = 0.7d;
                this.f17407b = bVar;
                return;
            default:
                this.f17407b = new C2111q(23);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(String str, String str2, int i10) {
        this(0);
        this.f17406a = 0;
        n("User-Agent", str);
        n("CSeq", String.valueOf(i10));
        if (str2 != null) {
            n("Session", str2);
        }
    }
}
