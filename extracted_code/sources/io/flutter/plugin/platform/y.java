package io.flutter.plugin.platform;

import D4.AbstractC0258f;
import M0.G;
import O4.C0650q;
import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.Surface;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.VisibleRegion;
import com.google.android.gms.measurement.AppMeasurementReceiver;
import com.google.android.gms.tasks.OnSuccessListener;
import com.oppwa.mobile.connect.BuildConfig;
import dc.C2912h0;
import de.C2957h;
import ec.InterfaceC3195c;
import h0.InterfaceC3475b0;
import h0.O0;
import i.C3620g;
import i.C3623j;
import ie.C3759b;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.sentry.C3850d1;
import io.sentry.IVersionDetector;
import io.sentry.PropagationContext;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import j2.C3909g;
import j5.InterfaceC3924d;
import java.io.IOException;
import java.net.URL;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import je.InterfaceC3940a;
import je.InterfaceC3941b;
import kj.C4051a;
import kotlin.jvm.internal.Intrinsics;
import nc.C4372c0;
import nc.C4390i0;
import nc.EnumC4383g;
import nc.EnumC4414s0;
import nc.Q0;
import nc.S;
import qa.C4652a;

/* loaded from: classes4.dex */
public final class y implements k, IVersionDetector, InterfaceC3924d, InterfaceC3941b, OnSuccessListener, Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47494a;

    /* renamed from: b, reason: collision with root package name */
    public Object f47495b;

    public /* synthetic */ y(int i10, Object obj) {
        this.f47494a = i10;
        this.f47495b = obj;
    }

    public static /* synthetic */ PropagationContext d(y yVar) {
        return (PropagationContext) yVar.f47495b;
    }

    public static Long m(String str) {
        String trim = str.trim();
        try {
            if (trim.endsWith("GB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1073741824);
            }
            if (trim.endsWith("MB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * SentryOptions.MAX_EVENT_SIZE_BYTES);
            }
            if (trim.endsWith("KB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1024);
            }
            if (trim.endsWith("B")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 1)));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Double o(String str) {
        String trim = str.trim();
        if (trim.equals("0")) {
            return Double.valueOf(0.0d);
        }
        if (trim.endsWith("ms")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)));
        }
        if (trim.endsWith("ns")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)) / 1000000.0d);
        }
        if (trim.endsWith("us")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)) / 1000.0d);
        }
        if (trim.endsWith("s")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 1)) * 1000.0d);
        }
        return null;
    }

    public static y p(Activity activity, C0650q c0650q) {
        if (!(activity instanceof e.n)) {
            return null;
        }
        return new y(2, ((e.n) activity).getActivityResultRegistry().d("sentry_user_feedback_screenshot_picker", new j.c(false), new Va.j(27, c0650q)));
    }

    @Override // io.flutter.plugin.platform.k
    public void a(int i10, int i11) {
        ((TextureRegistry$SurfaceProducer) this.f47495b).setSize(i10, i11);
    }

    @Override // nc.Q0, nc.U
    public /* synthetic */ void b(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((C4390i0) this.f47495b).i(i10, th2, bArr);
    }

    @Override // je.InterfaceC3941b
    public y c() {
        return this;
    }

    public void e(lj.p pVar) {
        Ca.j jVar = (Ca.j) ((g3.n) this.f47495b).f45182b;
        if (pVar != null) {
            lj.h.f51491r.fine("reconnect attempt error");
            lj.h hVar = (lj.h) jVar.f2678b;
            hVar.f51494d = false;
            hVar.i();
            ((lj.h) jVar.f2678b).a("reconnect_error", pVar);
            return;
        }
        lj.h.f51491r.fine("reconnect success");
        lj.h hVar2 = (lj.h) jVar.f2678b;
        C4051a c4051a = hVar2.f51497g;
        int i10 = c4051a.f50719c;
        hVar2.f51494d = false;
        c4051a.f50719c = 0;
        hVar2.a("reconnect", Integer.valueOf(i10));
    }

    public O0 f() {
        h2.j a2 = h2.j.a();
        if (a2.c() == 1) {
            return new l1.k(true);
        }
        InterfaceC3475b0 j10 = androidx.compose.runtime.d.j(Boolean.FALSE);
        a2.h(new l1.g(j10, this));
        return j10;
    }

    public io.sentry.protocol.c g() {
        if (((io.sentry.protocol.c) this.f47495b) == null) {
            this.f47495b = new io.sentry.protocol.c();
        }
        return (io.sentry.protocol.c) this.f47495b;
    }

    @Override // io.flutter.plugin.platform.k
    public int getHeight() {
        return ((TextureRegistry$SurfaceProducer) this.f47495b).getHeight();
    }

    @Override // io.flutter.plugin.platform.k
    public long getId() {
        return ((TextureRegistry$SurfaceProducer) this.f47495b).id();
    }

    @Override // je.InterfaceC3941b
    public le.k getIndex() {
        return (le.k) this.f47495b;
    }

    @Override // io.flutter.plugin.platform.k
    public Surface getSurface() {
        return ((TextureRegistry$SurfaceProducer) this.f47495b).getSurface();
    }

    @Override // io.flutter.plugin.platform.k
    public int getWidth() {
        return ((TextureRegistry$SurfaceProducer) this.f47495b).getWidth();
    }

    @Override // je.InterfaceC3941b
    public le.l h(le.l lVar, le.c cVar, le.r rVar, C2957h c2957h, InterfaceC3940a interfaceC3940a, Ih.g gVar) {
        ge.k.b("The index must match the filter", lVar.f51408c == ((le.k) this.f47495b));
        le.r rVar2 = lVar.f51406a;
        le.r B02 = rVar2.B0(cVar);
        if (!B02.p0(c2957h).equals(rVar.p0(c2957h)) || B02.isEmpty() != rVar.isEmpty()) {
            if (gVar != null) {
                if (rVar.isEmpty()) {
                    if (rVar2.n0(cVar)) {
                        gVar.i(new C3759b(1, le.l.n(B02), cVar, null, null));
                    } else {
                        ge.k.b("A child remove without an old child only makes sense on a leaf node", rVar2.F0());
                    }
                } else if (B02.isEmpty()) {
                    gVar.i(new C3759b(2, le.l.n(rVar), cVar, null, null));
                } else {
                    gVar.i(new C3759b(4, le.l.n(rVar), cVar, null, le.l.n(B02)));
                }
            }
            if (!rVar2.F0() || !rVar.isEmpty()) {
                return lVar.r(cVar, rVar);
            }
        }
        return lVar;
    }

    @Override // je.InterfaceC3941b
    public le.l i(le.l lVar, le.l lVar2, Ih.g gVar) {
        boolean z5 = lVar2.f51408c == ((le.k) this.f47495b);
        le.r<le.p> rVar = lVar2.f51406a;
        ge.k.b("Can't use IndexedNode that doesn't have filter's index", z5);
        if (gVar != null) {
            le.r<le.p> rVar2 = lVar.f51406a;
            for (le.p pVar : rVar2) {
                if (!rVar.n0(pVar.f51415a)) {
                    gVar.i(new C3759b(1, le.l.n(pVar.f51416b), pVar.f51415a, null, null));
                }
            }
            if (!rVar.F0()) {
                for (le.p pVar2 : rVar) {
                    le.c cVar = pVar2.f51415a;
                    le.r rVar3 = pVar2.f51416b;
                    if (rVar2.n0(cVar)) {
                        le.r B02 = rVar2.B0(cVar);
                        if (!B02.equals(rVar3)) {
                            gVar.i(new C3759b(4, le.l.n(rVar3), cVar, null, le.l.n(B02)));
                        }
                    } else {
                        gVar.i(new C3759b(2, le.l.n(rVar3), cVar, null, null));
                    }
                }
            }
        }
        return lVar2;
    }

    @Override // io.sentry.IVersionDetector
    public boolean j() {
        if (io.sentry.internal.a.f49146c == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = io.sentry.internal.a.f49147d;
            autoClosableReentrantLock.a();
            try {
                if (io.sentry.internal.a.f49146c == null) {
                    io.sentry.internal.a.f49146c = new io.sentry.internal.a();
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        io.sentry.internal.a aVar = io.sentry.internal.a.f49146c;
        if (!aVar.f49148a) {
            try {
                AutoClosableReentrantLock autoClosableReentrantLock2 = aVar.f49149b;
                autoClosableReentrantLock2.a();
                try {
                    if (!aVar.f49148a) {
                        Enumeration<URL> resources = ClassLoader.getSystemClassLoader().getResources("META-INF/MANIFEST.MF");
                        while (resources.hasMoreElements()) {
                            try {
                                Attributes mainAttributes = new Manifest(resources.nextElement().openStream()).getMainAttributes();
                                if (mainAttributes != null) {
                                    String value = mainAttributes.getValue("Sentry-Opentelemetry-SDK-Name");
                                    String value2 = mainAttributes.getValue("Implementation-Version");
                                    String value3 = mainAttributes.getValue("Sentry-SDK-Name");
                                    String value4 = mainAttributes.getValue("Sentry-SDK-Package-Name");
                                    if (value != null && value2 != null) {
                                        String value5 = mainAttributes.getValue("Sentry-Opentelemetry-Version-Name");
                                        if (value5 != null) {
                                            C3850d1.d().b("maven:io.opentelemetry:opentelemetry-sdk", value5);
                                            C3850d1.d().a("OpenTelemetry");
                                        }
                                        String value6 = mainAttributes.getValue("Sentry-Opentelemetry-Javaagent-Version-Name");
                                        if (value6 != null) {
                                            C3850d1.d().b("maven:io.opentelemetry.javaagent:opentelemetry-javaagent", value6);
                                            C3850d1.d().a("OpenTelemetry-Agent");
                                        }
                                        if (value.equals("sentry.java.opentelemetry.agentless")) {
                                            C3850d1.d().a("OpenTelemetry-Agentless");
                                        }
                                        if (value.equals("sentry.java.opentelemetry.agentless-spring")) {
                                            C3850d1.d().a("OpenTelemetry-Agentless-Spring");
                                        }
                                    }
                                    if (value3 != null && value2 != null && value4 != null && value3.startsWith("sentry.java")) {
                                        C3850d1.d().b(value4, value2);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    autoClosableReentrantLock2.close();
                } finally {
                }
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                aVar.f49148a = true;
                throw th4;
            }
            aVar.f49148a = true;
        }
        return C3850d1.d().c(((SentryOptions) this.f47495b).getFatalLogger());
    }

    public VisibleRegion k() {
        try {
            kc.b bVar = (kc.b) this.f47495b;
            Parcel G02 = bVar.G0(3, bVar.H0());
            VisibleRegion visibleRegion = (VisibleRegion) ec.r.a(G02, VisibleRegion.CREATOR);
            G02.recycle();
            return visibleRegion;
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public void l() {
        C3620g c3620g = (C3620g) this.f47495b;
        int e10 = AbstractC0258f.e();
        C3623j c3623j = new C3623j();
        c3623j.f46507a = j.f.f49722a;
        AbstractC0258f.e();
        c3623j.f46507a = j.g.f49723a;
        c3623j.f46508b = e10;
        c3623j.f46509c = j.e.f49721a;
        c3620g.a(c3623j);
    }

    @Override // je.InterfaceC3941b
    public le.l n(le.l lVar, le.r rVar) {
        return lVar.f51406a.isEmpty() ? lVar : new le.l(lVar.f51406a.z0(rVar), lVar.f51408c, lVar.f51407b);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public /* synthetic */ void onSuccess(Object obj) {
        ((G) this.f47495b).invoke(obj);
    }

    @Override // je.InterfaceC3941b
    public boolean q() {
        return false;
    }

    public void r(int i10, String str, List list, boolean z5, boolean z6) {
        Kl.b bVar;
        C4372c0 c4372c0 = (C4372c0) this.f47495b;
        int i11 = i10 - 1;
        if (i11 == 0) {
            S s6 = ((C4390i0) c4372c0.f50144b).f52673g;
            C4390i0.m(s6);
            bVar = s6.n;
        } else if (i11 != 1) {
            if (i11 == 3) {
                S s10 = ((C4390i0) c4372c0.f50144b).f52673g;
                C4390i0.m(s10);
                bVar = s10.f52434o;
            } else if (i11 != 4) {
                S s11 = ((C4390i0) c4372c0.f50144b).f52673g;
                C4390i0.m(s11);
                bVar = s11.m;
            } else if (z5) {
                S s12 = ((C4390i0) c4372c0.f50144b).f52673g;
                C4390i0.m(s12);
                bVar = s12.f52432k;
            } else if (z6) {
                S s13 = ((C4390i0) c4372c0.f50144b).f52673g;
                C4390i0.m(s13);
                bVar = s13.f52431j;
            } else {
                S s14 = ((C4390i0) c4372c0.f50144b).f52673g;
                C4390i0.m(s14);
                bVar = s14.f52433l;
            }
        } else if (z5) {
            S s15 = ((C4390i0) c4372c0.f50144b).f52673g;
            C4390i0.m(s15);
            bVar = s15.f52429h;
        } else if (z6) {
            S s16 = ((C4390i0) c4372c0.f50144b).f52673g;
            C4390i0.m(s16);
            bVar = s16.f52428g;
        } else {
            S s17 = ((C4390i0) c4372c0.f50144b).f52673g;
            C4390i0.m(s17);
            bVar = s17.f52430i;
        }
        int size = list.size();
        if (size == 1) {
            bVar.c(list.get(0), str);
            return;
        }
        if (size == 2) {
            bVar.d(list.get(0), list.get(1), str);
        } else if (size != 3) {
            bVar.b(str);
        } else {
            bVar.e(str, list.get(0), list.get(1), list.get(2));
        }
    }

    @Override // io.flutter.plugin.platform.k
    public void release() {
        ((TextureRegistry$SurfaceProducer) this.f47495b).release();
        this.f47495b = null;
    }

    public void s(EnumC4414s0 enumC4414s0, int i10) {
        EnumC4383g enumC4383g;
        if (i10 != -30) {
            if (i10 != -20) {
                if (i10 == -10) {
                    enumC4383g = EnumC4383g.MANIFEST;
                } else if (i10 != 0) {
                    enumC4383g = i10 != 30 ? EnumC4383g.UNSET : EnumC4383g.INITIALIZATION;
                }
            }
            enumC4383g = EnumC4383g.API;
        } else {
            enumC4383g = EnumC4383g.TCF;
        }
        ((EnumMap) this.f47495b).put((EnumMap) enumC4414s0, (EnumC4414s0) enumC4383g);
    }

    @Override // io.flutter.plugin.platform.k
    public void scheduleFrame() {
        ((TextureRegistry$SurfaceProducer) this.f47495b).scheduleFrame();
    }

    public void t(EnumC4414s0 enumC4414s0, EnumC4383g enumC4383g) {
        ((EnumMap) this.f47495b).put((EnumMap) enumC4414s0, (EnumC4414s0) enumC4383g);
    }

    public String toString() {
        switch (this.f47494a) {
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                StringBuilder sb2 = new StringBuilder("1");
                for (EnumC4414s0 enumC4414s0 : EnumC4414s0.values()) {
                    EnumC4383g enumC4383g = (EnumC4383g) ((EnumMap) this.f47495b).get(enumC4414s0);
                    if (enumC4383g == null) {
                        enumC4383g = EnumC4383g.UNSET;
                    }
                    sb2.append(enumC4383g.f52630a);
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ y(int i10, boolean z5) {
        this.f47494a = i10;
    }

    public y(C4652a c4652a, ie.i iVar) {
        this.f47494a = 22;
        this.f47495b = c4652a;
    }

    public y(Ub.c cVar) {
        this.f47494a = 10;
        this.f47495b = (Ub.c) Preconditions.checkNotNull(cVar);
    }

    public y(Service service) {
        this.f47494a = 28;
        Preconditions.checkNotNull(service);
        this.f47495b = service;
    }

    public y(AppMeasurementReceiver appMeasurementReceiver) {
        this.f47494a = 25;
        Preconditions.checkNotNull(appMeasurementReceiver);
        this.f47495b = appMeasurementReceiver;
    }

    public y(InterfaceC3195c interfaceC3195c) {
        this.f47494a = 20;
        this.f47495b = (InterfaceC3195c) Preconditions.checkNotNull(interfaceC3195c);
    }

    public y(EnumMap enumMap) {
        this.f47494a = 24;
        EnumMap enumMap2 = new EnumMap(EnumC4414s0.class);
        this.f47495b = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public y(Context context) {
        Zc.d dVar;
        this.f47494a = 15;
        Intrinsics.d(context, "context");
        synchronized (Zc.y.class) {
            try {
                if (Zc.y.f19293a == null) {
                    Context applicationContext = context.getApplicationContext();
                    Zc.y.f19293a = new Zc.d(applicationContext != null ? applicationContext : context, 2);
                }
                dVar = Zc.y.f19293a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Zc.c cVar = (Zc.c) dVar.f19241b.a();
        Intrinsics.c(cVar, "create(...)");
        this.f47495b = cVar;
    }

    public y(A8.a aVar) {
        this.f47494a = 29;
        this.f47495b = new ConcurrentHashMap();
    }

    public y(TextView textView) {
        this.f47494a = 8;
        this.f47495b = new C3909g(textView);
    }

    public y(EditText editText) {
        this.f47494a = 7;
        this.f47495b = new C2912h0(editText);
    }

    public y(int i10) {
        this.f47494a = i10;
        switch (i10) {
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                this.f47495b = new EnumMap(EnumC4414s0.class);
                break;
            default:
                this.f47495b = null;
                break;
        }
    }
}
