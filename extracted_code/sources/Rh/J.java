package Rh;

import Ad.N;
import Ad.Y;
import Ad.Z;
import Ad.f0;
import Ad.g0;
import Ad.r0;
import Em.X;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.W;
import androidx.fragment.app.k0;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.C2032d;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.measurement.AbstractC2320u6;
import com.google.android.gms.internal.measurement.BinderC2220k5;
import com.google.android.gms.internal.measurement.C2230l5;
import com.google.android.gms.internal.measurement.C2250n5;
import com.google.android.gms.internal.measurement.C2260o5;
import com.google.android.gms.internal.measurement.C2281q6;
import com.google.android.gms.internal.measurement.C2300s6;
import com.google.android.gms.internal.measurement.C2310t6;
import com.google.android.gms.internal.measurement.E0;
import com.google.android.gms.internal.measurement.H6;
import com.google.android.gms.internal.measurement.InterfaceC2218k3;
import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.oppwa.mobile.connect.BuildConfig;
import fl.C3321b;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.featureflags.IFeatureFlagBuffer;
import io.sentry.internal.debugmeta.IDebugMetaLoader;
import io.sentry.protocol.FeatureFlags;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Constructor;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Logger;
import kb.C4030e;
import kotlin.jvm.internal.Intrinsics;
import nc.C4390i0;
import nc.C4417u;
import nc.C4419v;
import nc.InterfaceC4422w0;
import nc.S;
import od.AbstractC4508m;
import od.AbstractC4509n;
import od.C4505j;
import od.InterfaceC4507l;
import org.json.JSONObject;
import tc.C4874j;
import tc.InterfaceC4870f;
import tc.InterfaceC4873i;
import ud.C4922b;
import wj.InterfaceC5121a;
import yd.C5340a;

/* loaded from: classes.dex */
public final class J implements Sh.c, Sh.d, InterfaceC4873i, Xd.a, Yh.m, InterfaceC4870f, RemoteCall, io.flutter.plugin.platform.m, s, ILogger, ObjectWriter, IDebugMetaLoader, IFeatureFlagBuffer, lb.b, InterfaceC4422w0 {

    /* renamed from: d, reason: collision with root package name */
    public static Dl.e f14490d;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14491a;

    /* renamed from: b, reason: collision with root package name */
    public Object f14492b;

    /* renamed from: c, reason: collision with root package name */
    public Object f14493c;

    public /* synthetic */ J(int i10, Object obj) {
        this.f14491a = i10;
        this.f14493c = obj;
    }

    public static HashMap M(String str, int i10, int i11, int i12, int i13) {
        HashMap hashMap = new HashMap();
        hashMap.put("text", str);
        A.B.t(i10, hashMap, "selectionBase", i11, "selectionExtent");
        A.B.t(i12, hashMap, "composingBase", i13, "composingExtent");
        return hashMap;
    }

