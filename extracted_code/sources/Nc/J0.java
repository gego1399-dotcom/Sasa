package nc;

import android.app.ActivityManager;
import android.content.Context;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import ci.C1636m;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.C2618m;
import java.io.IOException;
import java.io.StringWriter;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import od.AbstractC4508m;
import q4.InterfaceC4643a;
import q4.InterfaceC4644b;
import r4.InterfaceC4697c;
import r4.InterfaceC4698d;
import r4.InterfaceC4699e;
import t4.C4850a;
import t4.C4855f;
import tc.C4874j;
import tc.C4877m;
import tc.InterfaceC4869e;
import tc.InterfaceC4871g;

/* loaded from: classes.dex */
public final class J0 implements J1, InterfaceC4644b, InterfaceC4699e, OnSuccessListener, OnFailureListener, InterfaceC4869e, InterfaceC4871g {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f52357c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52358a;

    /* renamed from: b, reason: collision with root package name */
    public Object f52359b;

    public /* synthetic */ J0(int i10, Object obj) {
        this.f52358a = i10;
        this.f52359b = obj;
    }

    public static ArrayList k(NetworkCapabilities networkCapabilities) {
        ArrayList arrayList = new ArrayList();
        if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
            arrayList.add("none");
            return arrayList;
        }
        if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(5)) {
            arrayList.add("wifi");
        }
        if (networkCapabilities.hasTransport(3)) {
            arrayList.add("ethernet");
        }
        if (networkCapabilities.hasTransport(4)) {
            arrayList.add("vpn");
        }
        if (networkCapabilities.hasTransport(0)) {
            arrayList.add("mobile");
        }
        if (networkCapabilities.hasTransport(2)) {
            arrayList.add("bluetooth");
        }
        if (Build.VERSION.SDK_INT >= 35 && networkCapabilities.hasTransport(10)) {
            arrayList.add("satellite");
        }
        if (arrayList.isEmpty() && networkCapabilities.hasCapability(12)) {
            arrayList.add("other");
        }
        if (arrayList.isEmpty()) {
            arrayList.add("none");
        }
        return arrayList;
    }

    @Override // nc.J1
    public void a(String str, String str2, Bundle bundle) {
        O0 o02 = (O0) this.f52359b;
        if (TextUtils.isEmpty(str)) {
            o02.F("auto", "_err", bundle);
        } else {
            o02.getClass();
            throw new IllegalStateException("Unexpected call on client side");
        }
    }

    @Override // tc.InterfaceC4869e
    public void b() {
        switch (this.f52358a) {
            case 10:
                ((CountDownLatch) this.f52359b).countDown();
                break;
            default:
                ((C4874j) this.f52359b).f55147a.s();
                break;
        }
    }

    @Override // r4.InterfaceC4699e
    public void c(InterfaceC4698d interfaceC4698d) {
        C4855f c4855f = (C4855f) this.f52359b;
        int length = c4855f.f55111d.length;
        for (int i10 = 1; i10 < length; i10++) {
            int i11 = c4855f.f55111d[i10];
            if (i11 == 1) {
                interfaceC4698d.r(i10, c4855f.f55112e[i10]);
            } else if (i11 == 2) {
                interfaceC4698d.Q(i10, c4855f.f55113f[i10]);
            } else if (i11 == 3) {
                String str = c4855f.f55114g[i10];
                Intrinsics.checkNotNull(str);
                interfaceC4698d.Z0(i10, str);
            } else if (i11 == 4) {
                byte[] bArr = c4855f.f55115h[i10];
                Intrinsics.checkNotNull(bArr);
                interfaceC4698d.s(i10, bArr);
            } else if (i11 == 5) {
                interfaceC4698d.t(i10);
            }
        }
    }

    @Override // q4.InterfaceC4644b
    public InterfaceC4643a d(String fileName) {
        Intrinsics.d(fileName, "fileName");
        InterfaceC4697c interfaceC4697c = (InterfaceC4697c) this.f52359b;
        String databaseName = interfaceC4697c.getDatabaseName();
        if (databaseName == null) {
            if (!Intrinsics.areEqual(fileName, ":memory:")) {
                throw new IllegalArgumentException(A.B.m("This driver is configured to open an in-memory database but a file-based named '", fileName, "' was requested.").toString());
            }
        } else if (!Intrinsics.areEqual(databaseName, fileName) && !Intrinsics.areEqual(StringsKt.Y1('/', databaseName, databaseName), StringsKt.Y1('/', fileName, fileName))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + interfaceC4697c.getDatabaseName() + "' but '" + fileName + "' was requested.").toString());
        }
        return new C4850a(interfaceC4697c.getWritableDatabase());
    }

    @Override // r4.InterfaceC4699e
    public String e() {
        return ((C4855f) this.f52359b).f55118b;
    }

    public void f(int i10, boolean z5) {
        C1636m c1636m = (C1636m) this.f52359b;
        if (z5) {
            c1636m.a(i10);
        } else {
            c1636m.getClass();
        }
    }

    @Override // q4.InterfaceC4644b
    public boolean g() {
        return true;
    }

    public synchronized void h(Ad.b0 b0Var) {
        Ad.f0 i10;
        synchronized (this) {
            i10 = i(AbstractC4508m.d(b0Var), b0Var.q());
        }
        Ad.d0 d0Var = (Ad.d0) this.f52359b;
        d0Var.c();
        Ad.g0.n((Ad.g0) d0Var.f32986b, i10);
    }

    public synchronized Ad.f0 i(Ad.Y y6, Ad.r0 r0Var) {
        int b7;
        synchronized (this) {
            b7 = vd.m.b();
            while (m(b7)) {
                b7 = vd.m.b();
            }
        }
        return (Ad.f0) r1.a();
        if (r0Var == Ad.r0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        Ad.e0 v10 = Ad.f0.v();
        v10.c();
        Ad.f0.m((Ad.f0) v10.f32986b, y6);
        v10.c();
        Ad.f0.p((Ad.f0) v10.f32986b, b7);
        v10.c();
        Ad.f0.o((Ad.f0) v10.f32986b);
        v10.c();
        Ad.f0.n((Ad.f0) v10.f32986b, r0Var);
        return (Ad.f0) v10.a();
    }

    public String j(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            ue.d dVar = (ue.d) this.f52359b;
            ue.e eVar = new ue.e(stringWriter, dVar.f55484a, dVar.f55485b, dVar.f55486c, dVar.f55487d);
            eVar.h(obj);
            eVar.j();
            eVar.f55489b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public synchronized Rh.J l() {
        Ad.g0 g0Var;
        g0Var = (Ad.g0) ((Ad.d0) this.f52359b).a();
        if (g0Var.p() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        return new Rh.J(g0Var);
    }

    public synchronized boolean m(int i10) {
        Iterator it = Collections.unmodifiableList(((Ad.g0) ((Ad.d0) this.f52359b).f32986b).q()).iterator();
        while (it.hasNext()) {
            if (((Ad.f0) it.next()).r() == i10) {
                return true;
            }
        }
        return false;
    }

    public void n(Bundle bundle, String str) {
        HashSet hashSet = ya.o.f58431a;
        if (ya.E.a()) {
            za.j jVar = (za.j) this.f52359b;
            jVar.getClass();
            jVar.a(str, null, bundle, true, Ha.d.b());
        }
    }

    public Ad.Y o(AbstractC2615j abstractC2615j) {
        O4.M m = (O4.M) this.f52359b;
        try {
            ji.y f6 = m.f();
            AbstractC2606a u = f6.u(abstractC2615j);
            f6.A(u);
            AbstractC2606a g8 = f6.g(u);
            Ad.W t9 = Ad.Y.t();
            String d7 = m.d();
            t9.c();
            Ad.Y.m((Ad.Y) t9.f32986b, d7);
            try {
                int a2 = g8.a();
                byte[] bArr = new byte[a2];
                C2618m c2618m = new C2618m(a2, bArr);
                g8.d(c2618m);
                if (c2618m.f32959e - c2618m.f32960f != 0) {
                    throw new IllegalStateException("Did not write as much data as expected.");
                }
                C2613h c2613h = new C2613h(bArr);
                t9.c();
                Ad.Y.n((Ad.Y) t9.f32986b, c2613h);
                Ad.X g9 = m.g();
                t9.c();
                Ad.Y.o((Ad.Y) t9.f32986b, g9);
                return (Ad.Y) t9.a();
            } catch (IOException e10) {
                throw new RuntimeException(g8.b("ByteString"), e10);
            }
        } catch (com.google.crypto.tink.shaded.protobuf.F e11) {
            throw new GeneralSecurityException("Unexpected proto", e11);
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        ((CountDownLatch) this.f52359b).countDown();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f52358a) {
            case 9:
                ((InterfaceC4871g) this.f52359b).b();
                break;
            default:
                ((CountDownLatch) this.f52359b).countDown();
                break;
        }
    }

    public void p() {
        q1 q1Var = (q1) this.f52359b;
        q1Var.B();
        C4390i0 c4390i0 = (C4390i0) q1Var.f50144b;
        Z z5 = c4390i0.f52672f;
        C4390i0.k(z5);
        Clock clock = c4390i0.f52678l;
        if (z5.K(clock.currentTimeMillis())) {
            Z z6 = c4390i0.f52672f;
            C4390i0.k(z6);
            z6.m.b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52434o.b("Detected application was in foreground");
                r(clock.currentTimeMillis(), c4390i0.f52671e.M(null, AbstractC4427z.f52956e1) ? clock.elapsedRealtime() : 0L);
            }
        }
    }

    public void q(long j10, long j11) {
        q1 q1Var = (q1) this.f52359b;
        q1Var.B();
        q1Var.F();
        C4390i0 c4390i0 = (C4390i0) q1Var.f50144b;
        Z z5 = c4390i0.f52672f;
        C4390i0.k(z5);
        if (z5.K(j10)) {
            C4390i0.k(z5);
            z5.m.b(true);
            c4390i0.r().G();
        }
        C4390i0.k(z5);
        z5.f52547q.h(j10);
        if (z5.m.a()) {
            r(j10, j11);
        }
    }

    public void r(long j10, long j11) {
        q1 q1Var = (q1) this.f52359b;
        q1Var.B();
        C4390i0 c4390i0 = (C4390i0) q1Var.f50144b;
        if (c4390i0.f()) {
            Z z5 = c4390i0.f52672f;
            C4390i0.k(z5);
            z5.f52547q.h(j10);
            long elapsedRealtime = c4390i0.f52678l.elapsedRealtime();
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52434o.c(Long.valueOf(elapsedRealtime), "Session started, time");
            long j12 = j10 / 1000;
            Long valueOf = Long.valueOf(j12);
            O0 o02 = c4390i0.n;
            C4390i0.l(o02);
            o02.M(j10, valueOf, "auto", "_sid");
            C4390i0.k(z5);
            z5.f52548r.h(j12);
            z5.m.b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j12);
            C4390i0.l(o02);
            o02.J(j10, j11, bundle, "auto", "_s");
            String c2 = z5.f52552w.c();
            if (TextUtils.isEmpty(c2)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", c2);
            C4390i0.l(o02);
            o02.J(j10, j11, bundle2, "auto", "_ssr");
        }
    }

    public J0(C4877m c4877m, InterfaceC4871g interfaceC4871g) {
        this.f52358a = 9;
        this.f52359b = interfaceC4871g;
    }

    public J0(Context context) {
        this.f52358a = 16;
        this.f52359b = new za.j(context, (String) null);
    }

    public J0(Context context, String str) {
        this.f52358a = 16;
        this.f52359b = new za.j(context, str);
    }

    public J0(InterfaceC4697c openHelper) {
        this.f52358a = 7;
        Intrinsics.d(openHelper, "openHelper");
        this.f52359b = openHelper;
    }

    public J0(O4.M m, Class cls) {
        this.f52358a = 4;
        if (!((Map) m.f11088b).keySet().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(A.B.B("Given internalKeyMananger ", m.toString(), " does not support primitive class ", cls.getName()));
        }
        this.f52359b = m;
    }

    public J0(int i10) {
        this.f52358a = i10;
        switch (i10) {
            case 10:
                this.f52359b = new CountDownLatch(1);
                break;
            case 12:
                break;
            case 15:
                this.f52359b = new C1636m();
                break;
            default:
                this.f52359b = null;
                break;
        }
    }
}
