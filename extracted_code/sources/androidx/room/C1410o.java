package androidx.room;

import B.C0133e0;
import G0.C0398g;
import Rd.A0;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.location.LocationRequest;
import com.google.android.material.button.MaterialButton;
import com.google.android.recaptcha.internal.I7;
import com.google.firebase.messaging.C2637g;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.CameraPosition;
import com.oppwa.mobile.connect.BuildConfig;
import dc.AbstractC2931r0;
import dc.AbstractC2939v0;
import dc.AbstractC2947z0;
import dc.B0;
import dc.C0;
import dc.C2893L;
import dc.C2894M;
import dc.C2906e0;
import dc.C2910g0;
import dc.C2941w0;
import dc.C2943x0;
import dc.D0;
import dc.E0;
import dc.F0;
import dc.G0;
import dc.H0;
import dc.I0;
import dc.J0;
import dc.K0;
import dc.L0;
import dc.M0;
import dc.N0;
import dc.O0;
import dc.P0;
import dc.Q0;
import dc.R0;
import dc.S0;
import dc.f1;
import dc.g1;
import dc.h1;
import dc.j1;
import dc.l1;
import dc.m1;
import dc.n1;
import dc.o1;
import dc.p1;
import dc.q1;
import dc.r1;
import dc.s1;
import fl.EnumC3320a;
import gl.C3438Z;
import io.sentry.SentryBaseEvent;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.mp4parser.boxes.microsoft.XtraBox;

