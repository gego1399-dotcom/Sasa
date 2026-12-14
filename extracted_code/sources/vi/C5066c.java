package vi;

import Ak.C0104a;
import C2.C0210c;
import C2.M;
import C2.P;
import C2.y;
import E6.o;
import E6.s;
import Gl.A;
import Gl.G;
import Gl.w;
import I4.k;
import L4.l;
import L4.m;
import L6.v;
import L6.x;
import Na.N;
import Od.t;
import P.X;
import P2.u;
import R3.B;
import Rj.C;
import Rj.InterfaceC0848d;
import Rj.z;
import S0.E0;
import S0.EnumC0890z;
import T0.C0933v0;
import T0.S0;
import V2.r;
import Vl.C1022m;
import ak.InterfaceC1189h;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.compose.ui.node.LayoutNode;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.e0;
import com.adjust.sdk.Constants;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.rememberme.data.AuthenticationApi;
import com.facebook.login.GetTokenLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.measurement.BinderC2210j5;
import com.google.android.gms.internal.measurement.C2124b;
import com.google.android.gms.internal.measurement.C2230l5;
import com.google.android.gms.internal.measurement.C2250n5;
import com.google.android.gms.internal.measurement.C2260o5;
import com.google.android.gms.internal.measurement.R2;
import com.google.android.recaptcha.internal.AbstractC2550t6;
import com.google.android.recaptcha.internal.C2446i0;
import com.google.android.recaptcha.internal.C2534s;
import com.google.android.recaptcha.internal.C2583x3;
import com.google.android.recaptcha.internal.C2592y3;
import com.google.android.recaptcha.internal.C6;
import com.google.android.recaptcha.internal.U4;
import com.google.android.recaptcha.internal.U5;
import com.google.android.recaptcha.internal.W7;
import com.google.android.recaptcha.internal.Z7;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dc.C2914i0;
import dl.K0;
import io.sentry.protocol.User;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import k3.F;
import k3.p;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md.K;
import nl.AbstractC4453d;
import oi.C4526b;
import org.json.JSONException;
import org.json.JSONObject;
import p0.C4557b;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import ui.InterfaceC4975s;
import xe.C5200d;
import y0.j;
import z2.C5387m;
import z2.E;

