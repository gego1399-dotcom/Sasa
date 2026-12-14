package Ae;

import A.AbstractC0032a;
import A2.k;
import Bd.o;
import C2.AbstractC0209b;
import C2.AbstractC0226t;
import C2.C0216i;
import C2.M;
import C2.P;
import C2.x;
import C2.y;
import D4.AbstractC0257e;
import E6.v;
import Em.C0311p;
import Em.InterfaceC0303h;
import Em.InterfaceC0304i;
import Em.X;
import Em.e0;
import Gl.I;
import Gl.InterfaceC0408e;
import Hh.D;
import Hh.K;
import I2.AbstractC0483a;
import I2.C0485c;
import I4.h;
import Jm.e;
import K2.C0537b;
import K2.C0541f;
import K2.N;
import K2.Q;
import K2.S;
import Km.l;
import O4.C0640g;
import P4.C0686e;
import P4.C0692k;
import R3.B;
import R3.F;
import Re.j;
import Rh.C;
import Rh.C0838d;
import Rh.C0841g;
import Rh.m;
import Rh.q;
import Rh.t;
import S2.g;
import Sh.u;
import W4.i;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.SoundPool;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.PowerManager;
import android.os.RemoteException;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.adjust.sdk.Constants;
import com.checkout.components.wallet.BuildConfig;
import com.google.android.gms.cloudmessaging.zzd;
import com.google.firebase.FirebaseApp;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.flutter.map.constants.Param;
import e3.C3178e;
import g0.AbstractC3328c;
import i3.C3673i;
import i3.C3675k;
import io.flutter.plugin.common.MethodChannel;
import j3.C3913b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import k3.p;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z2.C5379e;
import z2.C5386l;
import z2.E;

/* loaded from: classes.dex */
public final class d implements InterfaceC0303h, InterfaceC0408e, h, D, B {

    /* renamed from: c, reason: collision with root package name */
    public static d f802c;

    /* renamed from: a, reason: collision with root package name */
    public Object f803a;

    /* renamed from: b, reason: collision with root package name */
    public Object f804b;

