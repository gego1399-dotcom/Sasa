package V2;

import B.V0;
import C2.AbstractC0209b;
import Ig.M;
import a4.C1123a;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import androidx.room.C1420z;
import c3.d0;
import com.adjust.sdk.AdjustConfig;
import com.checkout.components.core.network.model.response.ErrorResponse;
import com.checkout.risk.E;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.auth.X0;
import com.google.android.gms.internal.identity.AbstractC2105k;
import com.google.android.gms.internal.identity.C2103i;
import com.google.android.gms.internal.identity.C2104j;
import com.google.android.gms.internal.identity.F;
import com.google.android.gms.internal.identity.P;
import com.google.android.gms.internal.identity.T;
import com.google.android.gms.internal.identity.zzee;
import com.google.android.gms.internal.identity.zzeg;
import com.google.android.gms.internal.identity.zzei;
import com.google.android.gms.internal.identity.zzh;
import com.google.android.gms.internal.identity.zzj;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.recaptcha.internal.I7;
import com.google.android.recaptcha.internal.M6;
import com.google.protobuf.AbstractC2680t;
import com.google.protobuf.C2659i;
import com.google.protobuf.C2675q;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.android.SystemUtils;
import dc.C2907f;
import dc.C2936u;
import dc.C2944y;
import de.C2959j;
import de.C2963n;
import de.H;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import la.C4147a;
import la.C4148b;
import md.K;
import me.C4252c;
import me.C4253d;
import pa.C4577a;
import q4.InterfaceC4644b;
import qa.C4652a;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import tc.C4874j;
import vi.C5066c;

