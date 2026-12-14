package o2;

import D4.AbstractC0256d;
import Fi.C0382g;
import Fi.InterfaceC0383h;
import Gl.I;
import Gl.InterfaceC0408e;
import Gl.P;
import Ig.J;
import Ig.M;
import R1.RunnableC0756f0;
import ak.InterfaceC1170N;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.appcompat.widget.K0;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import h0.H0;
import h0.InterfaceC3475b0;
import i3.RunnableC3658B;
import ic.AbstractC3748a;
import ic.BinderC3751d;
import ic.C3749b;
import ic.C3752e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kf.C4039b;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import mi.C4321x0;
import nf.C4430a;
import of.C4516f;
import oi.C4526b;
import oj.C4535f;
import oj.RunnableC4532c;
import oj.RunnableC4534e;
import org.json.JSONException;
import org.json.JSONObject;
import p9.InterfaceC4576j;
import rh.InterfaceC4723b;
import tc.C4874j;
import uj.C4979a;
import vf.InterfaceC5062c;
import xi.InterfaceC5216g;
import y.C5244B;

/* renamed from: o2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4479d implements InterfaceC4482g, gf.d, InterfaceC0408e, K0, InterfaceC4723b, InterfaceC1170N, sm.a, RemoteCall, InterfaceC5062c, InterfaceC0383h, InterfaceC5216g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53357a;

    /* renamed from: b, reason: collision with root package name */
    public Object f53358b;

    public /* synthetic */ C4479d(int i10, Object obj) {
        this.f53357a = i10;
        this.f53358b = obj;
    }

    public static void h(String str, Object obj, JSONObject jSONObject) {
        if (str == null || obj == null || jSONObject == null) {
            return;
        }
        if (!(obj instanceof JSONObject)) {
            jSONObject.put(str, obj);
            return;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            h(next, jSONObject2.get(next), jSONObject.getJSONObject(str));
        }
    }

    @Override // o2.InterfaceC4482g
    public boolean a() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        Parcel obtain;
        C3752e c3752e = (C3752e) obj;
        C4874j c4874j = (C4874j) obj2;
        switch (this.f53357a) {
            case 19:
                IsReadyToPayRequest isReadyToPayRequest = (IsReadyToPayRequest) this.f53358b;
                c3752e.getClass();
                BinderC3751d binderC3751d = new BinderC3751d(0, c4874j);
                try {
                    C3749b c3749b = (C3749b) c3752e.getService();
                    Bundle h6 = c3752e.h();
                    c3749b.getClass();
                    obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(c3749b.f18701q);
                    AbstractC3748a.c(obtain, isReadyToPayRequest);
                    AbstractC3748a.c(obtain, h6);
                    obtain.writeStrongBinder(binderC3751d);
                    try {
                        c3749b.f18700b.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } finally {
                    }
                } catch (RemoteException e10) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e10);
                    Status status = Status.RESULT_INTERNAL_ERROR;
                    Bundle bundle = Bundle.EMPTY;
                    binderC3751d.M(status, false);
                    return;
                }
            default:
                PaymentDataRequest paymentDataRequest = (PaymentDataRequest) this.f53358b;
                Bundle h10 = c3752e.h();
                h10.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                BinderC3751d binderC3751d2 = new BinderC3751d(1, c4874j);
                try {
                    C3749b c3749b2 = (C3749b) c3752e.getService();
                    c3749b2.getClass();
                    obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(c3749b2.f18701q);
                    AbstractC3748a.c(obtain, paymentDataRequest);
                    AbstractC3748a.c(obtain, h10);
                    obtain.writeStrongBinder(binderC3751d2);
                    try {
                        c3749b2.f18700b.transact(19, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } finally {
                    }
                } catch (RemoteException e11) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e11);
                    Status status2 = Status.RESULT_INTERNAL_ERROR;
                    Bundle bundle2 = Bundle.EMPTY;
                    binderC3751d2.r(status2, null);
                    return;
                }
        }
    }

    @Override // Fi.InterfaceC0383h
    public boolean b(C0382g contentType) {
        Intrinsics.d(contentType, "contentType");
        return contentType.u((C0382g) this.f53358b);
    }

    @Override // o2.InterfaceC4482g
    public void c(Executor executor, Qf.g gVar) {
        executor.execute(new RunnableC3658B(26, this, gVar));
    }

    @Override // o2.InterfaceC4482g
    public void close() {
    }

    @Override // o2.InterfaceC4482g
    public void d(Qf.g gVar) {
    }

    @Override // o2.InterfaceC4482g
    public void e() {
    }

    @Override // gf.d
    public C4039b g(String str, int i10, EnumMap enumMap) {
        if (i10 == 15) {
            return ((C4516f) this.f53358b).g("0".concat(String.valueOf(str)), 8, enumMap);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(AbstractC1704b.x(i10)));
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f53357a) {
            case 8:
                ((C4430a) this.f53358b).getClass();
                return new P9.m(5);
            case 9:
                ((C4430a) this.f53358b).getClass();
                return new M(new J(0));
            default:
                ((C4430a) this.f53358b).getClass();
                return new P9.m(6);
        }
    }

    @Override // vf.InterfaceC5062c
    public String getString(String str, String str2) {
        if (!str.endsWith("/")) {
            String[] split = str.split("/");
            try {
                JSONObject jSONObject = (JSONObject) this.f53358b;
                for (int i10 = 1; i10 < split.length; i10++) {
                    if (i10 == split.length - 1) {
                        str = jSONObject.get(split[i10]).toString();
                        return str;
                    }
                    jSONObject = jSONObject.getJSONObject(split[i10]);
                }
            } catch (JSONException unused) {
                Log.w("InputStreamReader", "JSONException when reading 'path': ".concat(str));
                return str2;
            }
        }
        return str2;
    }

    @Override // Gl.InterfaceC0408e
    public void i(Kl.j jVar, IOException iOException) {
        ((C4535f) this.f53358b).a(UiComponentContainer.RESULT_ERROR, iOException);
    }

    @Override // o2.InterfaceC4482g
    public void j(Executor executor, Ch.d dVar) {
    }

    @Override // Gl.InterfaceC0408e
    public void l(Kl.j jVar, I i10) {
        C4535f c4535f = (C4535f) this.f53358b;
        c4535f.f53580g = i10;
        c4535f.a("responseHeaders", i10.f5857f.s());
        try {
            if (i10.b()) {
                try {
                    c4535f.a("data", c4535f.f53580g.f5858g.d());
                    c4535f.a("success", new Object[0]);
                } catch (IOException e10) {
                    c4535f.a(UiComponentContainer.RESULT_ERROR, e10);
                }
            } else {
                c4535f.a(UiComponentContainer.RESULT_ERROR, new IOException(Integer.toString(i10.f5855d)));
            }
        } finally {
            i10.close();
        }
    }

    @Override // xi.InterfaceC5216g, Ul.a
    public void log(String message) {
        Intrinsics.d(message, "message");
        ((Am.b) this.f53358b).p(message);
    }

    @Override // androidx.appcompat.widget.K0
    public void m(q.k kVar, MenuItem menuItem) {
        ((q.e) this.f53358b).f54109f.removeCallbacksAndMessages(kVar);
    }

    @Override // o2.InterfaceC4482g
    public ListenableFuture n(String str) {
        return Vb.c.B(new C4321x0(3, this));
    }

    public boolean o(pj.d dVar) {
        oj.g gVar = (oj.g) this.f53358b;
        if (gVar.f53189k == 1 && "open".equals(dVar.f54027a)) {
            gVar.f53189k = 2;
            gVar.f53180b = true;
            gVar.a("open", new Object[0]);
        }
        if (!"close".equals(dVar.f54027a)) {
            gVar.a("packet", dVar);
            return true;
        }
        gVar.f53189k = 3;
        gVar.a("close", new Object[0]);
        return false;
    }

    @Override // androidx.appcompat.widget.K0
    public void p(q.k kVar, q.m mVar) {
        q.e eVar = (q.e) this.f53358b;
        Handler handler = eVar.f54109f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = eVar.f54111h;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (kVar == ((q.d) arrayList.get(i10)).f54103b) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        int i11 = i10 + 1;
        handler.postAtTime(new RunnableC0756f0(this, i11 < arrayList.size() ? (q.d) arrayList.get(i11) : null, mVar, kVar, 16, false), kVar, SystemClock.uptimeMillis() + 200);
    }

    public InterfaceC4576j q() {
        return (InterfaceC4576j) ((H0) ((InterfaceC3475b0) this.f53358b)).getValue();
    }

    public void r(View view, int i10, boolean z5) {
        if (Build.VERSION.SDK_INT >= 27) {
            AbstractC0256d.c(view, (AutofillManager) this.f53358b, i10, z5);
        }
    }

    public void s(P p10, int i10, String str) {
        C4979a.a(new RunnableC4534e(1, this));
    }

    public void t(P p10, I i10) {
        C4979a.a(new RunnableC4532c(4, this, i10.f5857f.s()));
    }

    public String toString() {
        switch (this.f53357a) {
            case 14:
                StringBuilder sb2 = new StringBuilder();
                nk.q qVar = (nk.q) this.f53358b;
                sb2.append(qVar);
                sb2.append(": ");
                sb2.append(((Map) io.sentry.config.a.M(qVar.f53271j, nk.q.n[0])).keySet());
                return sb2.toString();
            case 15:
                tm.b bVar = tm.b.f55276e;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("method-execution".substring(7));
                stringBuffer.append("(");
                stringBuffer.append(((Ml.g) this.f53358b).l());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 23:
                return "InputStreamReader{config=" + ((JSONObject) this.f53358b).toString().hashCode() + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C4479d(int i10, boolean z5) {
        this.f53357a = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C4479d(android.content.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 24
            r3.f53357a = r0
            r3.<init>()
            java.lang.String r0 = "agc_plugin_"
            java.lang.String r1 = "crypto"
            java.lang.String r0 = r0.r.a(r4, r5, r0, r1)
            if (r0 == 0) goto L37
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.IllegalArgumentException -> L1d java.io.UnsupportedEncodingException -> L1f
            byte[] r0 = wf.AbstractC5109a.a(r0)     // Catch: java.lang.IllegalArgumentException -> L1d java.io.UnsupportedEncodingException -> L1f
            java.lang.String r2 = "utf-8"
            r1.<init>(r0, r2)     // Catch: java.lang.IllegalArgumentException -> L1d java.io.UnsupportedEncodingException -> L1f
            goto L38
        L1d:
            r0 = move-exception
            goto L20
        L1f:
            r0 = move-exception
        L20:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "UnsupportedEncodingException"
            r1.<init>(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "ReaderStrategy"
            android.util.Log.e(r1, r0)
        L37:
            r1 = 0
        L38:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L46
            com.google.firebase.messaging.g r0 = new com.google.firebase.messaging.g
            r0.<init>(r4, r5)
        L43:
            r3.f53358b = r0
            goto L4c
        L46:
            dc.i0 r0 = new dc.i0
            r0.<init>(r4, r5)
            goto L43
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.C4479d.<init>(android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036 A[Catch: JSONException -> 0x00a9, TRY_ENTER, TryCatch #2 {JSONException -> 0x00a9, blocks: (B:6:0x0027, B:7:0x002e, B:10:0x0036, B:19:0x004c, B:21:0x005b, B:22:0x0063, B:24:0x0070, B:26:0x007e, B:28:0x008b, B:29:0x008f, B:31:0x0095, B:34:0x00a1, B:12:0x0045), top: B:5:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: JSONException -> 0x00a9, TRY_LEAVE, TryCatch #2 {JSONException -> 0x00a9, blocks: (B:6:0x0027, B:7:0x002e, B:10:0x0036, B:19:0x004c, B:21:0x005b, B:22:0x0063, B:24:0x0070, B:26:0x007e, B:28:0x008b, B:29:0x008f, B:31:0x0095, B:34:0x00a1, B:12:0x0045), top: B:5:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0048 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C4479d(java.io.InputStream r8, java.lang.String r9) {
        /*
            r7 = this;
            r0 = 23
            r7.f53357a = r0
            r7.<init>()
            java.lang.String r0 = "InputStreamReader"
            if (r8 == 0) goto L1e
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L15 java.io.IOException -> L1b
            java.lang.String r8 = r0.j.j(r8)     // Catch: org.json.JSONException -> L15 java.io.IOException -> L1b
            r1.<init>(r8)     // Catch: org.json.JSONException -> L15 java.io.IOException -> L1b
            goto L23
        L15:
            java.lang.String r8 = "JSONException when reading the 'Config' from InputStream."
        L17:
            android.util.Log.e(r0, r8)
            goto L1e
        L1b:
            java.lang.String r8 = "IOException when reading the 'Config' from InputStream."
            goto L17
        L1e:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L23:
            r7.f53358b = r1
            java.lang.String r8 = "app_id"
            java.lang.String r0 = "appInfos"
            org.json.JSONArray r0 = r1.getJSONArray(r0)     // Catch: org.json.JSONException -> La9
            r2 = 0
        L2e:
            int r3 = r0.length()     // Catch: org.json.JSONException -> La9
            java.lang.String r4 = "package_name"
            if (r2 >= r3) goto L48
            org.json.JSONObject r3 = r0.getJSONObject(r2)     // Catch: org.json.JSONException -> La9
            java.lang.String r5 = r3.getString(r4)     // Catch: org.json.JSONException -> La9
            boolean r5 = r5.equals(r9)     // Catch: org.json.JSONException -> La9
            if (r5 == 0) goto L45
            goto L49
        L45:
            int r2 = r2 + 1
            goto L2e
        L48:
            r3 = 0
        L49:
            if (r3 != 0) goto L4c
            goto La9
        L4c:
            java.lang.String r9 = "/configuration_version"
            java.lang.String r0 = ""
            java.lang.String r9 = r7.getString(r9, r0)     // Catch: org.json.JSONException -> La9
            java.math.BigDecimal r0 = new java.math.BigDecimal     // Catch: org.json.JSONException -> La9
            java.lang.String r2 = "0.0"
            r0.<init>(r2)     // Catch: org.json.JSONException -> La9
            double r5 = java.lang.Double.parseDouble(r9)     // Catch: java.lang.NumberFormatException -> L63 org.json.JSONException -> La9
            java.math.BigDecimal r0 = java.math.BigDecimal.valueOf(r5)     // Catch: java.lang.NumberFormatException -> L63 org.json.JSONException -> La9
        L63:
            java.math.BigDecimal r9 = new java.math.BigDecimal     // Catch: org.json.JSONException -> La9
            java.lang.String r2 = "2.0"
            r9.<init>(r2)     // Catch: org.json.JSONException -> La9
            int r9 = r0.compareTo(r9)     // Catch: org.json.JSONException -> La9
            if (r9 != 0) goto L7e
            java.lang.String r9 = "client"
            org.json.JSONObject r9 = r1.getJSONObject(r9)     // Catch: org.json.JSONException -> La9
            java.lang.String r0 = r3.getString(r8)     // Catch: org.json.JSONException -> La9
            r9.put(r8, r0)     // Catch: org.json.JSONException -> La9
            goto La9
        L7e:
            java.math.BigDecimal r8 = new java.math.BigDecimal     // Catch: org.json.JSONException -> La9
            java.lang.String r9 = "3.0"
            r8.<init>(r9)     // Catch: org.json.JSONException -> La9
            int r8 = r0.compareTo(r8)     // Catch: org.json.JSONException -> La9
            if (r8 < 0) goto La9
            java.util.Iterator r8 = r3.keys()     // Catch: org.json.JSONException -> La9
        L8f:
            boolean r9 = r8.hasNext()     // Catch: org.json.JSONException -> La9
            if (r9 == 0) goto La9
            java.lang.Object r9 = r8.next()     // Catch: org.json.JSONException -> La9
            java.lang.String r9 = (java.lang.String) r9     // Catch: org.json.JSONException -> La9
            boolean r0 = r4.equals(r9)     // Catch: org.json.JSONException -> La9
            if (r0 != 0) goto L8f
            java.lang.Object r0 = r3.get(r9)     // Catch: org.json.JSONException -> La9
            h(r9, r0, r1)     // Catch: org.json.JSONException -> La9
            goto L8f
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.C4479d.<init>(java.io.InputStream, java.lang.String):void");
    }

    public C4479d(int i10) {
        this.f53357a = i10;
        switch (i10) {
            case 5:
                this.f53358b = androidx.compose.runtime.d.j(null);
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                Am.b b7 = Am.d.b(C4526b.class);
                Intrinsics.checkNotNull(b7);
                this.f53358b = b7;
                break;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                SharedPreferences sharedPreferences = ya.o.a().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
                Intrinsics.c(sharedPreferences, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AuthenticationTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
                this.f53358b = sharedPreferences;
                break;
            default:
                this.f53358b = new C4516f(0);
                break;
        }
    }

    public C4479d(Set packages) {
        this.f53357a = 27;
        Intrinsics.d(packages, "packages");
        this.f53358b = packages;
        Set<String> set = packages;
        if ((set instanceof Collection) && set.isEmpty()) {
            return;
        }
        for (String str : set) {
            Set set2 = xa.b.f57504a;
            if (xa.b.f57504a.contains(str)) {
                throw new IllegalArgumentException("Packages must not contain any Chrome packages.");
            }
        }
    }

    public C4479d(long[] jArr) {
        C5244B c5244b;
        this.f53357a = 11;
        if (jArr != null) {
            long[] copyOf = Arrays.copyOf(jArr, jArr.length);
            c5244b = new C5244B(copyOf.length);
            int i10 = c5244b.f57942b;
            if (i10 >= 0) {
                if (copyOf.length != 0) {
                    int length = copyOf.length + i10;
                    long[] jArr2 = c5244b.f57941a;
                    if (jArr2.length < length) {
                        long[] copyOf2 = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                        Intrinsics.c(copyOf2, "copyOf(...)");
                        c5244b.f57941a = copyOf2;
                    }
                    long[] jArr3 = c5244b.f57941a;
                    int i11 = c5244b.f57942b;
                    if (i10 != i11) {
                        ArraysKt.x(jArr3, jArr3, copyOf.length + i10, i10, i11);
                    }
                    ArraysKt.x(copyOf, jArr3, i10, 0, copyOf.length);
                    c5244b.f57942b += copyOf.length;
                }
            } else {
                pj.c.h("");
                throw null;
            }
        } else {
            c5244b = new C5244B(16);
        }
        this.f53358b = c5244b;
    }
}