    public /* synthetic */ d(Object obj, Object obj2) {
        this.f803a = obj;
        this.f804b = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0081 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int f(Ae.d r11, org.json.JSONArray r12) {
        /*
            r11 = 0
            r0 = r11
            r1 = r0
            r2 = r1
        L4:
            int r3 = r12.length()
            r4 = 2
            r5 = 1
            if (r0 >= r3) goto L68
            java.lang.String r3 = r12.getString(r0)
            r6 = 4
            int[] r6 = g0.AbstractC3328c.e(r6)
            int r7 = r6.length
            r8 = r11
        L17:
            if (r8 >= r7) goto L5c
            r9 = r6[r8]
            r10 = 1
            if (r9 == r10) goto L32
            r10 = 2
            if (r9 == r10) goto L2f
            r10 = 3
            if (r9 == r10) goto L2c
            r10 = 4
            if (r9 != r10) goto L2a
            java.lang.String r10 = "DeviceOrientation.landscapeRight"
            goto L34
        L2a:
            r11 = 0
            throw r11
        L2c:
            java.lang.String r10 = "DeviceOrientation.landscapeLeft"
            goto L34
        L2f:
            java.lang.String r10 = "DeviceOrientation.portraitDown"
            goto L34
        L32:
            java.lang.String r10 = "DeviceOrientation.portraitUp"
        L34:
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L59
            int r3 = g0.AbstractC3328c.d(r9)
            if (r3 == 0) goto L51
            if (r3 == r5) goto L4e
            if (r3 == r4) goto L4b
            r4 = 3
            if (r3 == r4) goto L48
            goto L53
        L48:
            r1 = r1 | 8
            goto L53
        L4b:
            r1 = r1 | 2
            goto L53
        L4e:
            r1 = r1 | 4
            goto L53
        L51:
            r1 = r1 | 1
        L53:
            if (r2 != 0) goto L56
            r2 = r1
        L56:
            int r0 = r0 + 1
            goto L4
        L59:
            int r8 = r8 + 1
            goto L17
        L5c:
            java.lang.NoSuchFieldException r11 = new java.lang.NoSuchFieldException
            java.lang.String r12 = "No such DeviceOrientation: "
            java.lang.String r12 = Rh.C.p(r12, r3)
            r11.<init>(r12)
            throw r11
        L68:
            if (r1 == 0) goto L86
            r12 = 8
            switch(r1) {
                case 2: goto L85;
                case 3: goto L7a;
                case 4: goto L83;
                case 5: goto L77;
                case 6: goto L7a;
                case 7: goto L7a;
                case 8: goto L82;
                case 9: goto L7a;
                case 10: goto L74;
                case 11: goto L73;
                case 12: goto L7a;
                case 13: goto L7a;
                case 14: goto L7a;
                case 15: goto L70;
                default: goto L6f;
            }
        L6f:
            goto L81
        L70:
            r11 = 13
            return r11
        L73:
            return r4
        L74:
            r11 = 11
            return r11
        L77:
            r11 = 12
            return r11
        L7a:
            if (r2 == r4) goto L85
            r11 = 4
            if (r2 == r11) goto L83
            if (r2 == r12) goto L82
        L81:
            return r5
        L82:
            return r12
        L83:
            r11 = 9
        L85:
            return r11
        L86:
            r11 = -1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Ae.d.f(Ae.d, org.json.JSONArray):int");
    }

    public static void g(d dVar, boolean z5, boolean z6) {
        synchronized (dVar) {
            boolean z10 = false;
            if (z5) {
                if (((PowerManager.WakeLock) dVar.f804b) == null) {
                    if (((Context) dVar.f803a).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                        AbstractC0209b.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                        return;
                    }
                    PowerManager powerManager = (PowerManager) ((Context) dVar.f803a).getSystemService("power");
                    if (powerManager == null) {
                        AbstractC0209b.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                        return;
                    } else {
                        PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                        dVar.f804b = newWakeLock;
                        newWakeLock.setReferenceCounted(false);
                    }
                }
            }
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) dVar.f804b;
            if (wakeLock == null) {
                return;
            }
            if (z5 && z6) {
                z10 = true;
            }
            if (z10) {
                wakeLock.acquire();
            } else {
                wakeLock.release();
            }
        }
    }

    public static void h(d dVar, C0485c c0485c) {
        dVar.getClass();
        for (Map.Entry entry : new HashMap((HashMap) dVar.f803a).entrySet()) {
            A.B.u(entry.getKey());
            List list = (List) entry.getValue();
            if (!p(c0485c, list).equals(p((C0485c) dVar.f804b, list))) {
                throw null;
            }
        }
        dVar.f804b = c0485c;
    }

    public static ArrayList j(d dVar, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String string = jSONArray.getString(i10);
            for (m mVar : m.values()) {
                if (mVar.f14510a.equals(string)) {
                    int ordinal = mVar.ordinal();
                    if (ordinal == 0) {
                        arrayList.add(m.TOP_OVERLAYS);
                    } else if (ordinal == 1) {
                        arrayList.add(m.BOTTOM_OVERLAYS);
                    }
                }
            }
            throw new NoSuchFieldException(C.p("No such SystemUiOverlay: ", string));
        }
        return arrayList;
    }

    public static Id.a k(d dVar, JSONObject jSONObject) {
        return new Id.a(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? j.c(jSONObject.getString("statusBarIconBrightness")) : 0, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, jSONObject.isNull("systemNavigationBarIconBrightness") ? 0 : j.c(jSONObject.getString("systemNavigationBarIconBrightness")), !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    public static C0485c p(C0485c c0485c, List list) {
        c0485c.getClass();
        Map map = c0485c.f7172a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new C0485c(hashMap);
    }

    public C0692k A(i iVar) {
        C0692k f6;
        synchronized (this.f804b) {
            f6 = ((C0640g) this.f803a).f(iVar);
        }
        return f6;
    }

    @Override // R3.B
    public void a(y yVar) {
        R3.D d7 = (R3.D) this.f804b;
        SparseArray sparseArray = d7.f13455h;
        x xVar = (x) this.f803a;
        if (yVar.z() == 0 && (yVar.z() & 128) != 0) {
            yVar.N(6);
            int a2 = yVar.a() / 4;
            for (int i10 = 0; i10 < a2; i10++) {
                yVar.k(0, 4, (byte[]) xVar.f2391b);
                xVar.q(0);
                int i11 = xVar.i(16);
                xVar.t(3);
                if (i11 == 0) {
                    xVar.t(13);
                } else {
                    int i12 = xVar.i(13);
                    if (sparseArray.get(i12) == null) {
                        sparseArray.put(i12, new R3.C(new C0216i(d7, i12)));
                        d7.n++;
                    }
                }
            }
            if (d7.f13448a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override // R3.B
    public void b(M m, p pVar, F f6) {
    }

    @Override // Em.InterfaceC0303h
    public Type c() {
        return (Type) this.f803a;
    }

    @Override // Hh.D
    public void d(KeyEvent keyEvent, Dc.c cVar) {
        int action = keyEvent.getAction();
        if (action != 0 && action != 1) {
            cVar.h(false);
            return;
        }
        Character a2 = ((Hh.C) this.f804b).a(keyEvent.getUnicodeChar());
        boolean z5 = action != 0;
        C0838d c0838d = (C0838d) this.f803a;
        Ch.d dVar = new Ch.d(6, cVar);
        X x10 = c0838d.f14494a;
        HashMap hashMap = new HashMap();
        hashMap.put("type", z5 ? "keyup" : "keydown");
        hashMap.put("keymap", BuildConfig.PLATFORM_TYPE);
        hashMap.put("flags", Integer.valueOf(keyEvent.getFlags()));
        hashMap.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        hashMap.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        hashMap.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        hashMap.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        hashMap.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        hashMap.put("character", a2.toString());
        hashMap.put("source", Integer.valueOf(keyEvent.getSource()));
        hashMap.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        hashMap.put(Param.REPEAT_COUNT, Integer.valueOf(keyEvent.getRepeatCount()));
        x10.p(hashMap, new Ch.d(25, dVar));
    }

    @Override // Em.InterfaceC0303h
    public Object e(Em.C c2) {
        Executor executor = (Executor) this.f804b;
        return executor == null ? c2 : new C0311p(executor, c2);
    }

    @Override // Gl.InterfaceC0408e
    public void i(Kl.j jVar, IOException iOException) {
        try {
            ((InterfaceC0304i) this.f803a).T((Em.C) this.f804b, iOException);
        } catch (Throwable th2) {
            e0.q(th2);
            th2.printStackTrace();
        }
    }

    @Override // Gl.InterfaceC0408e
    public void l(Kl.j jVar, I i10) {
        InterfaceC0304i interfaceC0304i = (InterfaceC0304i) this.f803a;
        Em.C c2 = (Em.C) this.f804b;
        try {
            try {
                interfaceC0304i.N(c2, c2.c(i10));
            } catch (Throwable th2) {
                e0.q(th2);
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            e0.q(th3);
            try {
                interfaceC0304i.T(c2, th3);
            } catch (Throwable th4) {
                e0.q(th4);
                th4.printStackTrace();
            }
        }
    }

    public boolean m(int i10) {
        return ((C5386l) this.f803a).f58900a.get(i10);
    }

    public boolean n(i iVar) {
        boolean containsKey;
        synchronized (this.f804b) {
            containsKey = ((C0640g) this.f803a).f11127a.containsKey(iVar);
        }
        return containsKey;
    }

    public void o() {
        String str = (String) this.f803a;
        try {
            Ud.c cVar = (Ud.c) this.f804b;
            cVar.getClass();
            new File((File) cVar.f16225d, str).createNewFile();
        } catch (IOException e10) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e10);
        }
    }

    public AbstractC0483a[] q(Handler handler, I2.C c2, I2.C c4, I2.C c10, I2.C c11) {
        ArrayList arrayList = new ArrayList();
        Context context = (Context) this.f803a;
        C3673i c3673i = new C3673i(context);
        Eg.b bVar = (Eg.b) this.f804b;
        c3673i.f46718c = bVar;
        c3673i.f46719d = 5000L;
        c3673i.f46720e = handler;
        c3673i.f46721f = c2;
        c3673i.f46722g = 50;
        P4.y.x(!c3673i.f46717b);
        Handler handler2 = c3673i.f46720e;
        P4.y.x((handler2 == null && c3673i.f46721f == null) || !(handler2 == null || c3673i.f46721f == null));
        c3673i.f46717b = true;
        arrayList.add(new C3675k(c3673i));
        Ih.d dVar = new Ih.d(context);
        P4.y.x(!dVar.f8108a);
        dVar.f8108a = true;
        if (((o) dVar.f8111d) == null) {
            dVar.f8111d = new o(new A2.p[0]);
        }
        if (((K2.I) dVar.f8113f) == null) {
            if (((d) dVar.f8114g) == null) {
                dVar.f8114g = new d(context, 15);
            }
            if (((v) dVar.f8112e) == null) {
                dVar.f8112e = N.c0;
            }
            X x10 = new X(context);
            C0537b c0537b = context != null ? null : (C0537b) dVar.f8110c;
            Context context2 = (Context) x10.f4418b;
            if (context2 == null) {
                x10.f4421e = c0537b;
            }
            d dVar2 = (d) dVar.f8114g;
            x10.f4419c = dVar2;
            x10.f4420d = (v) dVar.f8112e;
            if (dVar2 == null) {
                x10.f4419c = new d(context2, 15);
            }
            dVar.f8113f = new K2.I(x10);
        } else {
            P4.y.x(((d) dVar.f8114g) == null);
            P4.y.x(((v) dVar.f8112e) == null);
        }
        arrayList.add(new S((Context) this.f803a, bVar, handler, c4, new Q(dVar)));
        arrayList.add(new C3178e(c10, handler.getLooper()));
        Looper looper = handler.getLooper();
        arrayList.add(new U2.b(c11, looper));
        arrayList.add(new U2.b(c11, looper));
        arrayList.add(new C3913b());
        arrayList.add(new g(new Eg.b(context, 1)));
        return (AbstractC0483a[]) arrayList.toArray(new AbstractC0483a[0]);
    }

    public void r(Jm.a aVar) {
        AudioAttributes a2 = aVar.a();
        HashMap hashMap = (HashMap) this.f804b;
        if (hashMap.containsKey(a2)) {
            return;
        }
        SoundPool build = new SoundPool.Builder().setAudioAttributes(a2).setMaxStreams(32).build();
        ((e) this.f803a).b("Create SoundPool with " + a2);
        Intrinsics.checkNotNull(build);
        final l lVar = new l(build);
        lVar.b().setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: Km.h
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public final void onLoadComplete(SoundPool soundPool, int i10, int i11) {
                Ae.d dVar = Ae.d.this;
                l lVar2 = lVar;
                ((Jm.e) dVar.f803a).b("Loaded " + i10);
                k kVar = (k) lVar2.f9383b.get(Integer.valueOf(i10));
                Lm.d dVar2 = kVar != null ? kVar.f9381h : null;
                if (dVar2 != null) {
                    A.c(lVar2.f9383b).remove(kVar.f9377d);
                    synchronized (lVar2.f9384c) {
                        try {
                            List<k> list = (List) lVar2.f9384c.get(dVar2);
                            if (list == null) {
                                list = CollectionsKt.emptyList();
                            }
                            for (k kVar2 : list) {
                                kVar2.f9374a.g("Marking " + kVar2 + " as loaded");
                                kVar2.f9374a.m(true);
                                m mVar = kVar2.f9374a;
                                if (mVar.n) {
                                    mVar.g("Delayed start of " + kVar2);
                                    kVar2.start();
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        });
        hashMap.put(a2, lVar);
    }

    public C0541f s(androidx.media3.common.b bVar, C5379e c5379e) {
        boolean booleanValue;
        bVar.getClass();
        int i10 = bVar.f21787G;
        c5379e.getClass();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 29 || i10 == -1) {
            return C0541f.f8987d;
        }
        Context context = (Context) this.f803a;
        Boolean bool = (Boolean) this.f804b;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = k.t(context).getParameters("offloadVariableRateSupported");
                this.f804b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.f804b = Boolean.FALSE;
            }
            booleanValue = ((Boolean) this.f804b).booleanValue();
        }
        String str = bVar.n;
        str.getClass();
        int d7 = E.d(str, bVar.f21807k);
        if (d7 == 0 || i11 < P.t(d7)) {
            return C0541f.f8987d;
        }
        int u = P.u(bVar.f21786F);
        if (u == 0) {
            return C0541f.f8987d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i10).setChannelMask(u).setEncoding(d7).build();
            return i11 >= 31 ? AbstractC0226t.e(build, c5379e.a(), booleanValue) : AbstractC0257e.g(build, c5379e.a(), booleanValue);
        } catch (IllegalArgumentException unused) {
            return C0541f.f8987d;
        }
    }

    public File t() {
        if (((File) this.f803a) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f803a) == null) {
                        String str = "PersistedInstallation." + ((FirebaseApp) this.f804b).getPersistenceKey() + ".json";
                        FirebaseApp firebaseApp = (FirebaseApp) this.f804b;
                        firebaseApp.a();
                        File file = new File(firebaseApp.f32990a.getNoBackupFilesDir(), str);
                        this.f803a = file;
                        if (file.exists()) {
                            return (File) this.f803a;
                        }
                        FirebaseApp firebaseApp2 = (FirebaseApp) this.f804b;
                        firebaseApp2.a();
                        File file2 = new File(firebaseApp2.f32990a.getFilesDir(), str);
                        if (file2.exists() && !file2.renameTo((File) this.f803a)) {
                            Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                            return file2;
                        }
                    }
                } finally {
                }
            }
        }
        return (File) this.f803a;
    }

    public synchronized Map u() {
        try {
            if (((Map) this.f804b) == null) {
                this.f804b = Collections.unmodifiableMap(new HashMap((HashMap) this.f803a));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Map) this.f804b;
    }

    public void v(b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", bVar.f792a);
            jSONObject.put("Status", AbstractC3328c.d(bVar.f793b));
            jSONObject.put("AuthToken", bVar.f794c);
            jSONObject.put("RefreshToken", bVar.f795d);
            jSONObject.put("TokenCreationEpochInSecs", bVar.f797f);
            jSONObject.put("ExpiresInSecs", bVar.f796e);
            jSONObject.put("FisError", bVar.f798g);
            FirebaseApp firebaseApp = (FirebaseApp) this.f804b;
            firebaseApp.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", firebaseApp.f32990a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes(Constants.ENCODING));
            fileOutputStream.close();
            if (createTempFile.renameTo(t())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public MotionEvent w(K k10) {
        long j10;
        long j11;
        long j12;
        long j13;
        LongSparseArray longSparseArray = (LongSparseArray) this.f803a;
        PriorityQueue priorityQueue = (PriorityQueue) this.f804b;
        while (!priorityQueue.isEmpty()) {
            long longValue = ((Long) priorityQueue.peek()).longValue();
            j13 = k10.f6538a;
            if (longValue >= j13) {
                break;
            }
            longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty()) {
            long longValue2 = ((Long) priorityQueue.peek()).longValue();
            j12 = k10.f6538a;
            if (longValue2 == j12) {
                priorityQueue.poll();
            }
        }
        j10 = k10.f6538a;
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j10);
        j11 = k10.f6538a;
        longSparseArray.remove(j11);
        return motionEvent;
    }

    public b x() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(t());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, 16384);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i10 = b.f791h;
        byte b7 = (byte) (((byte) (0 | 2)) | 1);
        int i11 = AbstractC0032a._values()[optInt];
        if (i11 == 0) {
            throw new NullPointerException("Null registrationStatus");
        }
        byte b8 = (byte) (((byte) (b7 | 2)) | 1);
        if (b8 == 3 && i11 != 0) {
            return new b(optString, i11, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 0) {
            sb2.append(" registrationStatus");
        }
        if ((b8 & 1) == 0) {
            sb2.append(" expiresInSecs");
        }
        if ((b8 & 2) == 0) {
            sb2.append(" tokenCreationEpochInSecs");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public C0692k y(i id2) {
        C0692k d7;
        Intrinsics.d(id2, "id");
        synchronized (this.f804b) {
            d7 = ((C0640g) this.f803a).d(id2);
        }
        return d7;
    }

    public void z(C0692k workSpecId, int i10) {
        Intrinsics.d(workSpecId, "workSpecId");
        Y4.a aVar = (Y4.a) this.f804b;
        X4.l lVar = new X4.l((C0686e) this.f803a, workSpecId, false, i10);
        aVar.getClass();
        ((Y4.b) aVar).f18632a.execute(lVar);
    }

    public d(IBinder iBinder) {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f803a = new Messenger(iBinder);
            this.f804b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f804b = new zzd(iBinder);
            this.f803a = null;
        }
    }

    public d(C0686e processor, Y4.a workTaskExecutor) {
        Intrinsics.d(processor, "processor");
        Intrinsics.d(workTaskExecutor, "workTaskExecutor");
        this.f803a = processor;
        this.f804b = workTaskExecutor;
    }

    public d(Jh.b bVar, int i10) {
        switch (i10) {
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                Rh.k kVar = new Rh.k(this);
                MethodChannel methodChannel = new MethodChannel(bVar, "flutter/platform", Sh.m.f15102a, null);
                this.f803a = methodChannel;
                methodChannel.b(kVar);
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                t tVar = new t(this);
                MethodChannel methodChannel2 = new MethodChannel(bVar, "flutter/platform_views_2", u.f15103b, null);
                this.f803a = methodChannel2;
                methodChannel2.b(tVar);
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                q qVar = new q(this);
                MethodChannel methodChannel3 = new MethodChannel(bVar, "flutter/platform_views", u.f15103b, null);
                this.f803a = methodChannel3;
                methodChannel3.b(qVar);
                break;
            default:
                C0841g c0841g = new C0841g(this);
                MethodChannel methodChannel4 = new MethodChannel(bVar, "flutter/localization", Sh.m.f15102a, null);
                this.f803a = methodChannel4;
                methodChannel4.b(c0841g);
                break;
        }
    }

    public d(int i10) {
        switch (i10) {
            case 6:
                this.f803a = new ReentrantLock();
                this.f804b = new LinkedHashMap();
                break;
            case 10:
                this.f803a = new LongSparseArray();
                this.f804b = new PriorityQueue();
                break;
            case 12:
                this.f803a = new HashMap();
                this.f804b = C0485c.f7171b;
                break;
            case 21:
                this.f803a = new AtomicInteger();
                this.f804b = new AtomicInteger();
                break;
            default:
                this.f803a = new HashMap();
                break;
        }
    }

    public d(d dVar) {
        Context context = (Context) dVar.f803a;
        int d7 = Od.g.d(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (d7 != 0) {
            this.f803a = "Unity";
            this.f804b = context.getResources().getString(d7);
            Log.isLoggable("FirebaseCrashlytics", 2);
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream open = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (open != null) {
                    open.close();
                }
                this.f803a = "Flutter";
                this.f804b = null;
                Log.isLoggable("FirebaseCrashlytics", 2);
                return;
            } catch (IOException unused) {
            }
        }
        this.f803a = null;
        this.f804b = null;
    }

    public d(Context context, int i10) {
        switch (i10) {
            case 11:
                this.f803a = context;
                this.f804b = new Eg.b(context, (short) 0);
                break;
            case 15:
                this.f803a = context == null ? null : context.getApplicationContext();
                break;
            case 18:
                this.f803a = context;
                this.f804b = null;
                break;
            default:
                this.f803a = context;
                break;
        }
    }
}