/* loaded from: classes3.dex */
public class r implements g3.r, Ve.b, RemoteCall, ed.m, H, InterfaceC4644b, InterfaceC4723b, com.google.android.gms.internal.identity.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16519a;

    /* renamed from: b, reason: collision with root package name */
    public Object f16520b;

    /* renamed from: c, reason: collision with root package name */
    public Object f16521c;

    public /* synthetic */ r(int i10, Object obj, Object obj2) {
        this.f16519a = i10;
        this.f16520b = obj;
        this.f16521c = obj2;
    }

    @Override // ed.n
    public Object a() {
        switch (this.f16519a) {
            case 7:
                return new Zc.g(((G6.e) this.f16520b).f5566b, (ed.x) ((ed.l) this.f16521c).a(), new f(26));
            default:
                ed.l lVar = (ed.l) this.f16521c;
                return new Zc.l((Zc.r) ((ed.l) this.f16520b).a(), (Zc.v) lVar.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        int i10 = 1;
        switch (this.f16519a) {
            case 5:
                Yb.d dVar = (Yb.d) this.f16520b;
                GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest = (GetPhoneNumberHintIntentRequest) this.f16521c;
                Yb.c cVar = new Yb.c((C4874j) obj2);
                Yb.l lVar = (Yb.l) ((Yb.e) obj).getService();
                String str = dVar.m;
                lVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(lVar.f18701q);
                int i11 = Yb.i.f18709a;
                obtain.writeStrongBinder(cVar);
                Yb.i.c(obtain, getPhoneNumberHintIntentRequest);
                obtain.writeString(str);
                lVar.F0(4, obtain);
                return;
            case 17:
                X0 x02 = new X0(i10, (C4874j) obj2);
                T t9 = (T) ((P) obj).getService();
                PendingIntent pendingIntent = (PendingIntent) this.f16520b;
                SleepSegmentRequest sleepSegmentRequest = (SleepSegmentRequest) this.f16521c;
                Parcel I02 = t9.I0();
                AbstractC2105k.b(I02, pendingIntent);
                AbstractC2105k.b(I02, sleepSegmentRequest);
                I02.writeStrongBinder(x02);
                t9.L0(79, I02);
                return;
            case 18:
                C4874j c4874j = (C4874j) obj2;
                F f6 = (F) obj;
                Api api = C2104j.m;
                ListenerHolder listenerHolder = (ListenerHolder) this.f16520b;
                DeviceOrientationRequest deviceOrientationRequest = (DeviceOrientationRequest) this.f16521c;
                f6.getClass();
                ListenerHolder.ListenerKey listenerKey = listenerHolder.getListenerKey();
                Objects.requireNonNull(listenerKey);
                synchronized (f6.f29493M) {
                    try {
                        com.google.android.gms.internal.identity.w wVar = (com.google.android.gms.internal.identity.w) f6.f29493M.get(listenerKey);
                        if (wVar == null) {
                            wVar = new com.google.android.gms.internal.identity.w("com.google.android.gms.location.IDeviceOrientationListener", 3);
                            wVar.f29532q = listenerHolder;
                            f6.f29493M.put(listenerKey, wVar);
                        } else {
                            synchronized (wVar) {
                                ListenerHolder listenerHolder2 = wVar.f29532q;
                                if (listenerHolder2 != listenerHolder) {
                                    listenerHolder2.clear();
                                    wVar.f29532q = listenerHolder;
                                }
                            }
                        }
                        T t10 = (T) f6.getService();
                        zzj zzjVar = new zzj(1, new zzh(deviceOrientationRequest, zzh.f29566d, null), wVar, new com.google.android.gms.internal.identity.r(null, c4874j));
                        Parcel I03 = t10.I0();
                        AbstractC2105k.b(I03, zzjVar);
                        t10.L0(75, I03);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 19:
                C4874j c4874j2 = (C4874j) obj2;
                F f10 = (F) obj;
                Api api2 = C2104j.m;
                PendingIntent pendingIntent2 = (PendingIntent) this.f16520b;
                LocationRequest locationRequest = (LocationRequest) this.f16521c;
                f10.getClass();
                if (f10.i(com.google.android.gms.location.n.f30648f)) {
                    ((T) f10.getService()).O0(zzee.c0(pendingIntent2), locationRequest, new com.google.android.gms.internal.identity.u(null, c4874j2));
                    return;
                }
                T t11 = (T) f10.getService();
                zzeg f11 = zzeg.f(locationRequest);
                com.google.android.gms.internal.identity.r rVar = new com.google.android.gms.internal.identity.r(null, c4874j2);
                int hashCode = pendingIntent2.hashCode();
                t11.N0(new zzei(1, f11, null, null, pendingIntent2, rVar, A.B.j(hashCode, "PendingIntent@", new StringBuilder(String.valueOf(hashCode).length() + 14))));
                return;
            default:
                Api api3 = C2104j.m;
                ((F) obj).k((C2103i) this.f16520b, (LocationRequest) this.f16521c, (C4874j) obj2);
                return;
        }
    }

    @Override // com.google.android.gms.internal.identity.x
    public ListenerHolder b() {
        return (ListenerHolder) this.f16520b;
    }

    @Override // com.google.android.gms.internal.identity.x
    public void c() {
        ((C4874j) this.f16521c).d(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #6 {all -> 0x00b9, blocks: (B:61:0x00b8, B:62:0x00bb, B:63:0x00d3), top: B:59:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bb A[Catch: all -> 0x00b9, TryCatch #6 {all -> 0x00b9, blocks: (B:61:0x00b8, B:62:0x00bb, B:63:0x00d3), top: B:59:0x00b6 }] */
    @Override // q4.InterfaceC4644b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q4.InterfaceC4643a d(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V2.r.d(java.lang.String):q4.a");
    }

    @Override // com.google.android.gms.internal.identity.x
    public void e(ListenerHolder listenerHolder) {
        throw new IllegalStateException();
    }

    @Override // de.H
    public void f(boolean z5, I7 i72) {
        if (((AtomicReference) this.f16521c).get() != null) {
            throw new ClassCastException();
        }
        i72.D(null);
    }

    @Override // q4.InterfaceC4644b
    public boolean g() {
        return ((InterfaceC4644b) this.f16520b).g();
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        C1123a c1123a = (C1123a) this.f16520b;
        M moshi = (M) ((InterfaceC4725d) this.f16521c).get();
        c1123a.getClass();
        Intrinsics.d(moshi, "moshi");
        return moshi.a(ErrorResponse.class);
    }

    public Set h() {
        Set keySet = ((ConcurrentHashMap) this.f16520b).keySet();
        Intrinsics.c(keySet, "<get-keys>(...)");
        return keySet;
    }

    public LinkedHashMap i() {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f16520b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.z.l(concurrentHashMap.size()));
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((Yg.m) entry.getValue()).f18886a);
        }
        return linkedHashMap;
    }

    public C2659i j() {
        ((C2675q) this.f16520b).c0();
        return new C2659i((byte[]) this.f16521c);
    }

    @Override // g3.r
    public Object k(Uri uri, F2.j jVar) {
        q qVar = (q) ((g3.r) this.f16520b).k(uri, jVar);
        List list = (List) this.f16521c;
        return (list == null || list.isEmpty()) ? qVar : (q) qVar.a(list);
    }

    public C2675q l() {
        return (C2675q) this.f16520b;
    }

    public String m() {
        return (String) this.f16520b;
    }

    public Integer n() {
        return (Integer) this.f16521c;
    }

    public Bitmap o(String orderId) {
        Intrinsics.d(orderId, "orderId");
        Yg.m mVar = (Yg.m) ((ConcurrentHashMap) this.f16520b).get(orderId);
        if (mVar != null) {
            return mVar.f18887b;
        }
        return null;
    }

    public void p(C4253d c4253d) {
        ((be.x) this.f16521c).f23092i.execute(new K(19, this, c4253d, false));
    }

    public void q(String str) {
        C4252c c4252c = (C4252c) this.f16520b;
        synchronized (c4252c) {
            c4252c.e((byte) 1, str.getBytes(C4252c.m));
        }
    }

    public k3.F r(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = (int[]) this.f16520b;
            if (i11 >= iArr.length) {
                AbstractC0209b.c("BaseMediaChunkOutput", "Unmatched track of type: " + i10);
                return new k3.m();
            }
            if (i10 == iArr[i11]) {
                return ((d0[]) this.f16521c)[i11];
            }
            i11++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object s(com.google.android.recaptcha.internal.C2402d1 r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.B4
            if (r0 == 0) goto L13
            r0 = r6
            com.google.android.recaptcha.internal.B4 r0 = (com.google.android.recaptcha.internal.B4) r0
            int r1 = r0.f31552l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31552l = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.B4 r0 = new com.google.android.recaptcha.internal.B4
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f31550j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31552l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L4c
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r6)
            java.lang.Object r6 = r4.f16521c
            com.google.android.recaptcha.internal.G4 r6 = (com.google.android.recaptcha.internal.G4) r6
            java.lang.Object r2 = r4.f16520b
            com.google.android.recaptcha.internal.D3 r2 = (com.google.android.recaptcha.internal.D3) r2
            java.lang.Object r2 = r2.f31586b
            java.lang.String r2 = (java.lang.String) r2
            byte[] r5 = r5.d()
            r0.f31552l = r3
            java.lang.Object r6 = r6.a(r2, r5, r0)
            if (r6 == r1) goto L5f
        L4c:
            com.google.android.recaptcha.internal.H4 r6 = (com.google.android.recaptcha.internal.H4) r6
            org.chromium.net.UrlResponseInfo r5 = r6.f31763a
            int r5 = r5.getHttpStatusCode()
            r6 = 200(0xc8, float:2.8E-43)
            if (r5 != r6) goto L59
            goto L5a
        L59:
            r3 = 0
        L5a:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        L5f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: V2.r.s(com.google.android.recaptcha.internal.d1, Cj.c):java.lang.Object");
    }

    public void t(String str, boolean z5) {
        if ("ga_dryRun".equals(str)) {
            ((C2936u) this.f16521c).f42264b = z5 ? 1 : 0;
        } else {
            C2944y c2944y = (C2944y) ((C2907f) this.f16520b).f42080e;
            C2907f.a(c2944y);
            c2944y.W2("Bool xml configuration name not recognized", str);
        }
    }

    public void u(int i10, String str) {
        if ("ga_dispatchPeriod".equals(str)) {
            ((C2936u) this.f16521c).f42263a = i10;
            return;
        }
        C2944y c2944y = (C2944y) ((C2907f) this.f16520b).f42080e;
        C2907f.a(c2944y);
        c2944y.W2("Int xml configuration name not recognized", str);
    }

    public void v(String str, String str2) {
        C2936u c2936u = (C2936u) this.f16521c;
        if ("ga_appName".equals(str)) {
            c2936u.f42265c = str2;
            return;
        }
        if ("ga_appVersion".equals(str)) {
            c2936u.f42266d = str2;
        } else {
            if ("ga_logLevel".equals(str)) {
                c2936u.f42267e = str2;
                return;
            }
            C2944y c2944y = (C2944y) ((C2907f) this.f16520b).f42080e;
            C2907f.a(c2944y);
            c2944y.W2("String xml configuration name not recognized", str);
        }
    }

    public r(G6.e eVar, ed.l lVar, f fVar) {
        this.f16519a = 7;
        this.f16520b = eVar;
        this.f16521c = lVar;
    }

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, int i10) {
        this.f16519a = i10;
        this.f16520b = obj2;
        this.f16521c = obj3;
    }

    public r(C2907f c2907f) {
        this.f16519a = 29;
        this.f16520b = c2907f;
        C2936u c2936u = new C2936u();
        c2936u.f42263a = -1;
        c2936u.f42264b = -1;
        this.f16521c = c2936u;
    }

    @Override // de.H
    public void a(ge.b bVar, C2963n c2963n) {
        ((Id.r) this.f16520b).a(new Va.j(bVar, c2963n));
    }

    public r(int i10, byte b7) {
        this.f16519a = i10;
        switch (i10) {
            case 6:
                this.f16520b = new ConcurrentHashMap();
                this.f16521c = ConcurrentHashMap.newKeySet();
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                r rVar = M6.f31855b;
                this.f16520b = new C5066c((C5066c) rVar.f16520b);
                this.f16521c = Arrays.copyOf((long[]) rVar.f16521c, 10);
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                break;
            default:
                this.f16520b = new Ve.a(new f(5));
                this.f16521c = new Ve.a(new f(4));
                break;
        }
    }

    public r(Id.r rVar) {
        this.f16519a = 9;
        this.f16520b = rVar;
        this.f16521c = new AtomicReference();
        rVar.a(new Va.j(6, this));
    }

    public r(Ve.c cVar, Ue.a aVar, Ue.b bVar) {
        this.f16519a = 2;
        V0 v02 = new V0(aVar, bVar, new r(1, (byte) 0));
        this.f16520b = cVar;
        this.f16521c = v02;
    }

    public r(C1420z c1420z, InterfaceC4644b actual) {
        this.f16519a = 10;
        Intrinsics.d(actual, "actual");
        this.f16521c = c1420z;
        this.f16520b = actual;
    }

    public r(be.x xVar, C4252c c4252c) {
        this.f16519a = 11;
        this.f16521c = xVar;
        this.f16520b = c4252c;
        c4252c.f51874c = this;
    }

    public r(E e10, Context context) {
        Object obj;
        hi.s environment;
        String str;
        this.f16519a = 15;
        Intrinsics.d(context, "context");
        this.f16520b = e10;
        I7 i72 = new I7(24);
        this.f16521c = i72;
        int ordinal = e10.f26588c.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            obj = C4148b.f51361b;
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            obj = C4147a.f51360b;
        }
        Intrinsics.d(obj, "<this>");
        C4147a c4147a = C4147a.f51360b;
        if (Intrinsics.areEqual(obj, c4147a)) {
            environment = c4147a;
        } else {
            environment = C4148b.f51361b;
            if (!Intrinsics.areEqual(obj, environment)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (Intrinsics.areEqual(obj, c4147a)) {
            str = AdjustConfig.ENVIRONMENT_PRODUCTION;
        } else if (Intrinsics.areEqual(obj, C4148b.f51361b)) {
            str = AdjustConfig.ENVIRONMENT_SANDBOX;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        String str2 = str;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        String str3 = Build.MANUFACTURER + " - " + Build.MODEL;
        String str4 = "API-" + Build.VERSION.SDK_INT;
        String str5 = packageInfo.packageName;
        String str6 = str5 != null ? str5 : SystemUtils.UNKNOWN;
        String str7 = packageInfo.versionName;
        String str8 = str7 != null ? str7 : SystemUtils.UNKNOWN;
        String uuid = new UUID(packageInfo.firstInstallTime, packageInfo.lastUpdateTime).toString();
        Intrinsics.c(uuid, "UUID(\n                  …             ).toString()");
        C4652a c4652a = new C4652a(str2, str6, str8, uuid, str3, str4);
        Intrinsics.d(environment, "environment");
        i72.f31782a = new C4577a(new C2959j(new ra.c(environment.f46426a), new io.flutter.plugin.platform.y(c4652a, new ie.i(19))));
    }

    public r(int i10) {
        this.f16519a = 27;
        byte[] bArr = new byte[i10];
        this.f16521c = bArr;
        Logger logger = AbstractC2680t.f33522d;
        this.f16520b = new C2675q(i10, bArr);
    }
}