/* renamed from: androidx.room.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1410o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f22487a;

    /* renamed from: b, reason: collision with root package name */
    public int f22488b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f22489c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f22490d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f22491e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f22492f;

    /* renamed from: g, reason: collision with root package name */
    public Object f22493g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f22494h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f22495i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f22496j;

    /* renamed from: k, reason: collision with root package name */
    public Object f22497k;

    /* JADX WARN: Multi-variable type inference failed */
    public C1410o(Context context, String str, C2637g c2637g, C0398g c0398g, sc.n nVar, sc.h hVar) {
        I7 i72 = new I7((I7) null);
        this.f22492f = i72;
        q1 q1Var = new q1(new HashMap(50));
        this.f22493g = q1Var;
        q1 q1Var2 = new q1(new HashMap(10));
        this.f22494h = q1Var2;
        this.f22495i = new HashSet();
        C2906e0 c2906e0 = new C2906e0(this, 0);
        Preconditions.checkNotNull(c2637g, "Internal Error: Container resource cannot be null");
        Preconditions.checkNotNull(c0398g, "Internal Error: Runtime resource cannot be null");
        Preconditions.checkNotEmpty(str, "Internal Error: ContainerId cannot be empty");
        Preconditions.checkNotNull(nVar);
        Preconditions.checkNotNull(hVar);
        this.f22487a = context;
        this.f22489c = c2637g;
        this.f22490d = nVar;
        this.f22491e = hVar;
        i72.O("1", new n1(new B0(1)));
        i72.O("12", new n1(new D0(20)));
        i72.O("18", new n1(new D0(21)));
        i72.O("19", new n1(new D0(22)));
        i72.O("20", new n1(new D0(23)));
        i72.O("21", new n1(new D0(24)));
        i72.O("23", new n1(new D0(25)));
        i72.O("24", new n1(new D0(26)));
        i72.O("27", new n1(new D0(27)));
        i72.O("28", new n1(new D0(28)));
        i72.O("29", new n1(new D0(29)));
        i72.O("30", new n1(new B0(2)));
        int i10 = 0;
        i72.O("32", new n1(new C0(i10)));
        i72.O("33", new n1(new C0(i10)));
        int i11 = 1;
        i72.O("34", new n1(new C0(i11)));
        i72.O("35", new n1(new C0(i11)));
        i72.O("39", new n1(new B0(3)));
        i72.O("40", new n1(new C0(2)));
        i72.O("0", new n1(new C0(15)));
        i72.O("10", new n1(new C0(16)));
        i72.O("25", new n1(new C0(17)));
        i72.O("26", new n1(new C0(18)));
        i72.O("37", new n1(new C0(19)));
        i72.O("2", new n1(new C0(3)));
        int i12 = 4;
        i72.O("3", new n1(new C0(i12)));
        i72.O("4", new n1(new B0(i12)));
        int i13 = 5;
        i72.O("5", new n1(new C0(i13)));
        i72.O("6", new n1(new B0(i13)));
        i72.O("7", new n1(new C0(6)));
        i72.O("8", new n1(new C0(7)));
        i72.O("9", new n1(new C0(5)));
        i72.O("13", new n1(new C0(8)));
        i72.O("47", new n1(new C0(9)));
        i72.O("15", new n1(new B0(6)));
        B0 b0 = new B0(7);
        B0.f41893b = this;
        i72.O("48", new n1(b0));
        C0 c0 = new C0(10);
        i72.O("16", new n1(c0));
        i72.O("17", new n1(c0));
        i72.O("22", new n1(new C0(11)));
        i72.O("45", new n1(new B0(8)));
        i72.O("46", new n1(new B0(9)));
        i72.O("36", new n1(new C0(12)));
        i72.O("43", new n1(new C0(13)));
        i72.O("38", new n1(new C0(14)));
        i72.O("44", new n1(new B0(10)));
        i72.O("41", new n1(new B0(11)));
        i72.O("42", new n1(new B0(12)));
        g(65, new E0(16));
        g(64, new E0(17));
        g(66, new E0(18));
        g(70, new P0(0));
        g(69, new P0(1));
        g(68, new P0(2));
        g(67, new P0(3));
        g(62, new E0(19));
        g(63, new E0(20));
        q1Var.b("advertiserId", new n1(new I0(context, 0)));
        q1Var.b("advertiserTrackingEnabled", new n1(new I0(context, 1)));
        q1Var.b("adwordsClickReferrer", new n1(new H0(context, c2906e0)));
        q1Var.b("applicationId", new n1(new J0(context, 0, false)));
        J0 j02 = new J0(1);
        j02.f41947b = context;
        q1Var.b("applicationName", new n1(j02));
        q1Var.b("applicationVersion", new n1(new J0(context, 2)));
        q1Var.b("applicationVersionName", new n1(new J0(context, 3)));
        q1Var.b("arbitraryPixieMacro", new n1(new G0(1, i72)));
        q1Var.b("carrier", new n1(new J0(context, 4)));
        q1Var.b("constant", new n1(new C0(12)));
        q1Var.b("containerId", new n1(new K0(new s1(str))));
        q1Var.b("containerVersion", new n1(new K0(new s1((String) c2637g.f33120d))));
        q1Var.b("customMacro", new n1(new F0(0, new C2906e0(this, 2))));
        q1Var.b("deviceBrand", new n1(new L0(0)));
        q1Var.b("deviceId", new n1(new J0(context, 5, 0 == true ? 1 : 0)));
        q1Var.b("deviceModel", new n1(new L0(1)));
        q1Var.b("deviceName", new n1(new M0(0)));
        q1Var.b("encode", new n1(new E0(12)));
        q1Var.b("encrypt", new n1(new N0()));
        q1Var.b("event", new n1(new B0(13)));
        q1Var.b("eventParameters", new n1(new H0(c2906e0, 2)));
        q1Var.b("version", new n1(new B0(14)));
        q1Var.b("hashcode", new n1(new E0(13)));
        J0 j03 = new J0(6);
        j03.f41947b = (Context) Preconditions.checkNotNull(context);
        q1Var.b("installReferrer", new n1(j03));
        q1Var.b("join", new n1(new E0(14)));
        q1Var.b("language", new n1(new B0(15)));
        q1Var.b("locale", new n1(new B0(16)));
        q1Var.b("adWordsUniqueId", new n1(new J0(context, 7)));
        q1Var.b("osVersion", new n1(new B0(17)));
        q1Var.b(SentryBaseEvent.JsonKeys.PLATFORM, new n1(new B0(18)));
        q1Var.b("random", new n1(new O0()));
        q1Var.b("regexGroup", new n1(new E0(15)));
        M0 m02 = new M0(1);
        m02.f41968b = context;
        m02.f41969c = new DisplayMetrics();
        q1Var.b("resolution", new n1(m02));
        q1Var.b("runtimeVersion", new n1(new B0(19)));
        q1Var.b("sdkVersion", new n1(new B0(20)));
        K0 k02 = new K0();
        k02.f41952b = DefaultClock.getInstance();
        this.f22496j = k02;
        q1Var.b("currentTime", new n1(k02));
        q1Var.b("userProperty", new n1(new H0(c2906e0, 3)));
        q1Var.b("arbitraryPixel", new n1(new F0(1, C2893L.b(context))));
        q1Var.b("customTag", new n1(new F0(0, new C2906e0(this, 1))));
        q1Var.b("universalAnalytics", new n1(new S0(context, c2906e0)));
        q1Var.b("queueRequest", new n1(new Q0(C2893L.b(context))));
        q1Var.b("sendMeasurement", new n1(new R0(nVar, c2906e0)));
        q1Var.b("arbitraryPixieTag", new n1(new G0(0, i72)));
        q1Var.b("suppressPassthrough", new n1(new H0(c2906e0, 0)));
        q1Var2.b("decodeURI", new n1(new E0(6)));
        q1Var2.b("decodeURIComponent", new n1(new E0(7)));
        q1Var2.b("encodeURI", new n1(new E0(8)));
        q1Var2.b("encodeURIComponent", new n1(new E0(9)));
        q1Var2.b("log", new n1(new E0(11)));
        q1Var2.b("isArray", new n1(new E0(10)));
        Iterator it = c0398g.f5385b.iterator();
        while (it.hasNext()) {
            C2943x0 c2943x0 = (C2943x0) it.next();
            I7 i73 = (I7) this.f22492f;
            c2943x0.f42291a = i73;
            i73.O(c2943x0.f42292b, new n1(c2943x0));
        }
        q1 q1Var3 = new q1(new HashMap(1));
        q1Var3.b("mobile", (q1) this.f22493g);
        q1Var3.b("common", (q1) this.f22494h);
        ((I7) this.f22492f).O("gtmUtils", q1Var3);
        q1 q1Var4 = new q1(new HashMap(((q1) this.f22493g).f42138a));
        q1Var4.f42217b = true;
        q1 q1Var5 = new q1(new HashMap(((q1) this.f22494h).f42138a));
        q1Var5.f42217b = true;
        if (((I7) this.f22492f).C("main") && (((I7) this.f22492f).R("main") instanceof n1)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(q1Var3);
            AbstractC2931r0.g((I7) this.f22492f, new r1("main", arrayList));
        }
        ((q1) this.f22493g).b("base", q1Var4);
        ((q1) this.f22494h).b("base", q1Var5);
        q1Var3.f42217b = true;
        ((q1) this.f22493g).f42217b = true;
        ((q1) this.f22494h).f42217b = true;
    }

    public O9.j a(String[] resolvedTableNames) {
        Intrinsics.d(resolvedTableNames, "resolvedTableNames");
        return new O9.j(3, (C3438Z) this.f22494h, resolvedTableNames);
    }

    public void b() {
        C2893L.b(this.f22487a).getClass();
        C2910g0.d().a();
    }

    public void c(Intent serviceIntent) {
        Intrinsics.d(serviceIntent, "serviceIntent");
        if (((AtomicBoolean) this.f22492f).compareAndSet(true, false)) {
            this.f22487a.bindService(serviceIntent, (ServiceConnectionC1409n) this.f22497k, 1);
            C1406k c1406k = (C1406k) this.f22490d;
            Ve.a observer = (Ve.a) this.f22495i;
            Intrinsics.d(observer, "observer");
            LinkedHashMap linkedHashMap = c1406k.f22474d;
            d0 d0Var = c1406k.f22473c;
            Pair g8 = d0Var.g((String[]) observer.f17033b);
            String[] strArr = (String[]) g8.f50799a;
            int[] iArr = (int[]) g8.f50800b;
            C1416v c1416v = new C1416v(observer, iArr, strArr);
            ReentrantLock reentrantLock = c1406k.f22475e;
            reentrantLock.lock();
            try {
                C1416v c1416v2 = linkedHashMap.containsKey(observer) ? (C1416v) kotlin.collections.y.o(observer, linkedHashMap) : (C1416v) linkedHashMap.put(observer, c1416v);
                reentrantLock.unlock();
                if (c1416v2 == null) {
                    d0Var.f22461h.a(iArr);
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public void d() {
        if (((AtomicBoolean) this.f22492f).compareAndSet(false, true)) {
            C1406k c1406k = (C1406k) this.f22490d;
            Ve.a observer = (Ve.a) this.f22495i;
            Intrinsics.d(observer, "observer");
            ReentrantLock reentrantLock = c1406k.f22475e;
            reentrantLock.lock();
            try {
                C1416v c1416v = (C1416v) c1406k.f22474d.remove(observer);
                if (c1416v != null) {
                    d0 d0Var = c1406k.f22473c;
                    int[] tableIds = c1416v.f22516b;
                    d0Var.getClass();
                    Intrinsics.d(tableIds, "tableIds");
                    if (d0Var.f22461h.b(tableIds)) {
                        A0.Q(new C0133e0(c1406k, null, 14));
                    }
                }
                try {
                    InterfaceC1403h interfaceC1403h = (InterfaceC1403h) this.f22493g;
                    if (interfaceC1403h != null) {
                        interfaceC1403h.C0((BinderC1408m) this.f22496j, this.f22488b);
                    }
                } catch (RemoteException e10) {
                    Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
                }
                this.f22487a.unbindService((ServiceConnectionC1409n) this.f22497k);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public j1 e(f1 f1Var) {
        ((HashSet) this.f22495i).clear();
        try {
            j1 k10 = k(j(f1Var.f42093a));
            if (k10 instanceof l1) {
                return k10;
            }
            AbstractC2931r0.m(this.f22487a, "Predicate must return a boolean value");
            return new l1(Boolean.FALSE);
        } catch (IllegalStateException unused) {
            AbstractC2931r0.t("Error evaluating predicate.");
            return o1.f42196g;
        }
    }

    public j1 f(h1 h1Var) {
        int i10 = h1Var.f42122a;
        List list = h1Var.f42124c;
        Object obj = h1Var.f42123b;
        switch (i10) {
            case 1:
                try {
                    return new m1(Double.valueOf(Double.parseDouble((String) obj)));
                } catch (NumberFormatException unused) {
                    return new s1((String) obj);
                }
            case 2:
                List list2 = (List) obj;
                ArrayList arrayList = new ArrayList(list2.size());
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(f((h1) it.next()));
                }
                return new p1(arrayList);
            case 3:
                Map map = (Map) obj;
                HashMap hashMap = new HashMap(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    j1 f6 = f((h1) entry.getKey());
                    hashMap.put(AbstractC2931r0.D(f6), f((h1) entry.getValue()));
                }
                return new q1(hashMap);
            case 4:
                j1 i11 = i((String) obj);
                if (!(i11 instanceof s1) || list.isEmpty()) {
                    return i11;
                }
                String str = ((s1) i11).f42259b;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    int intValue = ((Integer) it2.next()).intValue();
                    if (intValue != 12) {
                        StringBuilder sb2 = new StringBuilder(39);
                        sb2.append("Unsupported Value Escaping: ");
                        sb2.append(intValue);
                        AbstractC2931r0.t(sb2.toString());
                    } else {
                        try {
                            str = URLEncoder.encode(str, Constants.ENCODING).replaceAll("\\+", "%20");
                        } catch (UnsupportedEncodingException e10) {
                            AbstractC2931r0.o("Escape URI: unsupported encoding", e10);
                        }
                    }
                }
                return new s1(str);
            case 5:
                return new s1((String) obj);
            case 6:
                return new m1(Double.valueOf(((Integer) obj).doubleValue()));
            case 7:
                StringBuilder sb3 = new StringBuilder();
                Iterator it3 = ((List) obj).iterator();
                while (it3.hasNext()) {
                    sb3.append(AbstractC2931r0.D(f((h1) it3.next())));
                }
                return new s1(sb3.toString());
            case 8:
                return new l1((Boolean) obj);
            default:
                int i12 = h1Var.f42122a;
                StringBuilder sb4 = new StringBuilder(52);
                sb4.append("Attempting to expand unknown Value type ");
                sb4.append(i12);
                sb4.append(".");
                throw new IllegalStateException(sb4.toString());
        }
    }

    public void g(int i10, AbstractC2947z0 abstractC2947z0) {
        String str;
        HashMap hashMap = AbstractC2939v0.f42281a;
        switch (i10) {
            case 1:
                str = "_aid";
                break;
            case 2:
                str = "_ate";
                break;
            case 3:
                str = "_ai";
                break;
            case 4:
                str = "_an";
                break;
            case 5:
                str = "_av";
                break;
            case 6:
                str = "_jsm";
                break;
            case 7:
                str = "_c";
                break;
            case 8:
                str = "_k";
                break;
            case 9:
                str = "_v";
                break;
            case 10:
                str = "_ctv";
                break;
            case 11:
                str = "_dbg";
                break;
            case 12:
                str = "_dn";
                break;
            case 13:
                str = "_dt";
                break;
            case 14:
                str = "_d";
                break;
            case 15:
                str = "_eam";
                break;
            case 16:
                str = "_et";
                break;
            case 17:
                str = "_eu";
                break;
            case 18:
                str = "_e";
                break;
            case 19:
                str = "_func";
                break;
            case 20:
                str = "_hid";
                break;
            case 21:
                str = "_j";
                break;
            case 22:
                str = "_l";
                break;
            case 23:
                str = "_mqp";
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                str = "_ov";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                str = "_p";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                str = "_r";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                str = "_f";
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                str = "_rs";
                break;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                str = "_rv";
                break;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                str = "_sv";
                break;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                str = "_smm";
                break;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                str = "_t";
                break;
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                str = "_u";
                break;
            case 34:
                str = "_awcr";
                break;
            case 35:
                str = "_did";
                break;
            case 36:
                str = "_enc";
                break;
            case 37:
                str = "_gtmv";
                break;
            case 38:
                str = "_hsh";
                break;
            case 39:
                str = "_ir";
                break;
            case 40:
                str = "_jn";
                break;
            case 41:
                str = "_awid";
                break;
            case 42:
                str = "_reg";
                break;
            case 43:
                str = "_dlw";
                break;
            case 44:
                str = "_ls";
                break;
            case 45:
                str = "_us";
                break;
            case 46:
                str = "_ee";
                break;
            case 47:
                str = "_ie";
                break;
            case 48:
                str = "_evi";
                break;
            case 49:
                str = "_euid";
                break;
            case 50:
                str = "_aud";
                break;
            case 51:
                str = "_sel";
                break;
            case 52:
                str = "_gacid";
                break;
            case 53:
                str = "_geo";
                break;
            case 54:
                str = "_uagt";
                break;
            case 55:
                str = "_gafp";
                break;
            case 56:
                str = "_xxd";
                break;
            case 57:
                str = "_uv";
                break;
            case 58:
                str = "_exs";
                break;
            case 59:
                str = "_prodset";
                break;
            case 60:
                str = "_gaoo_c";
                break;
            case 61:
                str = "_gaoo_s";
                break;
            case 62:
                str = "_re";
                break;
            case 63:
                str = "_sw";
                break;
            case 64:
                str = "_ew";
                break;
            case 65:
                str = "_cn";
                break;
            case 66:
                str = "_eq";
                break;
            case 67:
                str = "_lt";
                break;
            case 68:
                str = "_le";
                break;
            case 69:
                str = "_gt";
                break;
            case 70:
                str = "_ge";
                break;
            case 71:
                str = "_css";
                break;
            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                str = "_um";
                break;
            case 73:
                str = "_img";
                break;
            case 74:
                str = "_html";
                break;
            case 75:
                str = "_ga";
                break;
            case 76:
                str = "_awct";
                break;
            case 77:
                str = "_sp";
                break;
            case 78:
                str = "_flc";
                break;
            case 79:
                str = "_fls";
                break;
            case 80:
                str = "_bzi";
                break;
            case 81:
                str = "_qcm";
                break;
            case 82:
                str = "_ta";
                break;
            case 83:
                str = "_mpr";
                break;
            case 84:
                str = "_csm";
                break;
            case 85:
                str = "_tc";
                break;
            case 86:
                str = "_tdc";
                break;
            case 87:
                str = "_m6d";
                break;
            case 88:
                str = "_ua";
                break;
            case 89:
                str = "_mpm";
                break;
            case CameraPosition.TILT_90 /* 90 */:
                str = "_vdc";
                break;
            case 91:
                str = "_gan";
                break;
            case 92:
                str = "_ms";
                break;
            case 93:
                str = "_asp";
                break;
            case 94:
                str = "_cv";
                break;
            case 95:
                str = "_ts";
                break;
            case 96:
                str = "_cts";
                break;
            case 97:
                str = "_lcl";
                break;
            case 98:
                str = "_fsl";
                break;
            case 99:
                str = "_tl";
                break;
            case 100:
                str = "_cl";
                break;
            case 101:
                str = "_jel";
                break;
            case 102:
                str = "_hl";
                break;
            case 103:
                str = "_ea";
                break;
            case LocationRequest.PRIORITY_LOW_POWER /* 104 */:
                str = "_ec";
                break;
            case LocationRequest.PRIORITY_NO_POWER /* 105 */:
                str = "_em";
                break;
            case 106:
                str = "_esc";
                break;
            case 107:
                str = "_est";
                break;
            case 108:
                str = "_etx";
                break;
            case 109:
                str = "_ol";
                break;
            case 110:
                str = "_dr";
                break;
            case 111:
                str = "_uae";
                break;
            case 112:
                str = "_gag";
                break;
            case 113:
                str = "_adm";
                break;
            case 114:
                str = "_awut";
                break;
            case 115:
                str = "_pr";
                break;
            case 116:
                str = "_avn";
                break;
            case 117:
                str = "_exsu";
                break;
            default:
                throw null;
        }
        HashMap hashMap2 = AbstractC2939v0.f42281a;
        ((q1) this.f22493g).b(hashMap2.containsKey(str) ? ((C2941w0) hashMap2.get(str)).f42284a : null, new n1(abstractC2947z0));
    }

    public void h(C2894M c2894m) {
        Context context;
        int i10;
        int i11;
        o1 o1Var;
        I7 i72;
        j1 l1Var;
        j1 j1Var;
        I7 i73 = (I7) this.f22492f;
        String str = c2894m.f41961b;
        i73.O("gtm.globals.eventName", new s1(str));
        K0 k02 = (K0) this.f22496j;
        k02.getClass();
        k02.f41952b = (Clock) Preconditions.checkNotNull(c2894m);
        this.f22497k = c2894m;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap hashMap = new HashMap();
        Iterator it = ((List) ((C2637g) this.f22489c).f33118b).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            int i12 = 2;
            context = this.f22487a;
            if (!hasNext) {
                break;
            }
            g1 g1Var = (g1) it.next();
            List list = g1Var.f42111c;
            List list2 = g1Var.f42112d;
            if (list.isEmpty() && list2.isEmpty()) {
                AbstractC1704b.h(String.valueOf(g1Var).length() + 64, 2);
            } else {
                AbstractC1704b.h(String.valueOf(g1Var).length() + 19, 2);
                Iterator it2 = g1Var.f42110b.iterator();
                while (true) {
                    boolean hasNext2 = it2.hasNext();
                    i11 = i12;
                    o1Var = o1.f42196g;
                    if (!hasNext2) {
                        i72 = i73;
                        Iterator it3 = g1Var.f42109a.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                l1Var = new l1(Boolean.TRUE);
                                break;
                            }
                            f1 f1Var = (f1) it3.next();
                            j1 j1Var2 = (j1) hashMap.get(f1Var);
                            if (j1Var2 == null) {
                                j1Var2 = e(f1Var);
                                hashMap.put(f1Var, j1Var2);
                            }
                            if (j1Var2 == o1Var) {
                                break;
                            } else if (!((l1) j1Var2).f42160b.booleanValue()) {
                                l1Var = new l1(Boolean.FALSE);
                                break;
                            }
                        }
                    } else {
                        f1 f1Var2 = (f1) it2.next();
                        j1 j1Var3 = (j1) hashMap.get(f1Var2);
                        i72 = i73;
                        if (j1Var3 == null) {
                            j1Var = e(f1Var2);
                            hashMap.put(f1Var2, j1Var);
                        } else {
                            j1Var = j1Var3;
                        }
                        if (j1Var == o1Var) {
                            break;
                        }
                        if (((l1) j1Var).f42160b.booleanValue()) {
                            l1Var = new l1(Boolean.FALSE);
                            break;
                        } else {
                            i12 = i11;
                            i73 = i72;
                        }
                    }
                }
                l1Var = o1Var;
                if (l1Var == o1Var) {
                    String valueOf = String.valueOf(g1Var);
                    StringBuilder sb2 = new StringBuilder(valueOf.length() + 41);
                    sb2.append("Error encounted while evaluating trigger ");
                    sb2.append(valueOf);
                    AbstractC2931r0.v(context, sb2.toString());
                    if (!list2.isEmpty()) {
                        new StringBuilder(String.valueOf(list2).length() + 15);
                        AbstractC2931r0.c(i11);
                        hashSet2.addAll(list2);
                    }
                } else if (((l1) l1Var).f42160b.booleanValue()) {
                    new StringBuilder(String.valueOf(g1Var).length() + 19);
                    AbstractC2931r0.c(i11);
                    if (!list.isEmpty()) {
                        new StringBuilder(String.valueOf(list).length() + 34);
                        AbstractC2931r0.c(i11);
                        hashSet.addAll(list);
                    }
                    if (!list2.isEmpty()) {
                        new StringBuilder(String.valueOf(list2).length() + 24);
                        AbstractC2931r0.c(i11);
                        hashSet2.addAll(list2);
                    }
                }
                i73 = i72;
            }
        }
        I7 i74 = i73;
        int i13 = 2;
        hashSet.removeAll(hashSet2);
        Iterator it4 = hashSet.iterator();
        boolean z5 = false;
        while (it4.hasNext()) {
            f1 f1Var3 = (f1) it4.next();
            ((HashSet) this.f22495i).clear();
            AbstractC1704b.h(String.valueOf(f1Var3).length() + 21, i13);
            try {
                k(j(f1Var3.f42093a));
                h1 h1Var = (h1) f1Var3.f42093a.get("dispatch_on_fire");
                if (h1Var != null && h1Var.f42122a == 8 && ((Boolean) h1Var.f42123b).booleanValue()) {
                    z5 = true;
                    new StringBuilder(String.valueOf(f1Var3).length() + 36);
                    AbstractC2931r0.c(2);
                }
            } catch (IllegalStateException e10) {
                String valueOf2 = String.valueOf(f1Var3);
                AbstractC2931r0.p(AbstractC1704b.g("Error firing tag ", valueOf2.length() + 19, valueOf2, ": "), e10, context);
            }
            i13 = 2;
        }
        I7 i75 = i74;
        while (true) {
            Preconditions.checkState(i75.C("gtm.globals.eventName"));
            HashMap hashMap2 = (HashMap) i75.f31783b;
            if (hashMap2 != null && hashMap2.containsKey("gtm.globals.eventName")) {
                break;
            } else {
                i75 = (I7) i75.f31782a;
            }
        }
        ((HashMap) i75.f31783b).remove("gtm.globals.eventName");
        if (c2894m.f41965f) {
            AbstractC1704b.h(Rh.C.f(35, str), 2);
            try {
                ((sc.n) this.f22490d).k(c2894m.f41963d, c2894m.f41961b, c2894m.f41960a, c2894m.f41962c.getTime());
            } catch (RemoteException e11) {
                AbstractC2931r0.p("Error calling measurement proxy: ", e11, context);
            }
            i10 = 2;
        } else {
            i10 = 2;
            AbstractC1704b.h(Rh.C.f(63, str), 2);
        }
        if (z5) {
            AbstractC2931r0.c(i10);
            b();
        }
    }

    public j1 i(String str) {
        this.f22488b++;
        AbstractC1704b.h(Rh.C.f(String.valueOf(l()).length() + 31, str), 2);
        HashSet hashSet = (HashSet) this.f22495i;
        if (hashSet.contains(str)) {
            this.f22488b--;
            String obj = hashSet.toString();
            StringBuilder sb2 = new StringBuilder(Rh.C.f(Rh.C.f(77, str), obj));
            sb2.append("Macro cycle detected.  Current macro reference: ");
            sb2.append(str);
            sb2.append(". Previous macro references: ");
            sb2.append(obj);
            throw new IllegalStateException(sb2.toString());
        }
        hashSet.add(str);
        f1 f1Var = (f1) ((Map) ((C2637g) this.f22489c).f33119c).get(str);
        if (f1Var == null) {
            this.f22488b--;
            hashSet.remove(str);
            String l10 = l();
            throw new IllegalStateException(AbstractC1704b.g(l10, Rh.C.f(Rh.C.f(36, l10), str), "Attempting to resolve unknown macro ", str));
        }
        j1 k10 = k(j(f1Var.f42093a));
        AbstractC1704b.h(Rh.C.f(String.valueOf(l()).length() + 25, str), 2);
        this.f22488b--;
        hashSet.remove(str);
        return k10;
    }

    public HashMap j(Map map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            hashMap.put((String) entry.getKey(), f((h1) entry.getValue()));
        }
        return hashMap;
    }

    public j1 k(HashMap hashMap) {
        Map map;
        r1 r1Var;
        I7 i72 = (I7) this.f22492f;
        j1 j1Var = (j1) hashMap.get("function");
        boolean z5 = j1Var instanceof s1;
        o1 o1Var = o1.f42197h;
        Context context = this.f22487a;
        if (!z5) {
            AbstractC2931r0.m(context, "No function id in properties");
            return o1Var;
        }
        String str = ((s1) j1Var).f42259b;
        if (i72.C(str)) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : hashMap.entrySet()) {
                if (((String) entry.getKey()).startsWith("vtp_")) {
                    hashMap2.put(((String) entry.getKey()).substring(4), (j1) entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new q1(hashMap2));
            r1Var = new r1(str, arrayList);
        } else {
            HashMap hashMap3 = AbstractC2939v0.f42281a;
            String str2 = hashMap3.containsKey(str) ? ((C2941w0) hashMap3.get(str)).f42284a : null;
            if (str2 == null || (map = ((q1) this.f22493g).f42138a) == null || !map.containsKey(str2)) {
                StringBuilder sb2 = new StringBuilder(Rh.C.f(30, str));
                sb2.append("functionId '");
                sb2.append(str);
                sb2.append("' is not supported");
                AbstractC2931r0.m(context, sb2.toString());
                return o1Var;
            }
            try {
                r1Var = AbstractC2939v0.a(str, hashMap);
            } catch (RuntimeException e10) {
                String message = e10.getMessage();
                StringBuilder sb3 = new StringBuilder(Rh.C.f(Rh.C.f(30, str), message));
                sb3.append("Incorrect keys for function ");
                sb3.append(str);
                sb3.append(". ");
                sb3.append(message);
                AbstractC2931r0.t(sb3.toString());
                r1Var = null;
            }
        }
        if (r1Var == null) {
            AbstractC2931r0.m(context, "Internal error: failed to convert function to a valid statement");
            return o1Var;
        }
        String valueOf = String.valueOf(r1Var.f42227b);
        if (valueOf.length() != 0) {
            "Executing: ".concat(valueOf);
        }
        AbstractC2931r0.c(2);
        j1 g8 = AbstractC2931r0.g(i72, r1Var);
        if (!(g8 instanceof o1)) {
            return g8;
        }
        o1 o1Var2 = (o1) g8;
        return o1Var2.f42199c ? o1Var2.f42200d : g8;
    }

    public String l() {
        if (this.f22488b <= 1) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toString(this.f22488b));
        for (int i10 = 2; i10 < this.f22488b; i10++) {
            sb2.append(' ');
        }
        sb2.append(": ");
        return sb2.toString();
    }

    public C1410o(Context context, String name, C1406k c1406k) {
        Intrinsics.d(context, "context");
        Intrinsics.d(name, "name");
        this.f22489c = name;
        this.f22490d = c1406k;
        this.f22487a = context.getApplicationContext();
        this.f22491e = c1406k.f22471a.getCoroutineScope();
        this.f22492f = new AtomicBoolean(true);
        this.f22494h = gl.a0.a(0, 0, EnumC3320a.f44789a);
        this.f22495i = new Ve.a(13, this, c1406k.f22472b);
        this.f22496j = new BinderC1408m(this);
        this.f22497k = new ServiceConnectionC1409n(0, this);
    }
}
