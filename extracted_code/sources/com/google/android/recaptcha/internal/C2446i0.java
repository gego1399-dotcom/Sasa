package com.google.android.recaptcha.internal;

import Ak.C0111h;
import D.C0231d;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.stats.CodePackage;
import com.google.android.gms.tasks.Task;
import dl.C3067t;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.KeyStore;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import tc.C4881q;
import tc.InterfaceC4870f;

/* renamed from: com.google.android.recaptcha.internal.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2446i0 implements InterfaceC2473l0, I2, InterfaceC4870f, U4 {

    /* renamed from: b, reason: collision with root package name */
    public static final P f32376b = new P(21);

    /* renamed from: a, reason: collision with root package name */
    public Object f32377a;

    public /* synthetic */ C2446i0(Object obj) {
        this.f32377a = obj;
    }

    public static final String l() {
        Q5 q5 = S5.f32000c;
        int[] iArr = {491705403, 818579176, 1201981447, 810223592, 1243973908, -593404049, 554701476, 1889947178, 1780695788};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        ByteBuffer allocate = ByteBuffer.allocate((iArr[7] % 1780695788) ^ AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16));
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putShort((short) 5);
        allocate.putInt(78977249);
        byte[] array = allocate.array();
        return q5.d(array.length, array);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2473l0
    public boolean a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (((InterfaceC2473l0[]) this.f32377a)[i10].a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2473l0
    public C2553u0 b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC2473l0 interfaceC2473l0 = ((InterfaceC2473l0[]) this.f32377a)[i10];
            if (interfaceC2473l0.a(cls)) {
                return interfaceC2473l0.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.recaptcha.internal.I2
    public C2548t4 c(long j10, C2554u1 c2554u1) {
        return new C2548t4(30, new C0231d(this, j10, c2554u1, (Continuation) null, 7), null);
    }

    @Override // com.google.android.recaptcha.internal.I2
    public C2548t4 d(String str, String str2, C2501o1 c2501o1, long j10) {
        return new C2548t4(31, new A2(this, str, c2501o1, j10, (Continuation) null, 3), null);
    }

    @Override // com.google.android.recaptcha.internal.I2
    public C2557u4 e(String str, String str2) {
        return new C2557u4(new Rg.f(2, null, 2));
    }

    public C2592y3 f(Exception exc, C2592y3 c2592y3) {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = ((Context) this.f32377a).getSystemService("connectivity");
            Intrinsics.b(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return c2592y3;
                }
            }
        } catch (Exception unused) {
        }
        return new C2592y3(C2583x3.f32729C0, C2583x3.f32804z, exc.getMessage(), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057 A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:10:0x0025, B:11:0x004f, B:13:0x0057, B:16:0x005a, B:21:0x0036), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[Catch: Exception -> 0x0029, TRY_LEAVE, TryCatch #0 {Exception -> 0x0029, blocks: (B:10:0x0025, B:11:0x004f, B:13:0x0057, B:16:0x005a, B:21:0x0036), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(com.google.android.recaptcha.internal.C2402d1 r7, Cj.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.google.android.recaptcha.internal.C2530r4
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.recaptcha.internal.r4 r0 = (com.google.android.recaptcha.internal.C2530r4) r0
            int r1 = r0.f32615l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32615l = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.r4 r0 = new com.google.android.recaptcha.internal.r4
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f32613j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f32615l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Exception -> L29
            goto L4f
        L29:
            r7 = move-exception
            goto L5d
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.a(r8)
            java.lang.Thread r8 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> L29
            long r4 = r8.getId()     // Catch: java.lang.Exception -> L29
            int r8 = (int) r4     // Catch: java.lang.Exception -> L29
            android.net.TrafficStats.setThreadStatsTag(r8)     // Catch: java.lang.Exception -> L29
            java.lang.Object r8 = r6.f32377a     // Catch: java.lang.Exception -> L29
            V2.r r8 = (V2.r) r8     // Catch: java.lang.Exception -> L29
            r0.f32615l = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r8 = r8.s(r7, r0)     // Catch: java.lang.Exception -> L29
            if (r8 != r1) goto L4f
            return r1
        L4f:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> L29
            boolean r7 = r8.booleanValue()     // Catch: java.lang.Exception -> L29
            if (r7 == 0) goto L5a
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L29
            return r7
        L5a:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L29
            return r7
        L5d:
            r7.getMessage()
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2446i0.g(com.google.android.recaptcha.internal.d1, Cj.c):java.lang.Object");
    }

    @Override // com.google.android.recaptcha.internal.U4
    public Object h(String str, Continuation continuation) {
        return ((SharedPreferences) ((C2446i0) this.f32377a).f32377a).getString(str, null);
    }

    public void i(long j10, long j11, long j12) {
        int[] iArr = {2077486715, 1348529152, 196553492, 1547748370, 218381171, -1556364309, 1117142618, 1713258270, 1573363368};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        C2543t c2543t = new C2543t(j10, j11, j12);
        ArrayDeque arrayDeque = (ArrayDeque) this.f32377a;
        if (arrayDeque.size() >= (AbstractC1704b.u((i11 & (~i10)) | i12, (i10 & i13) | i14, i15, i16) ^ (i17 % 1573363368))) {
            throw new I();
        }
        arrayDeque.push(c2543t);
    }

    public void j(List list) {
        synchronized (C2486m4.class) {
            try {
                try {
                    C2486m4 c2486m4 = (C2486m4) this.f32377a;
                    if (c2486m4 != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            c2486m4.a((C2495n4) it.next());
                        }
                        int b7 = c2486m4.b() - 500;
                        if (b7 > 0) {
                            c2486m4.d(CollectionsKt.z0(c2486m4.c(), b7));
                        }
                    }
                } catch (Exception unused) {
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C2543t k() {
        return (C2543t) Optional.ofNullable((C2543t) ((ArrayDeque) this.f32377a).peek()).orElseThrow(C2454j.f32411b);
    }

    @Override // com.google.android.recaptcha.internal.U4
    public Object m(String str, String str2, Continuation continuation) {
        Map m = kotlin.collections.z.m(new Pair(str, str2));
        SharedPreferences.Editor edit = ((SharedPreferences) ((C2446i0) this.f32377a).f32377a).edit();
        Intrinsics.checkNotNull(edit);
        for (Map.Entry entry : m.entrySet()) {
            edit.putString((String) entry.getKey(), (String) entry.getValue());
        }
        edit.commit();
        Unit unit = Unit.INSTANCE;
        Bj.h.getCOROUTINE_SUSPENDED();
        return unit;
    }

    public void n(Object[] objArr, Object obj) {
        List asList = Arrays.asList(objArr);
        if (obj == null) {
            Iterator it = asList.iterator();
            StringBuilder sb2 = new StringBuilder("[");
            boolean z5 = true;
            while (it.hasNext()) {
                if (!z5) {
                    sb2.append(", ");
                }
                sb2.append(it.next());
                z5 = false;
            }
            sb2.append(']');
            throw new NullPointerException("null key in entry: null=".concat(sb2.toString()));
        }
        Iterator it2 = asList.iterator();
        if (it2.hasNext()) {
            C2415e5 c2415e5 = (C2415e5) this.f32377a;
            if (c2415e5 == null) {
                c2415e5 = new C2415e5();
                this.f32377a = c2415e5;
            }
            C2496n5 c2496n5 = (C2496n5) c2415e5.get(obj);
            if (c2496n5 == null) {
                int max = asList instanceof Set ? Math.max(4, ((Set) asList).size()) : 4;
                M6.o(max, "expectedSize");
                c2496n5 = new C2496n5();
                M6.o(max, "initialCapacity");
                c2496n5.f32545a = new Object[max];
                c2496n5.f32546b = 0;
                c2496n5.f32548d = new Object[AbstractC2505o5.x(max)];
                C2415e5 c2415e52 = (C2415e5) this.f32377a;
                if (c2415e52 == null) {
                    c2415e52 = new C2415e5();
                    this.f32377a = c2415e52;
                }
                c2415e52.put(obj, c2496n5);
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                M6.f(obj, next);
                if (c2496n5.f32548d != null) {
                    int x10 = AbstractC2505o5.x(c2496n5.f32546b);
                    Object[] objArr2 = c2496n5.f32548d;
                    if (x10 <= objArr2.length) {
                        int length = objArr2.length - 1;
                        int hashCode = next.hashCode();
                        int a2 = M6.a(hashCode);
                        while (true) {
                            int i10 = a2 & length;
                            Object[] objArr3 = c2496n5.f32548d;
                            Object obj2 = objArr3[i10];
                            if (obj2 == null) {
                                objArr3[i10] = next;
                                c2496n5.f32549e += hashCode;
                                c2496n5.a(next);
                                break;
                            } else if (!obj2.equals(next)) {
                                a2 = i10 + 1;
                            }
                        }
                    }
                }
                c2496n5.f32548d = null;
                c2496n5.a(next);
            }
        }
    }

    public SecretKey o() {
        SecretKey secretKey;
        KeyStore.Entry entry = ((KeyStore) ((Lazy) this.f32377a).getValue()).getEntry("recck", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null && (secretKey = secretKeyEntry.getSecretKey()) != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("recck", 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").build());
        return keyGenerator.generateKey();
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        C3067t c3067t = (C3067t) this.f32377a;
        Exception i10 = task.i();
        if (i10 != null) {
            c3067t.h0(i10);
        } else if (((C4881q) task).f55170d) {
            c3067t.b(null);
        } else {
            c3067t.U(task.j());
        }
    }

    public void p(List list) {
        synchronized (C2486m4.class) {
            try {
                C2486m4 c2486m4 = (C2486m4) this.f32377a;
                if (c2486m4 != null) {
                    c2486m4.d(list);
                }
            } catch (Exception unused) {
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public void q(int i10, Object obj, InterfaceC2580x0 interfaceC2580x0) {
        C0111h c0111h = (C0111h) this.f32377a;
        AbstractC2552u abstractC2552u = (AbstractC2552u) obj;
        c0111h.O(i10, 2);
        c0111h.X(abstractC2552u.e(interfaceC2580x0));
        interfaceC2580x0.h(abstractC2552u, this);
    }

    public C2446i0(int i10) {
        int collectionSizeOrDefault;
        switch (i10) {
            case 5:
                this.f32377a = new ArrayDeque();
                break;
            case 11:
                System.currentTimeMillis();
                W4 w42 = new W4();
                M6.r("This stopwatch is already running.", !w42.f32116a);
                w42.f32116a = true;
                w42.f32118c = System.nanoTime();
                this.f32377a = w42;
                break;
            case 15:
                List<String> listOf = CollectionsKt.listOf("www.recaptcha.net", "www.gstatic.com/recaptcha", "www.gstatic.cn/recaptcha");
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                for (String str : listOf) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 9);
                    sb2.append("https://");
                    sb2.append(str);
                    sb2.append("/");
                    arrayList.add(sb2.toString());
                }
                this.f32377a = arrayList;
                break;
            case 16:
                this.f32377a = LazyKt.lazy(L4.f31827a);
                break;
            case 19:
                break;
            case 20:
                this.f32377a = new AtomicBoolean(false);
                break;
            default:
                int i11 = AbstractC2570w.f32705a;
                this.f32377a = new C2446i0(new InterfaceC2473l0[]{P.f31896b, f32376b});
                break;
        }
    }

    public C2446i0(Application application, int i10) {
        switch (i10) {
            case 13:
                C2486m4 c2486m4 = null;
                try {
                    C2486m4 c2486m42 = C2486m4.f32509c;
                    c2486m42 = c2486m42 == null ? new C2486m4(application, C2486m4.f32508b, null, C2486m4.f32507a) : c2486m42;
                    C2486m4.f32509c = c2486m42;
                    c2486m4 = c2486m42;
                } catch (Exception unused) {
                }
                this.f32377a = c2486m4;
                break;
            case 18:
                this.f32377a = application.getSharedPreferences("_GRECAPTCHA", 0);
                break;
            default:
                this.f32377a = application;
                new ConcurrentHashMap();
                LinkedHashMap s6 = kotlin.collections.y.s(new Pair(0, S0.NET_CAPABILITY_MMS), new Pair(1, S0.NET_CAPABILITY_SUPL), new Pair(2, S0.NET_CAPABILITY_DUN), new Pair(3, S0.NET_CAPABILITY_FOTA), new Pair(4, S0.NET_CAPABILITY_IMS), new Pair(5, S0.NET_CAPABILITY_CBS), new Pair(6, S0.NET_CAPABILITY_WIFI_P2P), new Pair(7, S0.NET_CAPABILITY_IA), new Pair(8, S0.NET_CAPABILITY_RCS), new Pair(9, S0.NET_CAPABILITY_XCAP), new Pair(10, S0.NET_CAPABILITY_EIMS), new Pair(11, S0.NET_CAPABILITY_NOT_METERED), new Pair(12, S0.NET_CAPABILITY_INTERNET), new Pair(13, S0.NET_CAPABILITY_NOT_RESTRICTED), new Pair(14, S0.NET_CAPABILITY_TRUSTED), new Pair(15, S0.NET_CAPABILITY_NOT_VPN));
                s6.put(17, S0.NET_CAPABILITY_CAPTIVE_PORTAL);
                s6.put(16, S0.NET_CAPABILITY_VALIDATED);
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28) {
                    s6.put(18, S0.NET_CAPABILITY_NOT_ROAMING);
                    s6.put(19, S0.NET_CAPABILITY_FOREGROUND);
                    s6.put(20, S0.NET_CAPABILITY_NOT_CONGESTED);
                    s6.put(21, S0.NET_CAPABILITY_NOT_SUSPENDED);
                }
                if (i11 >= 29) {
                    s6.put(23, S0.NET_CAPABILITY_MCX);
                }
                if (i11 >= 30) {
                    s6.put(25, S0.NET_CAPABILITY_TEMPORARILY_NOT_METERED);
                }
                if (i11 >= 31) {
                    s6.put(32, S0.NET_CAPABILITY_HEAD_UNIT);
                    s6.put(29, S0.NET_CAPABILITY_ENTERPRISE);
                }
                if (i11 >= 33) {
                    s6.put(35, S0.NET_CAPABILITY_PRIORITIZE_BANDWIDTH);
                    s6.put(34, S0.NET_CAPABILITY_PRIORITIZE_LATENCY);
                    s6.put(33, S0.NET_CAPABILITY_MMTEL);
                    break;
                }
                break;
        }
    }
}