    public static final J i0(C4922b c4922b, Bd.d dVar) {
        byte[] bArr = new byte[0];
        N q5 = N.q(c4922b.c(), com.google.crypto.tink.shaded.protobuf.r.a());
        if (q5.o().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        try {
            g0 t9 = g0.t(dVar.b(q5.o().w(), bArr), com.google.crypto.tink.shaded.protobuf.r.a());
            if (t9.p() > 0) {
                return new J(t9);
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (com.google.crypto.tink.shaded.protobuf.F unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    @Override // io.sentry.ObjectWriter
    public void A(String str) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        if (str != null) {
            cVar.getClass();
            if (str.length() != 0) {
                cVar.f49672d = str;
                cVar.f49673e = ": ";
                return;
            }
        }
        cVar.f49672d = null;
        cVar.f49673e = ":";
    }

    @Override // Rh.s
    public void B(int i10, double d7, double d8) {
        if (((io.flutter.plugin.platform.q) this.f14493c).v(i10) != null) {
            return;
        }
        ((io.flutter.plugin.platform.r) this.f14492b).f47480w.B(i10, d7, d8);
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter C(Number number) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        if (number == null) {
            cVar.d();
            return this;
        }
        cVar.g();
        String obj = number.toString();
        if (cVar.f49674f || !(obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            cVar.a();
            cVar.f49669a.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter D() {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        cVar.g();
        cVar.a();
        int i10 = cVar.f49671c;
        int[] iArr = cVar.f49670b;
        if (i10 == iArr.length) {
            cVar.f49670b = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = cVar.f49670b;
        int i11 = cVar.f49671c;
        cVar.f49671c = i11 + 1;
        iArr2[i11] = 3;
        cVar.f49669a.write(123);
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public void E(boolean z5) {
        ((io.sentry.vendor.gson.stream.c) this.f14492b).f49674f = z5;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter F() {
        ((io.sentry.vendor.gson.stream.c) this.f14492b).b('}', 3, 5);
        return this;
    }

    @Override // io.flutter.plugin.platform.m
    public boolean G(int i10) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f14493c;
        if (qVar.v(i10) == null) {
            return ((io.flutter.plugin.platform.r) this.f14492b).G(i10);
        }
        qVar.getClass();
        return false;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter H() {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        cVar.g();
        cVar.a();
        cVar.f49669a.append((CharSequence) "\n");
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter I(ILogger iLogger, Object obj) {
        ((Hh.H) this.f14493c).e(this, iLogger, obj);
        return this;
    }

    @Override // Rh.s
    public void J(int i10) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f14493c;
        if (qVar.v(i10) != null) {
            qVar.f47459p.J(i10);
        } else {
            ((io.flutter.plugin.platform.r) this.f14492b).f47480w.J(i10);
        }
    }

    @Override // io.flutter.plugin.platform.m
    public void K() {
        ((io.flutter.plugin.platform.r) this.f14492b).K();
        ((io.flutter.plugin.platform.q) this.f14493c).K();
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter L(Boolean bool) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        if (bool == null) {
            cVar.d();
            return this;
        }
        cVar.g();
        cVar.a();
        cVar.f49669a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public void N(androidx.fragment.app.I f6, Bundle bundle, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.N(f6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentActivityCreated(k0Var, f6, bundle);
        }
    }

    public void O(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.N n = k0Var.f21552x.f21463b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.O(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentAttached(k0Var, f6, n);
        }
    }

    public void P(androidx.fragment.app.I f6, Bundle bundle, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.P(f6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentCreated(k0Var, f6, bundle);
        }
    }

    public void Q(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.Q(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentDestroyed(k0Var, f6);
        }
    }

    public void R(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.R(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentDetached(k0Var, f6);
        }
    }

    public void S(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.S(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentPaused(k0Var, f6);
        }
    }

    public void T(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.N n = k0Var.f21552x.f21463b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.T(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentPreAttached(k0Var, f6, n);
        }
    }

    public void U(androidx.fragment.app.I f6, Bundle bundle, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.U(f6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentPreCreated(k0Var, f6, bundle);
        }
    }

    public void V(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.V(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentResumed(k0Var, f6);
        }
    }

    public void W(androidx.fragment.app.I f6, Bundle bundle, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.W(f6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentSaveInstanceState(k0Var, f6, bundle);
        }
    }

    public void X(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.X(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentStarted(k0Var, f6);
        }
    }

    public void Y(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.Y(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentStopped(k0Var, f6);
        }
    }

    public void Z(androidx.fragment.app.I f6, View v10, Bundle bundle, boolean z5) {
        Intrinsics.d(f6, "f");
        Intrinsics.d(v10, "v");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.Z(f6, v10, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentViewCreated(k0Var, f6, v10, bundle);
        }
    }

    @Override // Rh.s
    public long a(n nVar) {
        return ((io.flutter.plugin.platform.r) this.f14492b).f47480w.a(nVar);
    }

    public void a0(androidx.fragment.app.I f6, boolean z5) {
        Intrinsics.d(f6, "f");
        k0 k0Var = (k0) this.f14492b;
        androidx.fragment.app.I i10 = k0Var.f21554z;
        if (i10 != null) {
            k0 parentFragmentManager = i10.getParentFragmentManager();
            Intrinsics.c(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21545p.a0(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f14493c).iterator();
        while (it.hasNext()) {
            W w6 = (W) it.next();
            if (z5) {
                w6.getClass();
            }
            w6.a().onFragmentViewDestroyed(k0Var, f6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        int i10 = C2230l5.m;
        BinderC2220k5 binderC2220k5 = new BinderC2220k5((C4874j) obj2);
        C2250n5 c2250n5 = (C2250n5) ((C2260o5) obj).getService();
        String[] strArr = (String[]) this.f14493c;
        String str = (String) this.f14492b;
        Parcel I02 = c2250n5.I0();
        R2.c(I02, binderC2220k5);
        I02.writeString(str);
        I02.writeInt(0);
        I02.writeStringArray(strArr);
        I02.writeByteArray(null);
        c2250n5.L0(1, I02);
    }

    @Override // Yh.m
    public void b(Exception exc) {
        ((J) this.f14493c).k(com.bumptech.glide.c.R(exc));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory b0(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Rh.J.b0(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override // Rh.s
    public void c(boolean z5) {
        ((io.flutter.plugin.platform.r) ((io.flutter.plugin.platform.r) this.f14492b).f47480w.f19319b).f47476r = z5;
    }

    public byte[] c0() {
        Callable callable;
        if (((byte[]) this.f14492b) == null && (callable = (Callable) this.f14493c) != null) {
            this.f14492b = (byte[]) callable.call();
        }
        byte[] bArr = (byte[]) this.f14492b;
        return bArr != null ? bArr : new byte[0];
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public void clear() {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f14493c;
        autoClosableReentrantLock.a();
        try {
            this.f14492b = null;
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

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public IFeatureFlagBuffer clone() {
        return new J(20);
    }

    @Override // io.flutter.plugin.platform.m
    public void d(io.flutter.view.f fVar) {
        ((io.flutter.plugin.platform.r) this.f14492b).f47469i.f47413a = fVar;
        ((io.flutter.plugin.platform.q) this.f14493c).f47453h.f47413a = fVar;
    }

    public k3.n d0(Object... objArr) {
        Constructor b7;
        synchronized (((AtomicBoolean) this.f14493c)) {
            if (!((AtomicBoolean) this.f14493c).get()) {
                try {
                    b7 = ((io.sentry.android.core.performance.d) this.f14492b).b();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f14493c).set(true);
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
            b7 = null;
        }
        if (b7 == null) {
            return null;
        }
        try {
            return (k3.n) b7.newInstance(objArr);
        } catch (Exception e11) {
            throw new IllegalStateException("Unexpected error creating extractor", e11);
        }
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter e(long j10) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        cVar.g();
        cVar.a();
        cVar.f49669a.write(Long.toString(j10));
        return this;
    }

    public Object e0(Class cls) {
        InterfaceC4507l interfaceC4507l = (InterfaceC4507l) AbstractC4508m.f53475e.get(cls);
        Class a2 = interfaceC4507l == null ? null : interfaceC4507l.a();
        if (a2 == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        g0 g0Var = (g0) this.f14492b;
        int i10 = AbstractC4509n.f53477a;
        int r5 = g0Var.r();
        Iterator it = g0Var.q().iterator();
        int i11 = 0;
        boolean z5 = false;
        boolean z6 = true;
        while (true) {
            boolean hasNext = it.hasNext();
            Z z10 = Z.ENABLED;
            if (!hasNext) {
                if (i11 == 0) {
                    throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
                }
                if (!z5 && !z6) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                X x10 = new X(a2);
                C5340a c5340a = (C5340a) this.f14493c;
                if (((ConcurrentHashMap) x10.f4419c) == null) {
                    throw new IllegalStateException("setAnnotations cannot be called after build");
                }
                x10.f4421e = c5340a;
                for (f0 f0Var : g0Var.q()) {
                    if (f0Var.t() == z10) {
                        Y q5 = f0Var.q();
                        Logger logger = AbstractC4508m.f53471a;
                        Object b7 = AbstractC4508m.b(q5.r(), q5.s(), a2);
                        if (f0Var.r() == g0Var.r()) {
                            x10.c(b7, f0Var, true);
                        } else {
                            x10.c(b7, f0Var, false);
                        }
                    }
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) x10.f4419c;
                if (concurrentHashMap == null) {
                    throw new IllegalStateException("build cannot be called twice");
                }
                C4505j c4505j = (C4505j) x10.f4420d;
                C5340a c5340a2 = (C5340a) x10.f4421e;
                Class cls2 = (Class) x10.f4418b;
                Bd.o oVar = new Bd.o(concurrentHashMap, c4505j, c5340a2, cls2);
                x10.f4419c = null;
                InterfaceC4507l interfaceC4507l2 = (InterfaceC4507l) AbstractC4508m.f53475e.get(cls);
                if (interfaceC4507l2 == null) {
                    throw new GeneralSecurityException("No wrapper found for ".concat(cls2.getName()));
                }
                if (interfaceC4507l2.a().equals(cls2)) {
                    return interfaceC4507l2.c(oVar);
                }
                throw new GeneralSecurityException("Wrong input primitive class, expected " + interfaceC4507l2.a() + ", got " + cls2);
            }
            f0 f0Var2 = (f0) it.next();
            if (f0Var2.t() == z10) {
                if (!f0Var2.u()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(f0Var2.r())));
                }
                if (f0Var2.s() == r0.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(f0Var2.r())));
                }
                if (f0Var2.t() == Z.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(f0Var2.r())));
                }
                if (f0Var2.r() == r5) {
                    if (z5) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z5 = true;
                }
                if (f0Var2.q().q() != Ad.X.ASYMMETRIC_PUBLIC) {
                    z6 = false;
                }
                i11++;
            }
        }
    }

    @Override // Rh.s
    public void f(int i10, int i11) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f14493c;
        if (qVar.v(i10) != null) {
            qVar.f47459p.f(i10, i11);
        } else {
            ((io.flutter.plugin.platform.r) this.f14492b).f47480w.f(i10, i11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x005c, code lost:
    
        if (r10 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f0(Cj.c r10) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Rh.J.f0(Cj.c):java.lang.Object");
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter g(double d7) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        cVar.g();
        if (cVar.f49674f || !(Double.isNaN(d7) || Double.isInfinite(d7))) {
            cVar.a();
            cVar.f49669a.append((CharSequence) Double.toString(d7));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d7);
    }

    public void g0() {
        ArrayList arrayList = (ArrayList) this.f14493c;
        if (((Zg.a) this.f14492b) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof ji.v) {
                Zg.a aVar = (Zg.a) this.f14492b;
                String str = ((ji.v) next).f50141a;
                aVar.getClass();
                ((Sh.h) aVar.f19319b).error("VideoError", str, null);
            } else {
                ((Sh.h) ((Zg.a) this.f14492b).f19319b).success((ji.q) next);
            }
        }
        arrayList.clear();
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f14491a) {
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new C4030e((Context) ((Je.c) this.f14492b).f8487b, (Bd.o) ((Zg.a) this.f14493c).get());
            default:
                int i10 = 9;
                C4419v c4419v = new C4419v(i10);
                C4417u c4417u = new C4417u(i10);
                Object obj = ((InterfaceC5121a) this.f14492b).get();
                InterfaceC5121a interfaceC5121a = (InterfaceC5121a) this.f14493c;
                return new rb.h(c4419v, c4417u, rb.a.f54584f, (rb.j) obj, interfaceC5121a);
        }
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public FeatureFlags getFeatureFlags() {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f14493c;
        autoClosableReentrantLock.a();
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f14492b;
            if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                ArrayList arrayList = new ArrayList(((LinkedHashMap) this.f14492b).size());
                for (Map.Entry entry : ((LinkedHashMap) this.f14492b).entrySet()) {
                    arrayList.add(new io.sentry.protocol.g((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                FeatureFlags featureFlags = new FeatureFlags(arrayList);
                autoClosableReentrantLock.close();
                return featureFlags;
            }
            autoClosableReentrantLock.close();
            return null;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.ILogger
    public void h(SentryLevel sentryLevel, Throwable th2, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.f14493c;
        if (iLogger == null || !o(sentryLevel)) {
            return;
        }
        iLogger.h(sentryLevel, th2, str, objArr);
    }

    public ObjectWriter h0() {
        ((io.sentry.vendor.gson.stream.c) this.f14492b).d();
        return this;
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter i(boolean z5) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        cVar.g();
        cVar.a();
        cVar.f49669a.write(z5 ? "true" : "false");
        return this;
    }

    @Override // nc.InterfaceC4422w0
    public void interceptEvent(String str, String str2, Bundle bundle, long j10) {
        try {
            ((InterfaceC2218k3) this.f14492b).h(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            C4390i0 c4390i0 = ((AppMeasurementDynamiteService) this.f14493c).f30803a;
            if (c4390i0 != null) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52431j.c(e10, "Event interceptor threw exception");
            }
        }
    }

    @Override // io.sentry.ILogger
    public void j(SentryLevel sentryLevel, String str, Throwable th2) {
        ILogger iLogger = (ILogger) this.f14493c;
        if (iLogger == null || !o(sentryLevel)) {
            return;
        }
        iLogger.j(sentryLevel, str, th2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b0, code lost:
    
        if (r7 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b2, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j0(dh.g r7, Cj.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof dh.j
            if (r0 == 0) goto L13
            r0 = r8
            dh.j r0 = (dh.j) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            dh.j r0 = new dh.j
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f42642k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.a(r8)
            goto Lb3
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            dh.g r7 = r0.f42641j
            kotlin.ResultKt.a(r8)
            goto L53
        L3c:
            kotlin.ResultKt.a(r8)
            java.lang.Object r8 = r6.f14492b
            Zg.a r8 = (Zg.a) r8
            r0.f42641j = r7
            r0.m = r4
            dh.l r2 = new dh.l
            r2.<init>(r8, r5)
            java.lang.Object r8 = dl.J.k(r2, r0)
            if (r8 != r1) goto L53
            goto Lb2
        L53:
            dh.c r8 = (dh.c) r8
            java.lang.String r8 = r8.f42627j
            if (r8 == 0) goto L65
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r8 = r8.toLowerCase(r2)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.c(r8, r2)
            goto L66
        L65:
            r8 = r5
        L66:
            if (r8 != 0) goto L6a
            java.lang.String r8 = ""
        L6a:
            java.lang.String r7 = r7.name()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r4 = "performance.class.key.v3"
            r2.<init>(r4, r7)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r4 = "device.id.key.v3"
            r7.<init>(r4, r8)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r2, r7}
            java.util.Map r7 = kotlin.collections.y.q(r7)
            java.lang.Object r8 = r6.f14493c
            Rh.J r8 = (Rh.J) r8
            r0.f42641j = r5
            r0.m = r3
            java.lang.Object r8 = r8.f14492b
            android.content.Context r8 = (android.content.Context) r8
            e2.b r2 = dh.b.f42617b
            Rj.x[] r3 = dh.b.f42616a
            r4 = 0
            r3 = r3[r4]
            java.lang.Object r8 = r2.getValue(r8, r3)
            b2.h r8 = (b2.InterfaceC1445h) r8
            Mg.r r2 = new Mg.r
            r3 = 2
            r2.<init>(r7, r5, r3)
            java.lang.Object r7 = A2.k.o(r8, r2, r0)
            java.lang.Object r8 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto Lae
            goto Lb0
        Lae:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
        Lb0:
            if (r7 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Rh.J.j0(dh.g, Cj.c):java.lang.Object");
    }

    @Override // Sh.c
    public void k(Object obj) {
        ((Jh.g) this.f14492b).a(((Sh.n) ((X) ((J) this.f14493c).f14493c).f4420d).encodeMessage(obj));
    }

    public AbstractC2320u6 k0(int i10, String str, boolean z5) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f14492b;
        AbstractC2320u6 abstractC2320u6 = (AbstractC2320u6) atomicReferenceArray.get(i10);
        if (abstractC2320u6 != null) {
            return abstractC2320u6;
        }
        C2281q6 c2 = ((E0) this.f14493c).c(str, z5);
        while (!atomicReferenceArray.compareAndSet(i10, null, c2)) {
            if (atomicReferenceArray.get(i10) != null) {
                AbstractC2320u6 abstractC2320u62 = (AbstractC2320u6) atomicReferenceArray.get(i10);
                abstractC2320u62.getClass();
                return abstractC2320u62;
            }
        }
        return c2;
    }

    @Override // Rh.s
    public void l(o oVar) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f14493c;
        if (qVar.v(oVar.f14520a) != null) {
            qVar.f47459p.l(oVar);
        } else {
            ((io.flutter.plugin.platform.r) this.f14492b).f47480w.l(oVar);
        }
    }

    public AbstractC2320u6 l0(int i10, long j10, String str) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f14492b;
        AbstractC2320u6 abstractC2320u6 = (AbstractC2320u6) atomicReferenceArray.get(i10);
        if (abstractC2320u6 != null) {
            return abstractC2320u6;
        }
        C2300s6 c2300s6 = new C2300s6(str, (H6) ((E0) this.f14493c).f29642a, j10);
        while (!atomicReferenceArray.compareAndSet(i10, null, c2300s6)) {
            if (atomicReferenceArray.get(i10) != null) {
                AbstractC2320u6 abstractC2320u62 = (AbstractC2320u6) atomicReferenceArray.get(i10);
                abstractC2320u62.getClass();
                return abstractC2320u62;
            }
        }
        return c2300s6;
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    public List m() {
        ILogger iLogger = (ILogger) this.f14493c;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(((Context) this.f14492b).getAssets().open("sentry-debug-meta.properties"));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                List singletonList = Collections.singletonList(properties);
                bufferedInputStream.close();
                return singletonList;
            } catch (Throwable th2) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (FileNotFoundException unused) {
            iLogger.n(SentryLevel.INFO, "%s file was not found.", "sentry-debug-meta.properties");
            return null;
        } catch (IOException e10) {
            iLogger.j(SentryLevel.ERROR, "Error getting Proguard UUIDs.", e10);
            return null;
        } catch (RuntimeException e11) {
            iLogger.h(SentryLevel.ERROR, e11, "%s file is malformed.", "sentry-debug-meta.properties");
            return null;
        }
    }

    public AbstractC2320u6 m0(int i10, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f14492b;
        AbstractC2320u6 abstractC2320u6 = (AbstractC2320u6) atomicReferenceArray.get(i10);
        if (abstractC2320u6 != null) {
            return abstractC2320u6;
        }
        C2310t6 c2310t6 = new C2310t6(str, (H6) ((E0) this.f14493c).f29642a, str2);
        while (!atomicReferenceArray.compareAndSet(i10, null, c2310t6)) {
            if (atomicReferenceArray.get(i10) != null) {
                AbstractC2320u6 abstractC2320u62 = (AbstractC2320u6) atomicReferenceArray.get(i10);
                abstractC2320u62.getClass();
                return abstractC2320u62;
            }
        }
        return c2310t6;
    }

    @Override // io.sentry.ILogger
    public void n(SentryLevel sentryLevel, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.f14493c;
        if (iLogger == null || !o(sentryLevel)) {
            return;
        }
        iLogger.n(sentryLevel, str, objArr);
    }

    @Override // io.sentry.ILogger
    public boolean o(SentryLevel sentryLevel) {
        SentryOptions sentryOptions = (SentryOptions) this.f14492b;
        return sentryLevel != null && sentryOptions.isDebug() && sentryLevel.ordinal() >= sentryOptions.getDiagnosticLevel().ordinal();
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        ((C2032d) this.f14493c).f28879b.remove((C4874j) this.f14492b);
    }

    @Override // Sh.d
    public void p(ByteBuffer byteBuffer, Jh.g gVar) {
        X x10 = (X) this.f14493c;
        try {
            ((Sh.b) this.f14492b).d(((Sh.n) x10.f4420d).decodeMessage(byteBuffer), new J(1, this, gVar));
        } catch (RuntimeException e10) {
            Log.e("BasicMessageChannel#" + ((String) x10.f4419c), "Failed to handle message", e10);
            gVar.a(null);
        }
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter q(String str) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        if (str == null) {
            cVar.getClass();
            throw new NullPointerException("name == null");
        }
        if (cVar.f49675g != null) {
            throw new IllegalStateException();
        }
        if (cVar.f49671c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        cVar.f49675g = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v2, types: [C3.c] */
    /* JADX WARN: Type inference failed for: r4v0, types: [long] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // tc.InterfaceC4873i
    public Task r(Object obj) {
        FileWriter fileWriter;
        Wd.d dVar = (Wd.d) this.f14493c;
        ?? r02 = (JSONObject) ((Pd.e) this.f14492b).f12448c.f12441a.submit(new Od.n(1, this)).get();
        Closeable closeable = null;
        if (r02 != 0) {
            Wd.c o3 = ((C3.c) dVar.f17988c).o(r02);
            Wd.a aVar = (Wd.a) dVar.f17990e;
            ?? r42 = o3.f17982c;
            aVar.getClass();
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                try {
                    r02.put("expires_at", r42);
                    fileWriter = new FileWriter(aVar.f17976a);
                    try {
                        fileWriter.write(r02.toString());
                        fileWriter.flush();
                        r42 = fileWriter;
                    } catch (Exception e10) {
                        e = e10;
                        Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                        r42 = fileWriter;
                        Od.g.b(r42, "Failed to close settings writer.");
                        r02.toString();
                        Log.isLoggable("FirebaseCrashlytics", 3);
                        String str = ((Wd.f) dVar.f17987b).f18000f;
                        SharedPreferences.Editor edit = dVar.f17986a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                        edit.putString("existing_instance_identifier", str);
                        edit.apply();
                        ((AtomicReference) dVar.f17993h).set(o3);
                        ((C4874j) ((AtomicReference) dVar.f17994i).get()).d(o3);
                        return androidx.room.I.Y0(null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable = r42;
                    Od.g.b(closeable, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                fileWriter = null;
            } catch (Throwable th3) {
                th = th3;
                Od.g.b(closeable, "Failed to close settings writer.");
                throw th;
            }
            Od.g.b(r42, "Failed to close settings writer.");
            r02.toString();
            Log.isLoggable("FirebaseCrashlytics", 3);
            String str2 = ((Wd.f) dVar.f17987b).f18000f;
            SharedPreferences.Editor edit2 = dVar.f17986a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) dVar.f17993h).set(o3);
            ((C4874j) ((AtomicReference) dVar.f17994i).get()).d(o3);
        }
        return androidx.room.I.Y0(null);
    }

    @Override // Rh.s
    public void s(int i10) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f14493c;
        if (qVar.v(i10) != null) {
            qVar.f47459p.s(i10);
        } else {
            ((io.flutter.plugin.platform.r) this.f14492b).f47480w.s(i10);
        }
    }

    @Override // Yh.m
    public void success(Object obj) {
        ArrayList arrayList = (ArrayList) this.f14492b;
        arrayList.add(0, (List) obj);
        ((J) this.f14493c).k(arrayList);
    }

    @Override // Rh.s
    public void t(n nVar) {
        ((io.flutter.plugin.platform.r) this.f14492b).f47480w.t(nVar);
    }

    public String toString() {
        switch (this.f14491a) {
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return AbstractC4509n.a((g0) this.f14492b).toString();
            default:
                return super.toString();
        }
    }

    @Override // io.sentry.ObjectWriter
    public ObjectWriter u(String str) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) this.f14492b;
        if (str == null) {
            cVar.d();
            return this;
        }
        cVar.g();
        cVar.a();
        cVar.f(str);
        return this;
    }

    @Override // io.flutter.plugin.platform.m
    public View v(int i10) {
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) this.f14493c;
        return qVar.v(i10) != null ? qVar.v(i10) : ((io.flutter.plugin.platform.r) this.f14492b).v(i10);
    }

    @Override // io.sentry.ObjectWriter
    public String w() {
        return ((io.sentry.vendor.gson.stream.c) this.f14492b).f49672d;
    }

    @Override // Xd.a
    public StackTraceElement[] x(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        Xd.a[] aVarArr = (Xd.a[]) this.f14492b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i10 = 0; i10 < 1; i10++) {
            Xd.a aVar = aVarArr[i10];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = aVar.x(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((io.sentry.util.g) this.f14493c).x(stackTraceElementArr2) : stackTraceElementArr2;
    }

    @Override // io.sentry.featureflags.IFeatureFlagBuffer
    public void y(String str, Boolean bool) {
        if (str == null || bool == null) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f14493c;
        autoClosableReentrantLock.a();
        try {
            if (((LinkedHashMap) this.f14492b) == null) {
                this.f14492b = new LinkedHashMap(10);
            }
            if (((LinkedHashMap) this.f14492b).size() < 10 || ((LinkedHashMap) this.f14492b).containsKey(str)) {
                ((LinkedHashMap) this.f14492b).put(str, bool);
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

    @Override // Rh.s
    public void z(r rVar, p pVar) {
        if (((io.flutter.plugin.platform.q) this.f14493c).v(rVar.f14537a) != null) {
            return;
        }
        ((io.flutter.plugin.platform.r) this.f14492b).f47480w.z(rVar, pVar);
    }

    public /* synthetic */ J(int i10, Object obj, Object obj2) {
        this.f14491a = i10;
        this.f14493c = obj;
        this.f14492b = obj2;
    }

    /* renamed from: clone, reason: collision with other method in class */
    public Object m2clone() {
        switch (this.f14491a) {
            case 20:
                return new J(20);
            default:
                return super.clone();
        }
    }

    public /* synthetic */ J(int i10, Object obj, Object obj2, boolean z5) {
        this.f14491a = i10;
        this.f14492b = obj;
        this.f14493c = obj2;
    }

    public J(C2032d c2032d, C4874j c4874j) {
        this.f14491a = 9;
        this.f14492b = c4874j;
        Objects.requireNonNull(c2032d);
        this.f14493c = c2032d;
    }

    public J(E0 e02, int i10) {
        this.f14491a = 11;
        this.f14493c = e02;
        this.f14492b = new AtomicReferenceArray(i10);
    }

    public J(int i10) {
        this.f14491a = i10;
        switch (i10) {
            case 14:
                break;
            case 20:
                this.f14492b = null;
                this.f14493c = new AutoClosableReentrantLock();
                break;
            case 21:
                this.f14493c = new ArrayList();
                break;
            default:
                GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
                Intrinsics.c(googleApiAvailability, "getInstance(...)");
                this.f14492b = googleApiAvailability;
                this.f14493c = HuaweiApiAvailability.getInstance();
                break;
        }
    }

    public J(Writer writer, int i10) {
        this.f14491a = 16;
        this.f14492b = new io.sentry.vendor.gson.stream.c(writer);
        this.f14493c = new Hh.H(i10, 4);
    }

    public J(Uh.a aVar, C0843i c0843i) {
        this.f14491a = 3;
        this.f14492b = aVar;
        this.f14493c = c0843i;
        c0843i.f14503a = new C3.c(this);
    }

    public J(String str, HashMap hashMap) {
        this.f14491a = 17;
        io.sentry.util.a.p(str, "url is required");
        try {
            this.f14492b = URI.create(str).toURL();
            this.f14493c = hashMap;
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e10);
        }
    }

    public J(k0 k0Var) {
        this.f14491a = 8;
        this.f14492b = k0Var;
        this.f14493c = new CopyOnWriteArrayList();
    }

    public J(Context context, ILogger iLogger) {
        this.f14491a = 19;
        Context applicationContext = context.getApplicationContext();
        this.f14492b = applicationContext != null ? applicationContext : context;
        this.f14493c = iLogger;
    }

    public J(Xd.a[] aVarArr) {
        this.f14491a = 5;
        this.f14492b = aVarArr;
        this.f14493c = new io.sentry.util.g(7);
    }

    public J(Context context) {
        this.f14491a = 23;
        this.f14493c = null;
        this.f14492b = context;
    }

    public J(Jh.b bVar) {
        this.f14491a = 0;
        F f6 = new F(this);
        MethodChannel methodChannel = new MethodChannel(bVar, "flutter/textinput", Sh.m.f15102a, null);
        this.f14492b = methodChannel;
        methodChannel.b(f6);
    }

    public J(fl.i iVar, C3321b c3321b) {
        this.f14491a = 25;
        fl.e eVar = fl.e.f44798a;
        fl.f fVar = fl.f.f44799a;
        this.f14492b = iVar;
        this.f14493c = c3321b;
    }

    public J(g0 g0Var) {
        this.f14491a = 28;
        this.f14492b = g0Var;
        this.f14493c = C5340a.f58517b;
    }

    public J(io.sentry.android.core.performance.d dVar) {
        this.f14491a = 22;
        this.f14492b = dVar;
        this.f14493c = new AtomicBoolean(false);
    }
}
