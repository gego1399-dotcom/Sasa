package com.google.android.recaptcha.internal;

import P.RunnableC0674s;
import R1.C0748b0;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import coil.memory.MemoryCache$Key;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.measurement.internal.zzoh;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dc.AbstractC2931r0;
import dc.C2912h0;
import dc.C2914i0;
import de.AbstractC2955f;
import de.C2951b;
import de.C2957h;
import de.RunnableC2953d;
import ed.C3199b;
import g0.AbstractC3328c;
import h0.AbstractC3473a0;
import h5.C3547b;
import h5.C3549d;
import h5.C3550e;
import h5.InterfaceC3552g;
import ib.C3733l;
import ib.C3735n;
import ib.C3737p;
import ib.EnumC3746y;
import ie.C3759b;
import ie.C3762e;
import io.sentry.BaggageHeader;
import io.sentry.SentryTraceHeader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import jk.InterfaceC3963E;
import kb.C4026a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l.C4112s;
import l.LayoutInflaterFactory2C4082A;
import lf.C4155a;
import lf.C4156b;
import md.InterfaceC4249z;
import mi.AbstractC4307q;
import nc.AbstractC4427z;
import nc.C4390i0;
import oj.AbstractC4531b;
import oj.C4533d;
import oj.C4535f;
import p.AbstractC4544b;
import p.InterfaceC4543a;
import q0.C4619b;
import q0.InterfaceC4627j;
import tc.C4874j;
import tc.InterfaceC4870f;
import y.AbstractC5257O;
import y.C5248F;
import y.C5252J;

/* loaded from: classes3.dex */
public class I7 implements be.u, InterfaceC4870f, h2.o, InterfaceC3552g, i0.K, InterfaceC3963E, InterfaceC4543a, md.J, pj.e, InterfaceC4627j {

    /* renamed from: a, reason: collision with root package name */
    public Object f31782a;

    /* renamed from: b, reason: collision with root package name */
    public Object f31783b;

    public /* synthetic */ I7(Object obj, Object obj2) {
        this.f31782a = obj;
        this.f31783b = obj2;
    }

    public le.r A() {
        N1.b bVar = (N1.b) this.f31783b;
        if (bVar.f10483a) {
            return ((le.l) bVar.f10485c).f51406a;
        }
        return null;
    }

    public SentryTraceHeader B() {
        return (SentryTraceHeader) this.f31782a;
    }

    public boolean C(String str) {
        I7 i72 = this;
        do {
            HashMap hashMap = (HashMap) i72.f31783b;
            if (hashMap != null && hashMap.containsKey(str)) {
                return true;
            }
            i72 = (I7) i72.f31782a;
        } while (i72 != null);
        return false;
    }

    public void D(String str) {
        ((ScheduledExecutorService) this.f31782a).execute(new RunnableC2953d((be.f) this.f31783b, str, 0));
    }

    public void E(C3733l c3733l) {
        this.f31783b = c3733l;
    }

    public void F(byte[] bArr) {
        this.f31782a = bArr;
    }

    public void G() {
        this.f31782a = EnumC3746y.f47115a;
    }

    public void H(byte[] bArr) {
        this.f31783b = bArr;
    }

    public void I(ArrayList arrayList) {
        this.f31782a = arrayList;
    }

    public void J(byte[] bArr) {
        this.f31783b = bArr;
    }

    public le.r K(C2957h c2957h) {
        de.M m = (de.M) this.f31783b;
        return ((C2951b) m.f42361a).y(((C2957h) this.f31782a).n(c2957h));
    }

    public ListenableFuture L(InterfaceC4249z interfaceC4249z, Executor executor) {
        executor.getClass();
        md.F f6 = new md.F(md.E.f51786a);
        f6.f51792b = executor;
        f6.f51791a = this;
        C2912h0 c2912h0 = new C2912h0(17, f6, interfaceC4249z, false);
        md.Z z5 = new md.Z();
        ListenableFuture listenableFuture = (ListenableFuture) ((AtomicReference) this.f31782a).getAndSet(z5);
        md.c0 c0Var = new md.c0();
        c0Var.f51829i = new md.a0(c0Var, c2912h0);
        listenableFuture.z(c0Var, f6);
        ListenableFuture c2 = md.M.c(c0Var);
        RunnableC0674s runnableC0674s = new RunnableC0674s(c0Var, z5, listenableFuture, c2, f6, 6);
        md.D d7 = md.D.f51784a;
        c2.z(runnableC0674s, d7);
        c0Var.z(runnableC0674s, d7);
        return c2;
    }

