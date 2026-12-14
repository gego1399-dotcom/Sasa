package B9;

import Rh.C;
import a4.C1123a;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import android.content.Context;
import bk.C1531c;
import com.checkout.address.di.AddressDIComponent;
import com.checkout.address.model.validation.contract.AddressValidator;
import com.checkout.components.interfaces.model.AddressField;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.recaptcha.internal.C2446i0;
import com.google.android.recaptcha.internal.D3;
import com.google.android.recaptcha.internal.E3;
import com.google.android.recaptcha.internal.H3;
import com.google.android.recaptcha.internal.L6;
import com.google.android.recaptcha.internal.X7;
import com.google.android.recaptcha.internal.Z7;
import com.google.android.recaptcha.internal.e8;
import com.google.android.recaptcha.internal.f8;
import da.C2878b;
import de.C2959j;
import ib.C3735n;
import ib.C3742u;
import ib.EnumC3721K;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import k7.C4022a;
import k7.C4023b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import vi.C5066c;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes3.dex */
public final class q implements InterfaceC4723b, Pf.a, AddressDIComponent, sk.l {

    /* renamed from: a, reason: collision with root package name */
    public Object f1752a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1753b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1754c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1755d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1756e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1757f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1758g;

    public q(E3 e32, g gVar, com.google.android.gms.auth.api.signin.internal.i iVar, L6 l62, D3 d32, H3 h32) {
        this.f1758g = e32;
        this.f1752a = gVar;
        this.f1753b = iVar;
        this.f1754c = l62;
        this.f1755d = d32;
        this.f1756e = h32;
    }