/* renamed from: vi.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5066c implements InterfaceC4975s, InterfaceC4723b, v, H3.e, B, N, RemoteCall, U4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56855a;

    /* renamed from: b, reason: collision with root package name */
    public Object f56856b;

    /* renamed from: c, reason: collision with root package name */
    public Object f56857c;

    /* renamed from: d, reason: collision with root package name */
    public Object f56858d;

    public C5066c(Qf.c cVar) {
        this.f56855a = 12;
        this.f56857c = Executors.newCachedThreadPool();
        this.f56858d = new AtomicBoolean(false);
        this.f56856b = cVar;
    }

    public static final /* synthetic */ C2592y3 H(C5066c c5066c, Exception exc) {
        C2446i0 c2446i0 = (C2446i0) c5066c.f56857c;
        C2583x3 c2583x3 = C2583x3.f32729C0;
        int i10 = 8;
        return exc instanceof K0 ? c2446i0.f(exc, new C2592y3(c2583x3, C2583x3.f32762c, exc.getMessage(), i10)) : exc instanceof C2592y3 ? c2446i0.f(exc, (C2592y3) exc) : c2446i0.f(exc, new C2592y3(c2583x3, C2583x3.f32779l, exc.getMessage(), i10));
    }

    public static void J(r rVar, C5066c c5066c) {
        C5066c c5066c2 = (C5066c) rVar.f16520b;
        long[] jArr = (long[]) c5066c.f56856b;
        long[] jArr2 = (long[]) c5066c2.f56856b;
        long[] jArr3 = (long[]) rVar.f16521c;
        AbstractC2550t6.B(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) c5066c.f56857c;
        long[] jArr5 = (long[]) c5066c2.f56857c;
        long[] jArr6 = (long[]) c5066c2.f56858d;
        AbstractC2550t6.B(jArr4, jArr5, jArr6);
        AbstractC2550t6.B((long[]) c5066c.f56858d, jArr6, jArr3);
    }

    public X A() {
        X x10 = (X) this.f56857c;
        if (x10 != null) {
            return x10;
        }
        Intrinsics.k("keyboardActions");
        throw null;
    }

    public void B(Throwable th2) {
        String str = th2 instanceof OutOfMemoryError ? "Firebase Database encountered an OutOfMemoryError. You may need to reduce the amount of data you are syncing to the client (e.g. by using queries or syncing a deeper path). See https://firebase.google.com/docs/database/ios/structure-data#best_practices_for_data_structure and https://firebase.google.com/docs/database/android/retrieve-data#filtering_data" : th2 instanceof NoClassDefFoundError ? "A symbol that the Firebase Database SDK depends on failed to load. This usually indicates that your project includes an incompatible version of another Firebase dependency. If updating your dependencies to the latest version does not resolve this issue, please file a report at https://github.com/firebase/firebase-android-sdk" : th2 instanceof Yd.d ? "" : "Uncaught exception in Firebase Database runloop (22.0.1). If you are not already on the latest version of the Firebase SDKs, try updating your dependencies. Should this problem persist, please file a report at https://github.com/firebase/firebase-android-sdk";
        ((C2914i0) this.f56857c).j(str, th2);
        new Handler(((Zd.d) this.f56858d).f19300a.getMainLooper()).post(new K(17, str, th2));
        ((ge.b) this.f56856b).shutdownNow();
    }

    public boolean C() {
        return !(((E0) ((u) this.f56856b).f12196b).isEmpty() && ((E0) ((u) this.f56858d).f12196b).isEmpty() && ((E0) ((u) this.f56857c).f12196b).isEmpty());
    }

    public void D(Activity activity, k kVar) {
        WeakHashMap weakHashMap = (WeakHashMap) this.f56858d;
        Intrinsics.d(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f56857c;
        reentrantLock.lock();
        try {
            if (Intrinsics.areEqual(kVar, (k) weakHashMap.get(activity))) {
                return;
            }
            reentrantLock.unlock();
            Iterator it = ((m) ((Fi.N) this.f56856b).f5207b).f9719b.iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                if (Intrinsics.areEqual(lVar.f9713a, activity)) {
                    lVar.f9715c = kVar;
                    lVar.f9714b.accept(kVar);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public void E(EnumC1342p enumC1342p) {
        e0 e0Var = (e0) this.f56858d;
        if (e0Var != null) {
            e0Var.run();
        }
        e0 e0Var2 = new e0((C1351z) this.f56856b, enumC1342p);
        this.f56858d = e0Var2;
        Handler handler = (Handler) this.f56857c;
        Intrinsics.checkNotNull(e0Var2);
        handler.postAtFrontOfQueue(e0Var2);
    }

    public boolean F(int i10) {
        S0 s02;
        if (i10 == 7) {
            A();
        } else if (i10 == 2) {
            A();
        } else if (i10 == 6) {
            A();
        } else if (i10 == 5) {
            A();
        } else if (i10 == 3) {
            A();
        } else if (i10 == 4) {
            A();
        } else if (i10 != 1 && i10 != 0) {
            throw new IllegalStateException("invalid ImeAction");
        }
        if (i10 == 6) {
            j jVar = (j) this.f56858d;
            if (jVar != null) {
                ((y0.l) jVar).g(1);
                return true;
            }
            Intrinsics.k("focusManager");
            throw null;
        }
        if (i10 != 5) {
            if (i10 != 7 || (s02 = (S0) this.f56856b) == null) {
                return false;
            }
            ((C0933v0) s02).a();
            return true;
        }
        j jVar2 = (j) this.f56858d;
        if (jVar2 != null) {
            ((y0.l) jVar2).g(2);
            return true;
        }
        Intrinsics.k("focusManager");
        throw null;
    }

    public void G(w type) {
        Intrinsics.d(type, "type");
        if (Intrinsics.areEqual(type.f5994b, "multipart")) {
            this.f56857c = type;
        } else {
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(2:3|(11:5|6|(1:(1:9)(2:27|28))(2:29|(1:31))|10|11|12|(1:14)|22|16|17|18))|32|6|(0)(0)|10|11|12|(0)|22|16|17|18|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0083, code lost:
    
        if (r2.delete() != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007f A[Catch: Exception -> 0x0086, all -> 0x0088, TRY_LEAVE, TryCatch #0 {all -> 0x0088, blocks: (B:12:0x004c, B:14:0x007f, B:16:0x008a), top: B:11:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object I(java.lang.String r9, Cj.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.google.android.recaptcha.internal.M4
            if (r0 == 0) goto L13
            r0 = r10
            com.google.android.recaptcha.internal.M4 r0 = (com.google.android.recaptcha.internal.M4) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.M4 r0 = new com.google.android.recaptcha.internal.M4
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f31848k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            nl.c r9 = r0.f31847j
            java.lang.String r0 = r0.n
            kotlin.ResultKt.a(r10)
            r10 = r9
            r9 = r0
            goto L4a
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.a(r10)
            java.lang.Object r10 = r8.f56857c
            nl.c r10 = (nl.C4452c) r10
            r0.n = r9
            r0.f31847j = r10
            r0.m = r3
            java.lang.Object r0 = r10.a(r0)
            if (r0 == r1) goto L96
        L4a:
            r0 = 0
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            java.lang.Object r4 = r8.f56856b     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            android.content.Context r4 = (android.content.Context) r4     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            java.io.File r4 = r4.getCacheDir()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            java.lang.Object r5 = r8.f56858d     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            int r6 = r5.length()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            java.lang.String r7 = java.lang.String.valueOf(r9)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            int r7 = r7.length()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            int r6 = r6 + r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            r7.<init>(r6)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            r7.append(r5)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            r7.append(r9)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            java.lang.String r9 = r7.toString()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            r2.<init>(r4, r9)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            boolean r9 = r2.exists()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            if (r9 == 0) goto L86
            boolean r9 = r2.delete()     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> L88
            if (r9 == 0) goto L86
            goto L8a
        L86:
            r3 = r0
            goto L8a
        L88:
            r9 = move-exception
            goto L92
        L8a:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L88
            r10.c(r1)
            return r9
        L92:
            r10.c(r1)
            throw r9
        L96:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vi.C5066c.I(java.lang.String, Cj.c):java.lang.Object");
    }

    public void K(String str) {
        this.f56856b = str;
    }

    public void L(boolean z5) {
        this.f56857c = Boolean.valueOf(z5);
    }

    public byte[] M() {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        long[] jArr11 = new long[10];
        long[] jArr12 = new long[10];
        long[] jArr13 = new long[10];
        long[] jArr14 = (long[]) this.f56858d;
        AbstractC2550t6.D(jArr4, jArr14);
        AbstractC2550t6.D(jArr13, jArr4);
        AbstractC2550t6.D(jArr12, jArr13);
        AbstractC2550t6.B(jArr5, jArr12, jArr14);
        AbstractC2550t6.B(jArr6, jArr5, jArr4);
        AbstractC2550t6.D(jArr12, jArr6);
        AbstractC2550t6.B(jArr7, jArr12, jArr5);
        AbstractC2550t6.D(jArr12, jArr7);
        AbstractC2550t6.D(jArr13, jArr12);
        AbstractC2550t6.D(jArr12, jArr13);
        AbstractC2550t6.D(jArr13, jArr12);
        AbstractC2550t6.D(jArr12, jArr13);
        AbstractC2550t6.B(jArr8, jArr12, jArr7);
        AbstractC2550t6.D(jArr12, jArr8);
        AbstractC2550t6.D(jArr13, jArr12);
        for (int i10 = 2; i10 < 10; i10 += 2) {
            AbstractC2550t6.D(jArr12, jArr13);
            AbstractC2550t6.D(jArr13, jArr12);
        }
        AbstractC2550t6.B(jArr9, jArr13, jArr8);
        AbstractC2550t6.D(jArr12, jArr9);
        AbstractC2550t6.D(jArr13, jArr12);
        for (int i11 = 2; i11 < 20; i11 += 2) {
            AbstractC2550t6.D(jArr12, jArr13);
            AbstractC2550t6.D(jArr13, jArr12);
        }
        AbstractC2550t6.B(jArr12, jArr13, jArr9);
        AbstractC2550t6.D(jArr13, jArr12);
        AbstractC2550t6.D(jArr12, jArr13);
        for (int i12 = 2; i12 < 10; i12 += 2) {
            AbstractC2550t6.D(jArr13, jArr12);
            AbstractC2550t6.D(jArr12, jArr13);
        }
        AbstractC2550t6.B(jArr10, jArr12, jArr8);
        AbstractC2550t6.D(jArr12, jArr10);
        AbstractC2550t6.D(jArr13, jArr12);
        for (int i13 = 2; i13 < 50; i13 += 2) {
            AbstractC2550t6.D(jArr12, jArr13);
            AbstractC2550t6.D(jArr13, jArr12);
        }
        AbstractC2550t6.B(jArr11, jArr13, jArr10);
        AbstractC2550t6.D(jArr13, jArr11);
        AbstractC2550t6.D(jArr12, jArr13);
        for (int i14 = 2; i14 < 100; i14 += 2) {
            AbstractC2550t6.D(jArr13, jArr12);
            AbstractC2550t6.D(jArr12, jArr13);
        }
        AbstractC2550t6.B(jArr13, jArr12, jArr11);
        AbstractC2550t6.D(jArr12, jArr13);
        AbstractC2550t6.D(jArr13, jArr12);
        for (int i15 = 2; i15 < 50; i15 += 2) {
            AbstractC2550t6.D(jArr12, jArr13);
            AbstractC2550t6.D(jArr13, jArr12);
        }
        AbstractC2550t6.B(jArr12, jArr13, jArr10);
        AbstractC2550t6.D(jArr13, jArr12);
        AbstractC2550t6.D(jArr12, jArr13);
        AbstractC2550t6.D(jArr13, jArr12);
        AbstractC2550t6.D(jArr12, jArr13);
        AbstractC2550t6.D(jArr13, jArr12);
        AbstractC2550t6.B(jArr, jArr13, jArr6);
        AbstractC2550t6.B(jArr2, (long[]) this.f56856b, jArr);
        AbstractC2550t6.B(jArr3, (long[]) this.f56857c, jArr);
        byte[] G5 = AbstractC2550t6.G(jArr3);
        G5[31] = (byte) (((AbstractC2550t6.G(jArr2)[0] & 1) << 7) ^ G5[31]);
        return G5;
    }

    public void N() {
        this.f56858d = Boolean.TRUE;
    }

    public N1.b O() {
        Boolean bool = (Boolean) this.f56857c;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (((Boolean) this.f56858d) != null) {
            return new N1.b((String) this.f56856b, bool.booleanValue(), ((Boolean) this.f56858d).booleanValue());
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }

    public Z7 P() {
        C2534s a2;
        if (((W7) this.f56856b) == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        BigInteger bigInteger = (BigInteger) this.f56857c;
        if (bigInteger == null) {
            throw new GeneralSecurityException("Cannot build without modulus");
        }
        int bitLength = bigInteger.bitLength();
        W7 w72 = (W7) this.f56856b;
        int i10 = w72.f32120a;
        if (bitLength != i10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(bitLength).length() + 56 + String.valueOf(i10).length());
            sb2.append("Got modulus size ");
            sb2.append(bitLength);
            sb2.append(", but parameters requires modulus size ");
            sb2.append(i10);
            throw new GeneralSecurityException(sb2.toString());
        }
        U5 u52 = w72.f32122c;
        U5 u53 = U5.f32057G;
        if (u52 != u53 && ((Integer) this.f56858d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (u52 == u53 && ((Integer) this.f56858d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (u52 == u53) {
            a2 = C6.f31571a;
        } else if (u52 == U5.f32056F || u52 == U5.f32055E) {
            a2 = C6.a(((Integer) this.f56858d).intValue());
        } else {
            if (u52 != U5.f32054D) {
                throw new IllegalStateException("Unknown RsaSsaPkcs1Parameters.Variant: ".concat(String.valueOf(((W7) this.f56856b).f32122c)));
            }
            a2 = C6.b(((Integer) this.f56858d).intValue());
        }
        return new Z7((W7) this.f56856b, (BigInteger) this.f56857c, a2, (Integer) this.f56858d);
    }

    @Override // R3.B
    public void a(y yVar) {
        long d7;
        long j10;
        ((M) this.f56857c).getClass();
        String str = P.f2293a;
        M m = (M) this.f56857c;
        synchronized (m) {
            try {
                long j11 = m.f2288c;
                d7 = j11 != -9223372036854775807L ? j11 + m.f2287b : m.d();
            } finally {
            }
        }
        M m6 = (M) this.f56857c;
        synchronized (m6) {
            j10 = m6.f2287b;
        }
        if (d7 == -9223372036854775807L || j10 == -9223372036854775807L) {
            return;
        }
        androidx.media3.common.b bVar = (androidx.media3.common.b) this.f56856b;
        if (j10 != bVar.f21813s) {
            C5387m a2 = bVar.a();
            a2.f58930r = j10;
            androidx.media3.common.b bVar2 = new androidx.media3.common.b(a2);
            this.f56856b = bVar2;
            ((F) this.f56858d).b(bVar2);
        }
        int a10 = yVar.a();
        ((F) this.f56858d).c(a10, yVar);
        ((F) this.f56858d).d(d7, 1, a10, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        C2250n5 c2250n5 = (C2250n5) ((C2260o5) obj).getService();
        BinderC2210j5 binderC2210j5 = new BinderC2210j5((C2230l5) this.f56856b, (ListenerHolder) this.f56858d);
        String str = (String) this.f56857c;
        Parcel I02 = c2250n5.I0();
        I02.writeString(str);
        R2.c(I02, binderC2210j5);
        c2250n5.L0(28, I02);
    }

    @Override // R3.B
    public void b(M m, p pVar, R3.F f6) {
        this.f56857c = m;
        f6.a();
        f6.d();
        F B10 = pVar.B(f6.f13471d, 5);
        this.f56858d = B10;
        B10.b((androidx.media3.common.b) this.f56856b);
    }

    @Override // H3.e
    public int c(long j10) {
        long[] jArr = (long[]) this.f56858d;
        int b7 = P.b(jArr, j10, false);
        if (b7 < jArr.length) {
            return b7;
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.f56855a) {
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                C5066c c5066c = new C5066c(((C2124b) this.f56856b).clone());
                Iterator it = ((ArrayList) this.f56858d).iterator();
                while (it.hasNext()) {
                    ((ArrayList) c5066c.f56858d).add(((C2124b) it.next()).clone());
                }
                return c5066c;
            default:
                return super.clone();
        }
    }

    @Override // Na.N
    public void d(ya.i iVar) {
        GetTokenLoginMethodHandler getTokenLoginMethodHandler = (GetTokenLoginMethodHandler) this.f56857c;
        LoginClient d7 = getTokenLoginMethodHandler.d();
        LoginClient.Request request = getTokenLoginMethodHandler.d().f26816g;
        String message = iVar == null ? null : iVar.getMessage();
        ArrayList arrayList = new ArrayList();
        arrayList.add("Caught exception");
        if (message != null) {
            arrayList.add(message);
        }
        d7.c(new LoginClient.Result(request, com.facebook.login.e.ERROR, null, null, TextUtils.join(": ", arrayList), null));
    }

    @Override // ui.InterfaceC4975s
    public void e(Object obj, C4526b scope) {
        C5067d plugin = (C5067d) obj;
        Intrinsics.d(plugin, "plugin");
        Intrinsics.d(scope, "scope");
        C5065b c5065b = new C5065b(plugin.f56859a, scope, plugin.f56860b);
        plugin.f56861c.invoke(c5065b);
        plugin.f56862d = c5065b.f56854d;
        Iterator it = c5065b.f56853c.iterator();
        while (it.hasNext()) {
            C5068e c5068e = (C5068e) it.next();
            c5068e.getClass();
            c5068e.f56863a.a(scope, c5068e.f56864b);
        }
    }

    @Override // H3.e
    public List f(long j10) {
        List list = (List) this.f56856b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            long[] jArr = (long[]) this.f56857c;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                Q3.c cVar = (Q3.c) list.get(i10);
                B2.b bVar = cVar.f12732a;
                if (bVar.f1448e == -3.4028235E38f) {
                    arrayList2.add(cVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList2, new I3.d(6));
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            B2.a a2 = ((Q3.c) arrayList2.get(i12)).f12732a.a();
            a2.f1413e = (-1) - i12;
            a2.f1414f = 1;
            arrayList.add(a2.a());
        }
        return arrayList;
    }

    @Override // L6.v
    public Bitmap g(BitmapFactory.Options options) {
        x xVar = (x) ((com.bumptech.glide.load.data.h) this.f56856b).f25530b;
        xVar.reset();
        return BitmapFactory.decodeStream(xVar, null, options);
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        A httpClient = (A) ((InterfaceC4725d) this.f56856b).get();
        Ig.M moshi = (Ig.M) ((InterfaceC4725d) this.f56857c).get();
        Environment environment = (Environment) ((C4724c) this.f56858d).f54621a;
        Intrinsics.d(httpClient, "httpClient");
        Intrinsics.d(moshi, "moshi");
        Intrinsics.d(environment, "environment");
        Em.X x10 = new Em.X(0);
        x10.e(com.bumptech.glide.d.j(environment));
        x10.a(new Gm.a(moshi));
        x10.f4418b = httpClient;
        Object b7 = x10.f().b(AuthenticationApi.class);
        Intrinsics.c(b7, "create(...)");
        return (AuthenticationApi) b7;
    }

    @Override // ui.InterfaceC4975s
    public Mi.a getKey() {
        return (Mi.a) this.f56858d;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0080 A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #0 {all -> 0x008c, blocks: (B:12:0x004d, B:14:0x0080), top: B:11:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.google.android.recaptcha.internal.U4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.google.android.recaptcha.internal.N4
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.recaptcha.internal.N4 r0 = (com.google.android.recaptcha.internal.N4) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L1a
        L13:
            com.google.android.recaptcha.internal.N4 r0 = new com.google.android.recaptcha.internal.N4
            Cj.c r8 = (Cj.c) r8
            r0.<init>(r6, r8)
        L1a:
            java.lang.Object r8 = r0.f31870k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            nl.c r7 = r0.f31869j
            java.lang.String r0 = r0.n
            kotlin.ResultKt.a(r8)
            r8 = r7
            r7 = r0
            goto L4c
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.a(r8)
            java.lang.Object r8 = r6.f56857c
            nl.c r8 = (nl.C4452c) r8
            r0.n = r7
            r0.f31869j = r8
            r0.m = r3
            java.lang.Object r0 = r8.a(r0)
            if (r0 == r1) goto L97
        L4c:
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r2 = r6.f56856b     // Catch: java.lang.Throwable -> L8c
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Throwable -> L8c
            java.io.File r2 = r2.getCacheDir()     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r3 = r6.f56858d     // Catch: java.lang.Throwable -> L8c
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L8c
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L8c
            java.lang.String r5 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L8c
            int r5 = r5.length()     // Catch: java.lang.Throwable -> L8c
            int r4 = r4 + r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8c
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L8c
            r5.append(r3)     // Catch: java.lang.Throwable -> L8c
            r5.append(r7)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r7 = r5.toString()     // Catch: java.lang.Throwable -> L8c
            r1.<init>(r2, r7)     // Catch: java.lang.Throwable -> L8c
            boolean r7 = r1.exists()     // Catch: java.lang.Throwable -> L8c
            if (r7 == 0) goto L8e
            byte[] r7 = kotlin.io.FilesKt.c0(r1)     // Catch: java.lang.Throwable -> L8c
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L8c
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L8c
            r2.<init>(r7, r1)     // Catch: java.lang.Throwable -> L8c
            goto L8f
        L8c:
            r7 = move-exception
            goto L93
        L8e:
            r2 = r0
        L8f:
            r8.c(r0)
            return r2
        L93:
            r8.c(r0)
            throw r7
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vi.C5066c.h(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // H3.e
    public long i(int i10) {
        long[] jArr = (long[]) this.f56858d;
        P4.y.k(i10 >= 0);
        P4.y.k(i10 < jArr.length);
        return jArr[i10];
    }

    @Override // L6.v
    public void j() {
        x xVar = (x) ((com.bumptech.glide.load.data.h) this.f56856b).f25530b;
        synchronized (xVar) {
            xVar.f9789c = xVar.f9787a.length;
        }
    }

    @Override // Na.N
    public void k(JSONObject jSONObject) {
        String string;
        Bundle bundle = (Bundle) this.f56856b;
        GetTokenLoginMethodHandler getTokenLoginMethodHandler = (GetTokenLoginMethodHandler) this.f56857c;
        if (jSONObject == null) {
            string = null;
        } else {
            try {
                string = jSONObject.getString(User.JsonKeys.ID);
            } catch (JSONException e10) {
                LoginClient d7 = getTokenLoginMethodHandler.d();
                LoginClient.Request request = getTokenLoginMethodHandler.d().f26816g;
                String message = e10.getMessage();
                ArrayList arrayList = new ArrayList();
                arrayList.add("Caught exception");
                if (message != null) {
                    arrayList.add(message);
                }
                d7.c(new LoginClient.Result(request, com.facebook.login.e.ERROR, null, null, TextUtils.join(": ", arrayList), null));
                return;
            }
        }
        bundle.putString("com.facebook.platform.extra.USER_ID", string);
        getTokenLoginMethodHandler.l((LoginClient.Request) this.f56858d, bundle);
    }

    @Override // L6.v
    public int l() {
        List list = (List) this.f56858d;
        x xVar = (x) ((com.bumptech.glide.load.data.h) this.f56856b).f25530b;
        xVar.reset();
        return io.sentry.config.a.J(list, xVar, (F6.f) this.f56857c);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f A[Catch: all -> 0x0094, TryCatch #0 {all -> 0x0094, blocks: (B:12:0x0051, B:13:0x0067, B:15:0x006f, B:17:0x0078, B:19:0x007c, B:21:0x008a, B:23:0x007f, B:24:0x0084, B:26:0x0085, B:29:0x0098, B:31:0x0107, B:34:0x010e, B:35:0x0115, B:36:0x0116), top: B:11:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.google.android.recaptcha.internal.U4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vi.C5066c.m(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // H3.e
    public int n() {
        return ((long[]) this.f56858d).length;
    }

    @Override // ui.InterfaceC4975s
    public Object o(Function1 block) {
        Intrinsics.d(block, "block");
        Object invoke = ((Function0) this.f56856b).invoke();
        block.invoke(invoke);
        return new C5067d((Mi.a) this.f56858d, invoke, (Function1) this.f56857c);
    }

    @Override // L6.v
    public ImageHeaderParser$ImageType p() {
        List list = (List) this.f56858d;
        x xVar = (x) ((com.bumptech.glide.load.data.h) this.f56856b).f25530b;
        xVar.reset();
        return io.sentry.config.a.K(list, xVar, (F6.f) this.f56857c);
    }

    public void q() {
        Yf.a aVar = (Yf.a) ((ArrayDeque) this.f56857c).poll();
        this.f56858d = aVar;
        if (aVar != null) {
            aVar.executeOnExecutor((ThreadPoolExecutor) this.f56856b, new Object[0]);
        }
    }

    public void r(LayoutNode layoutNode, EnumC0890z enumC0890z) {
        u uVar = (u) this.f56856b;
        u uVar2 = (u) this.f56857c;
        u uVar3 = (u) this.f56858d;
        int ordinal = enumC0890z.ordinal();
        if (ordinal == 0) {
            uVar.M(layoutNode);
            uVar3.M(layoutNode);
            return;
        }
        if (ordinal == 1) {
            uVar2.M(layoutNode);
            uVar3.M(layoutNode);
            return;
        }
        if (ordinal == 2) {
            if (layoutNode.f20956g != null) {
                uVar3.M(layoutNode);
                return;
            } else {
                uVar.M(layoutNode);
                return;
            }
        }
        if (ordinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (layoutNode.f20956g != null) {
            uVar3.M(layoutNode);
        } else {
            uVar2.M(layoutNode);
        }
    }

    public void s(Gl.r rVar, G body) {
        Intrinsics.d(body, "body");
        if (rVar.f("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (rVar.f("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        t(new Gl.x(rVar, body));
    }

    public void t(Gl.x part) {
        Intrinsics.d(part, "part");
        ((ArrayList) this.f56858d).add(part);
    }

    public String toString() {
        switch (this.f56855a) {
            case 16:
                String str = (String) this.f56858d;
                String str2 = (String) this.f56857c;
                StringBuilder sb2 = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f56856b;
                if (uri != null) {
                    sb2.append(" uri=");
                    sb2.append(String.valueOf(uri));
                }
                if (str2 != null) {
                    sb2.append(" action=");
                    sb2.append(str2);
                }
                if (str != null) {
                    sb2.append(" mimetype=");
                    sb2.append(str);
                }
                sb2.append(" }");
                String sb3 = sb2.toString();
                Intrinsics.c(sb3, "sb.toString()");
                return sb3;
            default:
                return super.toString();
        }
    }

    public String u(String str) {
        HttpURLConnection a2 = ((Qf.c) this.f56856b).a(new URL(str));
        try {
            a2.setRequestMethod("GET");
            InputStream inputStream = a2.getInputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString(Constants.ENCODING);
                        inputStream.close();
                        return byteArrayOutputStream2;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } finally {
            a2.disconnect();
        }
    }

    public Gl.y v() {
        ArrayList arrayList = (ArrayList) this.f56858d;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
        return new Gl.y((C1022m) this.f56856b, (w) this.f56857c, Hl.b.x(arrayList));
    }

    public String w(String str, long j10, int i10, long j11) {
        ArrayList arrayList = (ArrayList) this.f56856b;
        ArrayList arrayList2 = (ArrayList) this.f56858d;
        ArrayList arrayList3 = (ArrayList) this.f56857c;
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < arrayList3.size(); i11++) {
            sb2.append((String) arrayList.get(i11));
            if (((Integer) arrayList3.get(i11)).intValue() == 1) {
                sb2.append(str);
            } else if (((Integer) arrayList3.get(i11)).intValue() == 2) {
                sb2.append(String.format(Locale.US, (String) arrayList2.get(i11), Long.valueOf(j10)));
            } else if (((Integer) arrayList3.get(i11)).intValue() == 3) {
                sb2.append(String.format(Locale.US, (String) arrayList2.get(i11), Integer.valueOf(i10)));
            } else if (((Integer) arrayList3.get(i11)).intValue() == 4) {
                sb2.append(String.format(Locale.US, (String) arrayList2.get(i11), Long.valueOf(j11)));
            }
        }
        sb2.append((String) arrayList.get(arrayList3.size()));
        return sb2.toString();
    }

    public void x(long j10, y yVar) {
        if (yVar.a() < 9) {
            return;
        }
        int m = yVar.m();
        int m6 = yVar.m();
        int z5 = yVar.z();
        if (m == 434 && m6 == 1195456820 && z5 == 3) {
            ((C0210c) this.f56858d).a(j10, yVar);
        }
    }

    public boolean y(LayoutNode layoutNode) {
        return !(layoutNode.f20956g == null) && (((E0) ((u) this.f56856b).f12196b).contains(layoutNode) || ((E0) ((u) this.f56857c).f12196b).contains(layoutNode));
    }

    public void z(p pVar, R3.F f6) {
        F[] fArr = (F[]) this.f56857c;
        for (int i10 = 0; i10 < fArr.length; i10++) {
            f6.a();
            f6.d();
            F B10 = pVar.B(f6.f13471d, 3);
            androidx.media3.common.b bVar = (androidx.media3.common.b) ((List) this.f56856b).get(i10);
            String str = bVar.n;
            P4.y.i("Invalid closed caption MIME type provided: %s", str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            C5387m c5387m = new C5387m();
            f6.d();
            c5387m.f58915a = f6.f13472e;
            c5387m.f58926l = E.p("video/mp2t");
            c5387m.m = E.p(str);
            c5387m.f58919e = bVar.f21801e;
            c5387m.f58918d = bVar.f21800d;
            c5387m.f58910J = bVar.f21791K;
            c5387m.f58928p = bVar.f21811q;
            A.B.A(c5387m, B10);
            fArr[i10] = B10;
        }
    }

    public /* synthetic */ C5066c(Object obj, Object obj2, Object obj3, int i10) {
        this.f56855a = i10;
        this.f56856b = obj;
        this.f56857c = obj2;
        this.f56858d = obj3;
    }

    public C5066c(Tc.e eVar, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, C4724c c4724c) {
        this.f56855a = 1;
        this.f56856b = interfaceC4725d;
        this.f56857c = interfaceC4725d2;
        this.f56858d = c4724c;
    }

    public C5066c(Application application) {
        this.f56855a = 27;
        this.f56856b = application;
        this.f56857c = AbstractC4453d.a();
        this.f56858d = "rce_";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5066c(r rVar) {
        this(28);
        this.f56855a = 28;
        J(rVar, this);
    }

    public C5066c(C2124b c2124b) {
        this.f56855a = 24;
        this.f56856b = c2124b;
        this.f56857c = c2124b.clone();
        this.f56858d = new ArrayList();
    }

    public C5066c(C5066c c5066c) {
        this.f56855a = 28;
        this.f56856b = Arrays.copyOf((long[]) c5066c.f56856b, 10);
        this.f56857c = Arrays.copyOf((long[]) c5066c.f56857c, 10);
        this.f56858d = Arrays.copyOf((long[]) c5066c.f56858d, 10);
    }

    public C5066c(androidx.lifecycle.A a2) {
        this.f56855a = 22;
        this.f56856b = new C1351z(a2, true);
        this.f56857c = new Handler();
    }

    public C5066c(S0 s02) {
        this.f56855a = 10;
        this.f56856b = s02;
    }

    public C5066c(ArrayList arrayList) {
        this.f56855a = 11;
        this.f56856b = Collections.unmodifiableList(new ArrayList(arrayList));
        this.f56857c = new long[arrayList.size() * 2];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Q3.c cVar = (Q3.c) arrayList.get(i10);
            int i11 = i10 * 2;
            long[] jArr = (long[]) this.f56857c;
            jArr[i11] = cVar.f12733b;
            jArr[i11 + 1] = cVar.f12734c;
        }
        long[] jArr2 = (long[]) this.f56857c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f56858d = copyOf;
        Arrays.sort(copyOf);
    }

    public C5066c(Qj.g argumentRange, Method[] methodArr, Method method) {
        this.f56855a = 18;
        Intrinsics.d(argumentRange, "argumentRange");
        this.f56856b = argumentRange;
        this.f56857c = methodArr;
        this.f56858d = method;
    }

    public C5066c(List list) {
        this.f56855a = 14;
        this.f56856b = list;
        this.f56857c = new F[list.size()];
        C0210c c0210c = new C0210c(new Ch.d(24, this));
        this.f56858d = c0210c;
        c0210c.e(3);
    }

    public C5066c(String str) {
        this.f56855a = 13;
        C5387m c5387m = new C5387m();
        c5387m.f58926l = E.p("video/mp2t");
        c5387m.m = E.p(str);
        this.f56856b = new androidx.media3.common.b(c5387m);
    }

    public C5066c(Intent intent) {
        this.f56855a = 16;
        Uri data = intent.getData();
        String action = intent.getAction();
        String type = intent.getType();
        this.f56856b = data;
        this.f56857c = action;
        this.f56858d = type;
    }

    public C5066c(String str, Function0 createConfiguration, Function1 function1) {
        Rj.y yVar;
        this.f56855a = 0;
        Intrinsics.d(createConfiguration, "createConfiguration");
        this.f56856b = createConfiguration;
        this.f56857c = function1;
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        InterfaceC0848d b7 = xVar.b(C5067d.class);
        try {
            Rj.B b8 = Rj.B.f14555c;
            InterfaceC0848d b10 = xVar.b(C5066c.class);
            C c2 = C.f14558a;
            z n = xVar.n(b10);
            xVar.l(n, Collections.singletonList(kotlin.jvm.internal.w.a(Object.class)));
            yVar = kotlin.jvm.internal.w.b(C5067d.class, AbstractC2083t.A(xVar.m(n, Collections.EMPTY_LIST, false)));
        } catch (Throwable unused) {
            yVar = null;
        }
        this.f56858d = new Mi.a(str, new Qi.a(b7, yVar));
    }

    public C5066c(InterfaceC1189h classifierDescriptor, List arguments, C5066c c5066c) {
        this.f56855a = 21;
        Intrinsics.d(classifierDescriptor, "classifierDescriptor");
        Intrinsics.d(arguments, "arguments");
        this.f56856b = classifierDescriptor;
        this.f56857c = arguments;
        this.f56858d = c5066c;
    }

    public C5066c(Zd.d dVar, C2914i0 c2914i0) {
        this.f56855a = 20;
        this.f56858d = dVar;
        this.f56857c = c2914i0;
        ge.b bVar = new ge.b(this, new t(1, this));
        this.f56856b = bVar;
        bVar.setKeepAliveTime(3L, TimeUnit.SECONDS);
    }

    public C5066c(Function1 function1, Function1 function12, C4557b c4557b) {
        this.f56855a = 6;
        this.f56857c = function1;
        this.f56856b = function12;
        this.f56858d = c4557b;
    }

    public C5066c(C0104a c0104a, ArrayList arrayList, F6.f fVar) {
        this.f56855a = 8;
        Y6.g.c(fVar, "Argument must not be null");
        this.f56857c = fVar;
        Y6.g.c(arrayList, "Argument must not be null");
        this.f56858d = arrayList;
        this.f56856b = new com.bumptech.glide.load.data.h(c0104a, fVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5066c(int i10) {
        this(new long[10], new long[10], new long[10], 28);
        this.f56855a = i10;
        switch (i10) {
            case 15:
                this.f56856b = new u(6, (byte) 0);
                this.f56857c = new u(6, (byte) 0);
                this.f56858d = new u(6, (byte) 0);
                break;
            case 19:
                this.f56857c = new ArrayDeque();
                this.f56858d = null;
                this.f56856b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
            case 23:
                this.f56856b = null;
                this.f56857c = null;
                this.f56858d = null;
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                this.f56856b = new C2124b("", 0L, null);
                this.f56857c = new C2124b("", 0L, null);
                this.f56858d = new ArrayList();
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                break;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                break;
            default:
                String uuid = UUID.randomUUID().toString();
                Intrinsics.c(uuid, "randomUUID().toString()");
                C1022m c1022m = C1022m.f17163d;
                this.f56856b = C5200d.f(uuid);
                this.f56857c = Gl.y.f5998e;
                this.f56858d = new ArrayList();
                break;
        }
    }

    public C5066c(Fi.N n) {
        this.f56855a = 7;
        this.f56856b = n;
        this.f56857c = new ReentrantLock();
        this.f56858d = new WeakHashMap();
    }

    public C5066c(o oVar, U6.g gVar, s sVar) {
        this.f56855a = 4;
        this.f56858d = oVar;
        this.f56857c = gVar;
        this.f56856b = sVar;
    }
}