    public I7 M(le.l lVar, boolean z5, boolean z6) {
        return new I7(new N1.b(lVar, z5, z6), (N1.b) this.f31783b);
    }

    public void N(AbstractC3473a0 abstractC3473a0) {
        Object g8 = ((C5252J) this.f31783b).g(abstractC3473a0);
        if (g8 != null) {
            if (!(g8 instanceof C5248F)) {
                throw new ClassCastException();
            }
            AbstractC5257O abstractC5257O = (AbstractC5257O) g8;
            Object[] objArr = abstractC5257O.f57893a;
            if (abstractC5257O.f57894b <= 0) {
                return;
            }
            Intrinsics.b(objArr[0], "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
            throw new ClassCastException();
        }
    }

    public void O(String str, dc.j1 j1Var) {
        if (((HashMap) this.f31783b) == null) {
            this.f31783b = new HashMap();
        }
        ((HashMap) this.f31783b).put(str, j1Var);
    }

    public void P(String str, dc.j1 j1Var) {
        I7 i72 = this;
        do {
            HashMap hashMap = (HashMap) i72.f31783b;
            if (hashMap != null && hashMap.containsKey(str)) {
                ((HashMap) i72.f31783b).put(str, j1Var);
                return;
            }
            i72 = (I7) i72.f31782a;
        } while (i72 != null);
        String valueOf = String.valueOf(str);
        throw new IllegalStateException(valueOf.length() != 0 ? "Trying to modify a non existent symbol: ".concat(valueOf) : new String("Trying to modify a non existent symbol: "));
    }

    public J7 Q() {
        ECPoint eCPoint;
        K7 k72 = (K7) this.f31782a;
        if (k72 == null) {
            throw new GeneralSecurityException("Cannot build without a ecdsa public key");
        }
        C2446i0 c2446i0 = (C2446i0) this.f31783b;
        if (c2446i0 == null) {
            throw new GeneralSecurityException("Cannot build without a private value");
        }
        BigInteger bigInteger = (BigInteger) c2446i0.f32377a;
        ECPoint eCPoint2 = k72.f31817e;
        F7 f72 = k72.f31816d.f31770b;
        BigInteger order = f72.f31666b.getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private value");
        }
        ECParameterSpec eCParameterSpec = f72.f31666b;
        if (!AbstractC2434g6.b(eCParameterSpec, AbstractC2434g6.f32344a) && !AbstractC2434g6.b(eCParameterSpec, AbstractC2434g6.f32345b) && !AbstractC2434g6.b(eCParameterSpec, AbstractC2434g6.f32346c)) {
            throw new GeneralSecurityException("spec must be NIST P256, P384 or P521");
        }
        if (bigInteger.signum() != 1) {
            throw new GeneralSecurityException("k must be positive");
        }
        if (bigInteger.compareTo(eCParameterSpec.getOrder()) >= 0) {
            throw new GeneralSecurityException("k must be smaller than the order of the generator");
        }
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECPoint generator = eCParameterSpec.getGenerator();
        AbstractC2434g6.a(generator, curve);
        BigInteger a2 = eCParameterSpec.getCurve().getA();
        BigInteger c2 = AbstractC2434g6.c(curve);
        C2425f6 d7 = AbstractC2434g6.d(ECPoint.POINT_INFINITY, c2);
        C2425f6 d8 = AbstractC2434g6.d(generator, c2);
        for (int bitLength = bigInteger.bitLength(); bitLength >= 0; bitLength--) {
            if (bigInteger.testBit(bitLength)) {
                d7 = AbstractC2434g6.f(d7, d8, a2, c2);
                d8 = AbstractC2434g6.e(d8, a2, c2);
            } else {
                d8 = AbstractC2434g6.f(d7, d8, a2, c2);
                d7 = AbstractC2434g6.e(d7, a2, c2);
            }
        }
        if (d7.f32320c.equals(BigInteger.ZERO)) {
            eCPoint = ECPoint.POINT_INFINITY;
        } else {
            BigInteger modInverse = d7.f32320c.modInverse(c2);
            BigInteger mod = modInverse.multiply(modInverse).mod(c2);
            eCPoint = new ECPoint(d7.f32318a.multiply(mod).mod(c2), d7.f32319b.multiply(mod).mod(c2).multiply(modInverse).mod(c2));
        }
        AbstractC2434g6.a(eCPoint, curve);
        if (eCPoint.equals(eCPoint2)) {
            return new J7((K7) this.f31782a, (C2446i0) this.f31783b);
        }
        throw new GeneralSecurityException("Invalid private value");
    }