    @Override // Pf.a
    public void a(String str) {
        f(str);
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public L8.a addressFieldMapper() {
        return (L8.a) ((InterfaceC4725d) this.f1753b).get();
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public AddressValidator addressValidator() {
        InterfaceC4725d interfaceC4725d = (InterfaceC4725d) this.f1752a;
        O8.a resourceProvider = (O8.a) interfaceC4725d.get();
        Intrinsics.d(resourceProvider, "resourceProvider");
        k7.d dVar = new k7.d(resourceProvider);
        O8.a resourceProvider2 = (O8.a) interfaceC4725d.get();
        Intrinsics.d(resourceProvider2, "resourceProvider");
        C4023b c4023b = new C4023b(resourceProvider2);
        O8.a resourceProvider3 = (O8.a) interfaceC4725d.get();
        Intrinsics.d(resourceProvider3, "resourceProvider");
        C4022a c4022a = new C4022a(resourceProvider3);
        O8.a resourceProvider4 = (O8.a) interfaceC4725d.get();
        Intrinsics.d(resourceProvider4, "resourceProvider");
        k7.c cVar = new k7.c(resourceProvider4);
        ai.n nVar = new ai.n();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        nVar.f19976a = linkedHashMap;
        List h6 = kotlin.collections.o.h(dVar);
        linkedHashMap.put(AddressField.Email.class, new k7.e(CollectionsKt.h0(h6, CollectionsKt.listOf(c4023b, c4022a))));
        linkedHashMap.put(AddressField.Phone.class, new k7.e(CollectionsKt.h0(h6, CollectionsKt.listOf(c4023b, cVar))));
        linkedHashMap.put(AddressField.AddressLine1.class, new k7.e(CollectionsKt.h0(h6, kotlin.collections.o.h(c4023b))));
        linkedHashMap.put(AddressField.AddressLine2.class, new k7.e(CollectionsKt.h0(h6, kotlin.collections.o.h(c4023b))));
        linkedHashMap.put(AddressField.City.class, new k7.e(CollectionsKt.h0(h6, kotlin.collections.o.h(c4023b))));
        linkedHashMap.put(AddressField.State.class, new k7.e(CollectionsKt.h0(h6, kotlin.collections.o.h(c4023b))));
        linkedHashMap.put(AddressField.Zip.class, new k7.e(CollectionsKt.h0(h6, kotlin.collections.o.h(c4023b))));
        linkedHashMap.put(AddressField.FirstName.class, new k7.e(CollectionsKt.h0(h6, kotlin.collections.o.h(c4023b))));
        linkedHashMap.put(AddressField.LastName.class, new k7.e(CollectionsKt.h0(h6, kotlin.collections.o.h(c4023b))));
        return nVar;
    }

    @Override // sk.l
    public void b() {
        A8.a aVar = (A8.a) this.f1754c;
        C5431b c5431b = (C5431b) this.f1756e;
        HashMap arguments = (HashMap) this.f1753b;
        Intrinsics.d(arguments, "arguments");
        boolean z5 = false;
        if (Intrinsics.areEqual(c5431b, Wj.a.f18034b)) {
            Object obj = arguments.get(C5435f.e(AppMeasurementSdk.ConditionalUserProperty.VALUE));
            Ek.s sVar = obj instanceof Ek.s ? (Ek.s) obj : null;
            if (sVar != null) {
                Object obj2 = sVar.f4298a;
                Ek.q qVar = obj2 instanceof Ek.q ? (Ek.q) obj2 : null;
                if (qVar != null) {
                    z5 = aVar.J(qVar.f4306a.f4296a);
                }
            }
        }
        if (z5 || aVar.J(c5431b)) {
            return;
        }
        ((List) this.f1757f).add(new C1531c(((InterfaceC1186e) this.f1755d).m(), arguments, (InterfaceC1170N) this.f1758g));
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public L8.a buttonStateMapper() {
        return new V9.a(new V9.h());
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public L8.a buttonStyleMapper() {
        C1123a c1123a = (C1123a) this.f1756e;
        P9.m mVar = new P9.m(2);
        P9.m mVar2 = new P9.m(1);
        c1123a.getClass();
        return new V9.b(mVar2, mVar);
    }

    public void c() {
        String a2 = a("__waitNextMessage", new Object[0]);
        Qf.g gVar = new Qf.g(1, this);
        Qf.g gVar2 = new Qf.g(2, this);
        if (((AtomicBoolean) this.f1754c).get()) {
            return;
        }
        try {
            ((ExecutorService) this.f1753b).execute(new La.e(this, a2, gVar, gVar2, 2));
        } catch (RejectedExecutionException unused) {
            com.bumptech.glide.c.h("JsEngineExecutor: executor was released before script could be evaluated");
        }
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public C2878b countryPickerStyleUtils() {
        return (C2878b) ((InterfaceC4725d) this.f1754c).get();
    }

    @Override // sk.l
    public void d(C5435f c5435f, C5431b c5431b, C5435f c5435f2) {
        ((HashMap) this.f1753b).put(c5435f, new Ek.i(c5431b, c5435f2));
    }

    @Override // sk.l
    public sk.l e(C5431b c5431b, C5435f c5435f) {
        ArrayList arrayList = new ArrayList();
        q K5 = ((A8.a) this.f1752a).K(c5431b, InterfaceC1170N.f20014i0, arrayList);
        Intrinsics.checkNotNull(K5);
        return new Km.f(K5, this, c5435f, arrayList);
    }

    public void f(String str) {
        Qf.f fVar = new Qf.f();
        if (((AtomicBoolean) this.f1754c).get()) {
            return;
        }
        try {
            ((ExecutorService) this.f1753b).execute(new La.e(this, str, (Object) null, fVar, 2));
        } catch (RejectedExecutionException unused) {
            com.bumptech.glide.c.h("JsEngineExecutor: executor was released before script could be evaluated");
        }
    }

    public C3742u g() {
        String str = ((Long) this.f1752a) == null ? " requestTimeMs" : "";
        if (((Long) this.f1753b) == null) {
            str = str.concat(" requestUptimeMs");
        }
        if (str.isEmpty()) {
            return new C3742u(((Long) this.f1752a).longValue(), ((Long) this.f1753b).longValue(), (C3735n) this.f1754c, (Integer) this.f1755d, (String) this.f1756e, (ArrayList) this.f1757f, (EnumC3721K) this.f1758g);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        O8.a resourceProvider = (O8.a) ((InterfaceC4725d) this.f1752a).get();
        L8.a inputComponentViewStyleMapper = (L8.a) ((InterfaceC4725d) this.f1753b).get();
        L8.a inputComponentStateMapper = (L8.a) ((InterfaceC4725d) this.f1754c).get();
        L8.a textLabelStyleToViewStyleMapper = (L8.a) ((InterfaceC4725d) this.f1755d).get();
        V9.h textLabelStyleToStateMapper = (V9.h) ((InterfaceC4725d) this.f1756e).get();
        DesignTokens designTokens = (DesignTokens) ((C4724c) this.f1757f).f54621a;
        F9.c cVar = (F9.c) ((C4724c) this.f1758g).f54621a;
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(inputComponentViewStyleMapper, "inputComponentViewStyleMapper");
        Intrinsics.d(inputComponentStateMapper, "inputComponentStateMapper");
        Intrinsics.d(textLabelStyleToViewStyleMapper, "textLabelStyleToViewStyleMapper");
        Intrinsics.d(textLabelStyleToStateMapper, "textLabelStyleToStateMapper");
        return new c(resourceProvider, inputComponentViewStyleMapper, inputComponentStateMapper, textLabelStyleToViewStyleMapper, textLabelStyleToStateMapper, designTokens, cVar != null ? cVar.f5011h : false);
    }

    public void h(C3735n c3735n) {
        this.f1754c = c3735n;
    }

    public void i(ArrayList arrayList) {
        this.f1757f = arrayList;
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public L8.a inputFieldStateMapper() {
        return new V9.f(new V9.c());
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public L8.a inputFieldStyleMapper() {
        return new V9.g(new P9.m(2));
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public boolean isRTL() {
        C1123a c1123a = (C1123a) this.f1758g;
        Context context = (Context) this.f1757f;
        c1123a.getClass();
        Intrinsics.d(context, "context");
        return Utils.INSTANCE.isRtl(context);
    }

    public void j() {
        this.f1758g = EnumC3721K.f47024a;
    }

    public void k(long j10) {
        this.f1752a = Long.valueOf(j10);
    }

    public void l(long j10) {
        this.f1753b = Long.valueOf(j10);
    }

    public void m(int i10) {
        this.f1755d = Integer.valueOf(i10);
    }

    public void n(String str) {
        this.f1756e = str;
    }

    public X7 o() {
        C2446i0 c2446i0;
        C2446i0 c2446i02;
        Z7 z72 = (Z7) this.f1752a;
        if (z72 == null) {
            throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
        }
        C2446i0 c2446i03 = (C2446i0) this.f1754c;
        if (c2446i03 == null || (c2446i0 = (C2446i0) this.f1755d) == null) {
            throw new GeneralSecurityException("Cannot build without prime factors");
        }
        C2446i0 c2446i04 = (C2446i0) this.f1753b;
        if (c2446i04 == null) {
            throw new GeneralSecurityException("Cannot build without private exponent");
        }
        C2446i0 c2446i05 = (C2446i0) this.f1756e;
        if (c2446i05 == null || (c2446i02 = (C2446i0) this.f1757f) == null) {
            throw new GeneralSecurityException("Cannot build without prime exponents");
        }
        C2446i0 c2446i06 = (C2446i0) this.f1758g;
        if (c2446i06 == null) {
            throw new GeneralSecurityException("Cannot build without CRT coefficient");
        }
        BigInteger bigInteger = z72.f32150d.f32121b;
        BigInteger bigInteger2 = z72.f32151e;
        BigInteger bigInteger3 = (BigInteger) c2446i03.f32377a;
        BigInteger bigInteger4 = (BigInteger) c2446i0.f32377a;
        BigInteger bigInteger5 = (BigInteger) c2446i04.f32377a;
        BigInteger bigInteger6 = (BigInteger) c2446i05.f32377a;
        BigInteger bigInteger7 = (BigInteger) c2446i02.f32377a;
        BigInteger bigInteger8 = (BigInteger) c2446i06.f32377a;
        if (!bigInteger3.isProbablePrime(10)) {
            throw new GeneralSecurityException("p is not a prime");
        }
        if (!bigInteger4.isProbablePrime(10)) {
            throw new GeneralSecurityException("q is not a prime");
        }
        if (!bigInteger3.multiply(bigInteger4).equals(bigInteger2)) {
            throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
        }
        BigInteger bigInteger9 = BigInteger.ONE;
        BigInteger subtract = bigInteger3.subtract(bigInteger9);
        BigInteger subtract2 = bigInteger4.subtract(bigInteger9);
        if (!bigInteger.multiply(bigInteger5).mod(subtract.divide(subtract.gcd(subtract2)).multiply(subtract2)).equals(bigInteger9)) {
            throw new GeneralSecurityException("D is invalid.");
        }
        if (!bigInteger.multiply(bigInteger6).mod(subtract).equals(bigInteger9)) {
            throw new GeneralSecurityException("dP is invalid.");
        }
        if (!bigInteger.multiply(bigInteger7).mod(subtract2).equals(bigInteger9)) {
            throw new GeneralSecurityException("dQ is invalid.");
        }
        if (bigInteger4.multiply(bigInteger8).mod(bigInteger3).equals(bigInteger9)) {
            return new X7((Z7) this.f1752a, (C2446i0) this.f1754c, (C2446i0) this.f1755d, (C2446i0) this.f1753b, (C2446i0) this.f1756e, (C2446i0) this.f1757f, (C2446i0) this.f1758g);
        }
        throw new GeneralSecurityException("qInv is invalid.");
    }

    public e8 p() {
        C2446i0 c2446i0;
        C2446i0 c2446i02;
        f8 f8Var = (f8) this.f1752a;
        if (f8Var == null) {
            throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
        }
        C2446i0 c2446i03 = (C2446i0) this.f1754c;
        if (c2446i03 == null || (c2446i0 = (C2446i0) this.f1755d) == null) {
            throw new GeneralSecurityException("Cannot build without prime factors");
        }
        C2446i0 c2446i04 = (C2446i0) this.f1753b;
        if (c2446i04 == null) {
            throw new GeneralSecurityException("Cannot build without private exponent");
        }
        C2446i0 c2446i05 = (C2446i0) this.f1756e;
        if (c2446i05 == null || (c2446i02 = (C2446i0) this.f1757f) == null) {
            throw new GeneralSecurityException("Cannot build without prime exponents");
        }
        C2446i0 c2446i06 = (C2446i0) this.f1758g;
        if (c2446i06 == null) {
            throw new GeneralSecurityException("Cannot build without CRT coefficient");
        }
        BigInteger bigInteger = f8Var.f32330d.f32257b;
        BigInteger bigInteger2 = f8Var.f32331e;
        BigInteger bigInteger3 = (BigInteger) c2446i03.f32377a;
        BigInteger bigInteger4 = (BigInteger) c2446i0.f32377a;
        BigInteger bigInteger5 = (BigInteger) c2446i04.f32377a;
        BigInteger bigInteger6 = (BigInteger) c2446i05.f32377a;
        BigInteger bigInteger7 = (BigInteger) c2446i02.f32377a;
        BigInteger bigInteger8 = (BigInteger) c2446i06.f32377a;
        if (!bigInteger3.isProbablePrime(10)) {
            throw new GeneralSecurityException("p is not a prime");
        }
        if (!bigInteger4.isProbablePrime(10)) {
            throw new GeneralSecurityException("q is not a prime");
        }
        if (!bigInteger3.multiply(bigInteger4).equals(bigInteger2)) {
            throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
        }
        BigInteger bigInteger9 = BigInteger.ONE;
        BigInteger subtract = bigInteger3.subtract(bigInteger9);
        BigInteger subtract2 = bigInteger4.subtract(bigInteger9);
        if (!bigInteger.multiply(bigInteger5).mod(subtract.divide(subtract.gcd(subtract2)).multiply(subtract2)).equals(bigInteger9)) {
            throw new GeneralSecurityException("D is invalid.");
        }
        if (!bigInteger.multiply(bigInteger6).mod(subtract).equals(bigInteger9)) {
            throw new GeneralSecurityException("dP is invalid.");
        }
        if (!bigInteger.multiply(bigInteger7).mod(subtract2).equals(bigInteger9)) {
            throw new GeneralSecurityException("dQ is invalid.");
        }
        if (bigInteger4.multiply(bigInteger8).mod(bigInteger3).equals(bigInteger9)) {
            return new e8((f8) this.f1752a, (C2446i0) this.f1754c, (C2446i0) this.f1755d, (C2446i0) this.f1753b, (C2446i0) this.f1756e, (C2446i0) this.f1757f, (C2446i0) this.f1758g);
        }
        throw new GeneralSecurityException("qInv is invalid.");
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public O8.a resourceProvider() {
        return (O8.a) ((InterfaceC4725d) this.f1752a).get();
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public j7.b styleUtils() {
        return (j7.b) ((InterfaceC4725d) this.f1755d).get();
    }

    @Override // sk.l
    public void t(C5435f c5435f, Ek.f fVar) {
        ((HashMap) this.f1753b).put(c5435f, new Ek.s(new Ek.q(fVar)));
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public V9.h textLabelStateMapper() {
        return new V9.h();
    }

    @Override // com.checkout.address.di.AddressDIComponent
    public L8.a textLabelViewStyleMapper() {
        return new P9.m(2);
    }

    @Override // sk.l
    public sk.m v(C5435f c5435f) {
        return new C2959j((A8.a) this.f1752a, c5435f, this);
    }

    @Override // sk.l
    public void y(C5435f c5435f, Object obj) {
        ((HashMap) this.f1753b).put(c5435f, A8.a.l((A8.a) this.f1752a, c5435f, obj));
    }

    public q() {
    }

    @Override // Pf.a
    public void a(String str, String str2) {
        C5066c c5066c = (C5066c) this.f1756e;
        L4.h hVar = new L4.h(1, this, str2);
        Qf.g gVar = new Qf.g(3, str);
        c5066c.getClass();
        La.e eVar = new La.e((Object) c5066c, (Object) hVar, str, (Object) gVar, 3);
        if (((AtomicBoolean) c5066c.f56858d).get()) {
            return;
        }
        try {
            ((ExecutorService) c5066c.f56857c).execute(eVar);
        } catch (RejectedExecutionException e10) {
            gVar.accept(e10);
        }
    }

    public static String a(String str, Object... objArr) {
        StringBuilder v10 = C.v("omidNative.", str, "(");
        for (int i10 = 0; i10 < objArr.length; i10++) {
            if (i10 > 0) {
                v10.append(",");
            }
            v10.append(objArr[i10]);
        }
        v10.append(")");
        return v10.toString();
    }

    @Override // Pf.a
    public void a() {
        if (((AtomicBoolean) this.f1754c).compareAndSet(false, true)) {
            Y.i iVar = (Y.i) this.f1755d;
            synchronized (iVar) {
                try {
                    if (!((ScheduledExecutorService) iVar.f18534a).isShutdown()) {
                        Iterator it = ((HashMap) iVar.f18535b).values().iterator();
                        while (it.hasNext()) {
                            ((ScheduledFuture) it.next()).cancel(true);
                        }
                        ((HashMap) iVar.f18535b).clear();
                        ((ScheduledExecutorService) iVar.f18534a).shutdown();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C5066c c5066c = (C5066c) this.f1756e;
            ExecutorService executorService = (ExecutorService) c5066c.f56857c;
            if (((AtomicBoolean) c5066c.f56858d).compareAndSet(false, true)) {
                Qf.c cVar = (Qf.c) c5066c.f56856b;
                Objects.requireNonNull(cVar);
                executorService.execute(new A2.b(15, cVar));
                executorService.shutdown();
            }
            ((ExecutorService) this.f1753b).execute(new A2.b(14, this));
        }
    }
}