    public dc.j1 R(String str) {
        I7 i72 = this;
        do {
            HashMap hashMap = (HashMap) i72.f31783b;
            if (hashMap != null && hashMap.containsKey(str)) {
                return (dc.j1) ((HashMap) i72.f31783b).get(str);
            }
            i72 = (I7) i72.f31782a;
        } while (i72 != null);
        String valueOf = String.valueOf(str);
        throw new IllegalStateException(valueOf.length() != 0 ? "Trying to get a non existent symbol: ".concat(valueOf) : new String("Trying to get a non existent symbol: "));
    }

    public InputStream S(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setConnectTimeout(20000);
        this.f31782a = httpURLConnection;
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200) {
            InputStream inputStream = httpURLConnection.getInputStream();
            this.f31783b = inputStream;
            return inputStream;
        }
        String e10 = AbstractC4307q.e(25, responseCode, "Bad response: ");
        if (responseCode == 404) {
            throw new FileNotFoundException(e10);
        }
        if (responseCode == 503) {
            throw new dc.e1(e10);
        }
        throw new IOException(e10);
    }

    @Override // h5.InterfaceC3552g
    public void a(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        int i10;
        int u = com.bumptech.glide.c.u(bitmap);
        C3550e c3550e = (C3550e) this.f31783b;
        synchronized (c3550e.f57954c) {
            i10 = c3550e.f57952a;
        }
        if (u <= i10) {
            ((C3550e) this.f31783b).d(memoryCache$Key, new C3549d(bitmap, map, u));
        } else {
            ((C3550e) this.f31783b).e(memoryCache$Key);
            ((C3.h) this.f31782a).f(memoryCache$Key, bitmap, map, u);
        }
    }

    @Override // h5.InterfaceC3552g
    public void b(int i10) {
        int i11;
        C3550e c3550e = (C3550e) this.f31783b;
        if (i10 >= 40) {
            c3550e.h(-1);
            return;
        }
        if (10 > i10 || i10 >= 20) {
            return;
        }
        synchronized (c3550e.f57954c) {
            i11 = c3550e.f57955d;
        }
        c3550e.h(i11 / 2);
    }

    @Override // pj.e
    public void c(Object obj) {
        AbstractC4531b abstractC4531b = (AbstractC4531b) this.f31782a;
        g3.n nVar = (g3.n) this.f31783b;
        oj.g gVar = (oj.g) abstractC4531b;
        Km.f fVar = new Km.f(15);
        fVar.f9361c = "POST";
        fVar.f9362d = (String) obj;
        fVar.f9364f = gVar.n;
        C4535f k10 = gVar.k(fVar);
        k10.c("success", new nj.g(2, nVar));
        k10.c(UiComponentContainer.RESULT_ERROR, new C4533d(gVar, 2));
        k10.g();
    }

    @Override // q0.InterfaceC4627j
    public Object d(C4619b c4619b, Object obj) {
        return ((Function2) this.f31782a).invoke(c4619b, obj);
    }

    @Override // q0.InterfaceC4627j
    public Object e(Object obj) {
        return ((Function1) this.f31783b).invoke(obj);
    }

    @Override // p.InterfaceC4543a
    public boolean f(AbstractC4544b abstractC4544b, MenuItem menuItem) {
        return ((InterfaceC4543a) this.f31782a).f(abstractC4544b, menuItem);
    }

    @Override // h2.o
    public boolean g(CharSequence charSequence, int i10, int i11, h2.v vVar) {
        if ((vVar.f46123c & 4) > 0) {
            return true;
        }
        if (((h2.y) this.f31782a) == null) {
            this.f31782a = new h2.y(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((io.sentry.util.g) this.f31783b).getClass();
        ((h2.y) this.f31782a).setSpan(new h2.w(vVar), i10, i11, 33);
        return true;
    }

    @Override // h5.InterfaceC3552g
    public C3547b h(MemoryCache$Key memoryCache$Key) {
        C3549d c3549d = (C3549d) ((C3550e) this.f31783b).c(memoryCache$Key);
        if (c3549d == null) {
            return null;
        }
        return new C3547b(c3549d.f46150a, c3549d.f46151b);
    }

    @Override // h2.o
    public Object i() {
        return (h2.y) this.f31782a;
    }

    @Override // i0.K
    public List j(Integer num) {
        List j10 = ((i0.K) this.f31782a).j(null);
        h0.A0 a02 = (h0.A0) this.f31783b;
        int i10 = a02.f45702v;
        return i10 < 0 ? j10 : CollectionsKt.h0(q1.o.d(a02, num, i10, Integer.valueOf(a02.D(i10, a02.f45685b))), j10);
    }

    @Override // p.InterfaceC4543a
    public boolean k(AbstractC4544b abstractC4544b, Menu menu) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C4082A) this.f31783b).f50960A;
        WeakHashMap weakHashMap = R1.W.f13115a;
        viewGroup.requestApplyInsets();
        return ((InterfaceC4543a) this.f31782a).k(abstractC4544b, menu);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, l.l] */
    @Override // p.InterfaceC4543a
    public void l(AbstractC4544b abstractC4544b) {
        ((InterfaceC4543a) this.f31782a).l(abstractC4544b);
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) this.f31783b;
        if (layoutInflaterFactory2C4082A.f51002w != null) {
            layoutInflaterFactory2C4082A.f50994l.getDecorView().removeCallbacks(layoutInflaterFactory2C4082A.f51003x);
        }
        if (layoutInflaterFactory2C4082A.f51001v != null) {
            C0748b0 c0748b0 = layoutInflaterFactory2C4082A.f51004y;
            if (c0748b0 != null) {
                c0748b0.b();
            }
            C0748b0 a2 = R1.W.a(layoutInflaterFactory2C4082A.f51001v);
            a2.a(BitmapDescriptorFactory.HUE_RED);
            layoutInflaterFactory2C4082A.f51004y = a2;
            a2.d(new C4112s(2, this));
        }
        layoutInflaterFactory2C4082A.n.onSupportActionModeFinished(layoutInflaterFactory2C4082A.u);
        layoutInflaterFactory2C4082A.u = null;
        ViewGroup viewGroup = layoutInflaterFactory2C4082A.f50960A;
        WeakHashMap weakHashMap = R1.W.f13115a;
        viewGroup.requestApplyInsets();
        layoutInflaterFactory2C4082A.I();
    }

    public C3735n m() {
        return new C3735n((EnumC3746y) this.f31782a, (C3733l) this.f31783b);
    }

    public C3737p n() {
        return new C3737p((byte[]) this.f31782a, (byte[]) this.f31783b);
    }

    @Override // p.InterfaceC4543a
    public boolean o(AbstractC4544b abstractC4544b, Menu menu) {
        return ((InterfaceC4543a) this.f31782a).o(abstractC4544b, menu);
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        C3199b c3199b = (C3199b) this.f31782a;
        C4874j c4874j = (C4874j) this.f31783b;
        synchronized (c3199b.f44029f) {
            c3199b.f44028e.remove(c4874j);
        }
    }

    @Override // md.J
    public void onSuccess(Object obj) {
        nc.O0 o02 = (nc.O0) this.f31783b;
        o02.B();
        C4390i0 c4390i0 = (C4390i0) o02.f50144b;
        nc.Z z5 = c4390i0.f52672f;
        C4390i0.k(z5);
        SparseArray H4 = z5.H();
        zzoh zzohVar = (zzoh) this.f31782a;
        H4.put(zzohVar.f30828c, Long.valueOf(zzohVar.f30827b));
        nc.Z z6 = c4390i0.f52672f;
        C4390i0.k(z6);
        int[] iArr = new int[H4.size()];
        long[] jArr = new long[H4.size()];
        for (int i10 = 0; i10 < H4.size(); i10++) {
            iArr[i10] = H4.keyAt(i10);
            jArr[i10] = ((Long) H4.valueAt(i10)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        z6.f52545o.t(bundle);
        o02.f52406j = false;
        o02.f52407k = 1;
        nc.S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.n.c(zzohVar.f30826a, "Successfully registered trigger URI");
        o02.i0();
    }

    @Override // be.u
    public void p(String str, String str2) {
        Yd.c c2 = de.p.c(str, str2);
        de.p pVar = (de.p) this.f31783b;
        de.I i10 = (de.I) this.f31782a;
        de.p.d(pVar, "Persisted write", i10.f42351b, c2);
        de.p.e(pVar, i10.f42350a, i10.f42351b, c2);
    }

    public C4026a q() {
        String str = ((ArrayList) this.f31782a) == null ? " events" : "";
        if (str.isEmpty()) {
            return new C4026a((ArrayList) this.f31782a, (byte[]) this.f31783b);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public le.r r(le.c cVar, N1.b bVar) {
        de.M m = (de.M) this.f31783b;
        C2957h c2957h = (C2957h) this.f31782a;
        m.getClass();
        C2957h r5 = c2957h.r(cVar);
        le.r y6 = ((C2951b) m.f42361a).y(r5);
        if (y6 != null) {
            return y6;
        }
        if (bVar.b(cVar)) {
            return ((C2951b) m.f42361a).t(r5).r(((le.l) bVar.f10485c).f51406a.B0(cVar));
        }
        return null;
    }

    public le.r s(le.r rVar) {
        de.M m = (de.M) this.f31783b;
        C2957h c2957h = (C2957h) this.f31782a;
        m.getClass();
        le.r rVar2 = le.j.f51404e;
        le.r<le.p> y6 = ((C2951b) m.f42361a).y(c2957h);
        if (y6 != null) {
            if (!y6.F0()) {
                for (le.p pVar : y6) {
                    rVar2 = rVar2.v(pVar.f51415a, pVar.f51416b);
                }
            }
            return rVar2;
        }
        C2951b t9 = ((C2951b) m.f42361a).t(c2957h);
        Iterator it = rVar.iterator();
        while (it.hasNext()) {
            le.p pVar2 = (le.p) it.next();
            rVar2 = rVar2.v(pVar2.f51415a, t9.t(new C2957h(pVar2.f51415a)).r(pVar2.f51416b));
        }
        ArrayList arrayList = new ArrayList();
        ge.d dVar = t9.f42370a;
        Object obj = dVar.f45321a;
        if (obj != null) {
            for (le.p pVar3 : (le.r) obj) {
                arrayList.add(new le.p(pVar3.f51415a, pVar3.f51416b));
            }
        } else {
            for (Map.Entry entry : dVar.f45322b) {
                ge.d dVar2 = (ge.d) entry.getValue();
                if (dVar2.f45321a != null) {
                    arrayList.add(new le.p((le.c) entry.getKey(), (le.r) dVar2.f45321a));
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            le.p pVar4 = (le.p) it2.next();
            rVar2 = rVar2.v(pVar4.f51415a, pVar4.f51416b);
        }
        return rVar2;
    }

    public le.r t(C2957h c2957h, le.r rVar, le.r rVar2) {
        de.M m = (de.M) this.f31783b;
        C2957h c2957h2 = (C2957h) this.f31782a;
        m.getClass();
        ge.k.b("Either existingEventSnap or existingServerSnap must exist", (rVar == null && rVar2 == null) ? false : true);
        C2957h n = c2957h2.n(c2957h);
        if (((C2951b) m.f42361a).y(n) != null) {
            return null;
        }
        C2951b t9 = ((C2951b) m.f42361a).t(n);
        return t9.f42370a.isEmpty() ? rVar2.p0(c2957h) : t9.r(rVar2.p0(c2957h));
    }

    public void u() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f31782a;
        try {
            InputStream inputStream = (InputStream) this.f31783b;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException e10) {
            String valueOf = String.valueOf(e10.getMessage());
            AbstractC2931r0.o(valueOf.length() != 0 ? "HttpUrlConnectionNetworkClient: Error when closing http input stream: ".concat(valueOf) : new String("HttpUrlConnectionNetworkClient: Error when closing http input stream: "), e10);
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a3, code lost:
    
        r0 = new lf.C4156b[]{r7, r5}[1].f51438b;
        r1 = r22 - r0.length;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b0, code lost:
    
        if (r6 >= r1) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b2, code lost:
    
        r23[r4 + r6] = 0;
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01ba, code lost:
    
        java.lang.System.arraycopy(r0, 0, r23, r4 + r1, r0.length);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01c0, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(int r22, int[] r23) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.I7.v(int, int[]):void");
    }

    public void w(ArrayList arrayList, int i10, ArrayList arrayList2, List list, le.l lVar) {
        C3759b c3759b;
        le.c cVar;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C3759b c3759b2 = (C3759b) it.next();
            if (AbstractC3328c.c(c3759b2.f47138a, i10)) {
                arrayList3.add(c3759b2);
            }
        }
        Collections.sort(arrayList3, new C3762e(this));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            C3759b c3759b3 = (C3759b) it2.next();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                AbstractC2955f abstractC2955f = (AbstractC2955f) it3.next();
                if (abstractC2955f.g(i10)) {
                    if (AbstractC3328c.c(c3759b3.f47138a, 5) || AbstractC3328c.c(c3759b3.f47138a, 1)) {
                        c3759b = c3759b3;
                    } else {
                        le.c cVar2 = c3759b3.f47141d;
                        le.r rVar = c3759b3.f47139b.f51406a;
                        le.k kVar = (le.k) this.f31783b;
                        le.k kVar2 = lVar.f51408c;
                        if (!kVar2.equals(le.m.f51409a) && !kVar2.equals(kVar)) {
                            throw new IllegalArgumentException("Index not available in IndexedNode!");
                        }
                        lVar.f();
                        if (Objects.equal(lVar.f51407b, le.l.f51405d)) {
                            cVar = lVar.f51406a.X(cVar2);
                        } else {
                            le.p pVar = (le.p) lVar.f51407b.f19919a.w(new le.p(cVar2, rVar));
                            cVar = pVar != null ? pVar.f51415a : null;
                        }
                        c3759b = new C3759b(c3759b3.f47138a, c3759b3.f47139b, c3759b3.f47141d, cVar, c3759b3.f47140c);
                    }
                    arrayList.add(abstractC2955f.b(c3759b, (ie.g) this.f31782a));
                }
            }
        }
    }

    @Override // md.J
    public void x(Throwable th2) {
        nc.O0 o02 = (nc.O0) this.f31783b;
        o02.B();
        C4390i0 c4390i0 = (C4390i0) o02.f50144b;
        o02.f52406j = false;
        o02.h0().add((zzoh) this.f31782a);
        if (o02.f52407k > ((Integer) AbstractC4427z.f52992v0.a(null)).intValue()) {
            o02.f52407k = 1;
            nc.S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52431j.d(nc.S.J(c4390i0.r().H()), nc.S.J(th2.toString()), "registerTriggerAsync failed. May try later. App ID, throwable");
            return;
        }
        nc.S s10 = c4390i0.f52673g;
        C4390i0.m(s10);
        s10.f52431j.e("registerTriggerAsync failed. App ID, delay in seconds, throwable", nc.S.J(c4390i0.r().H()), nc.S.J(String.valueOf(o02.f52407k)), nc.S.J(th2.toString()));
        int i10 = o02.f52407k;
        if (o02.f52408l == null) {
            o02.f52408l = new nc.B0(o02, c4390i0, 1);
        }
        o02.f52408l.b(i10 * 1000);
        int i11 = o02.f52407k;
        o02.f52407k = i11 + i11;
    }

    public BaggageHeader y() {
        return (BaggageHeader) this.f31783b;
    }

    public le.r z() {
        N1.b bVar = (N1.b) this.f31782a;
        if (bVar.f10483a) {
            return ((le.l) bVar.f10485c).f51406a;
        }
        return null;
    }

    public /* synthetic */ I7(Object obj, Object obj2, boolean z5) {
        this.f31783b = obj;
        this.f31782a = obj2;
    }

    public /* synthetic */ I7(short s6) {
    }

    public I7(I7 i72) {
        this.f31783b = null;
        this.f31782a = i72;
    }

    public I7(C4155a c4155a) {
        this.f31782a = c4155a;
        ArrayList arrayList = new ArrayList();
        this.f31783b = arrayList;
        arrayList.add(new C4156b(c4155a, new int[]{1}));
    }

    public I7(Map map) {
        this.f31782a = map;
        this.f31783b = new Pk.l("Java nullability annotation states").d(new com.shakebugs.shake.internal.D(26, this));
    }

    public I7(int i10) {
        switch (i10) {
            case 11:
                this.f31782a = new C5252J();
                this.f31783b = new C5252J();
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                this.f31783b = new LinkedHashMap();
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                this.f31782a = new AtomicReference(md.P.f51802b);
                this.f31783b = new C2914i0(12);
                break;
            default:
                this.f31782a = new LinkedHashMap();
                this.f31783b = new LinkedHashMap();
                break;
        }
    }
}
