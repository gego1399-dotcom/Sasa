package nc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.InterfaceC2168f3;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import d4.C2862a;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes.dex */
public final class K1 extends AbstractC4407o0 {

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f52368j = {"firebase_", "google_", "ga_"};

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f52369k = {"_err"};

    /* renamed from: d, reason: collision with root package name */
    public SecureRandom f52370d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicLong f52371e;

    /* renamed from: f, reason: collision with root package name */
    public int f52372f;

    /* renamed from: g, reason: collision with root package name */
    public C2862a f52373g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f52374h;

    /* renamed from: i, reason: collision with root package name */
    public Integer f52375i;

    public K1(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52375i = null;
        this.f52371e = new AtomicLong(0L);
    }

    public static boolean A0(String str) {
        Preconditions.checkNotEmpty(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean C0(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) {
            return true;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        try {
            String host = new URL(stringExtra).getHost();
            if (TextUtils.isEmpty(host)) {
                return false;
            }
            return host.matches("^(www\\.)?google(\\.com?)?(\\.[a-z]{2}t?)?$");
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static String I(int i10, String str, boolean z5) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i10) {
            return str;
        }
        if (z5) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i10))).concat("...");
        }
        return null;
    }

    public static boolean M0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static void T(J1 j12, String str, int i10, String str2, String str3, int i11) {
        Bundle bundle = new Bundle();
        Y(i10, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i10 == 6 || i10 == 7 || i10 == 2) {
            bundle.putLong("_el", i11);
        }
        j12.a(str, "_err", bundle);
    }

    public static MessageDigest U() {
        MessageDigest messageDigest;
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static long V(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        int length = bArr.length;
        int i10 = 0;
        Preconditions.checkState(length > 0);
        long j10 = 0;
        for (int i11 = length - 1; i11 >= 0 && i11 >= bArr.length - 8; i11--) {
            j10 += (bArr[i11] & 255) << i10;
            i10 += 8;
        }
        return j10;
    }

    public static int W() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    public static final boolean Y(int i10, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i10);
        return true;
    }

    public static boolean b0(String str, String[] strArr) {
        Preconditions.checkNotNull(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean c0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("*") || Arrays.asList(str.split(",")).contains(str2);
    }

    public static boolean e0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static byte[] j0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    public static ArrayList u0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzah zzahVar = (zzah) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(HiAnalyticsConstant.BI_KEY_APP_ID, zzahVar.f30808a);
            bundle.putString("origin", zzahVar.f30809b);
            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, zzahVar.f30811d);
            bundle.putString("name", zzahVar.f30810c.f30839b);
            AbstractC4420v0.a(bundle, Preconditions.checkNotNull(zzahVar.f30810c.f()));
            bundle.putBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, zzahVar.f30812e);
            String str = zzahVar.f30813f;
            if (str != null) {
                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, str);
            }
            zzbh zzbhVar = zzahVar.f30814g;
            if (zzbhVar != null) {
                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, zzbhVar.f30821a);
                zzbf zzbfVar = zzbhVar.f30822b;
                if (zzbfVar != null) {
                    bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, zzbfVar.x0());
                }
            }
            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, zzahVar.f30815h);
            zzbh zzbhVar2 = zzahVar.f30816i;
            if (zzbhVar2 != null) {
                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, zzbhVar2.f30821a);
                zzbf zzbfVar2 = zzbhVar2.f30822b;
                if (zzbfVar2 != null) {
                    bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, zzbfVar2.x0());
                }
            }
            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, zzahVar.f30810c.f30840c);
            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, zzahVar.f30817j);
            zzbh zzbhVar3 = zzahVar.f30818k;
            if (zzbhVar3 != null) {
                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, zzbhVar3.f30821a);
                zzbf zzbfVar3 = zzbhVar3.f30822b;
                if (zzbfVar3 != null) {
                    bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, zzbfVar3.x0());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean v0(Context context) {
        ActivityInfo receiverInfo;
        Preconditions.checkNotNull(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static void w0(V0 v02, Bundle bundle, boolean z5) {
        if (bundle != null && v02 != null) {
            if (!bundle.containsKey("_sc") || z5) {
                String str = v02.f52462a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = v02.f52463b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", v02.f52464c);
                return;
            }
            z5 = false;
        }
        if (bundle != null && v02 == null && z5) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public final Bundle B0(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    str = uri.getQueryParameter("utm_campaign");
                    str2 = uri.getQueryParameter("utm_source");
                    str3 = uri.getQueryParameter("utm_medium");
                    str4 = uri.getQueryParameter("gclid");
                    str5 = uri.getQueryParameter("gbraid");
                    str6 = uri.getQueryParameter("utm_id");
                    str7 = uri.getQueryParameter("dclid");
                    str8 = uri.getQueryParameter("srsltid");
                    str9 = uri.getQueryParameter("sfmc_id");
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    str5 = null;
                    str6 = null;
                    str7 = null;
                    str8 = null;
                    str9 = null;
                }
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4) || !TextUtils.isEmpty(str5) || !TextUtils.isEmpty(str6) || !TextUtils.isEmpty(str7) || !TextUtils.isEmpty(str8) || !TextUtils.isEmpty(str9)) {
                    Bundle bundle = new Bundle();
                    if (!TextUtils.isEmpty(str)) {
                        bundle.putString("campaign", str);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        bundle.putString("source", str2);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        bundle.putString(Constants.MEDIUM, str3);
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        bundle.putString("gclid", str4);
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        bundle.putString("gbraid", str5);
                    }
                    String queryParameter = uri.getQueryParameter("gad_source");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        bundle.putString("gad_source", queryParameter);
                    }
                    String queryParameter2 = uri.getQueryParameter("utm_term");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        bundle.putString("term", queryParameter2);
                    }
                    String queryParameter3 = uri.getQueryParameter("utm_content");
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        bundle.putString(RemoteMessageConst.Notification.CONTENT, queryParameter3);
                    }
                    String queryParameter4 = uri.getQueryParameter("aclid");
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        bundle.putString("aclid", queryParameter4);
                    }
                    String queryParameter5 = uri.getQueryParameter("cp1");
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        bundle.putString("cp1", queryParameter5);
                    }
                    String queryParameter6 = uri.getQueryParameter("anid");
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("anid", queryParameter6);
                    }
                    if (!TextUtils.isEmpty(str6)) {
                        bundle.putString("campaign_id", str6);
                    }
                    if (!TextUtils.isEmpty(str7)) {
                        bundle.putString("dclid", str7);
                    }
                    String queryParameter7 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString("source_platform", queryParameter7);
                    }
                    String queryParameter8 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        bundle.putString("creative_format", queryParameter8);
                    }
                    String queryParameter9 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter9)) {
                        bundle.putString("marketing_tactic", queryParameter9);
                    }
                    if (!TextUtils.isEmpty(str8)) {
                        bundle.putString("srsltid", str8);
                    }
                    if (!TextUtils.isEmpty(str9)) {
                        bundle.putString("sfmc_id", str9);
                    }
                    for (String str10 : uri.getQueryParameterNames()) {
                        if (str10.startsWith("gad_")) {
                            String queryParameter10 = uri.getQueryParameter(str10);
                            if (!TextUtils.isEmpty(queryParameter10)) {
                                bundle.putString(str10, queryParameter10);
                            }
                        }
                    }
                    if (c4390i0.f52671e.M(null, AbstractC4427z.f52946a1)) {
                        String uri2 = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
                        c4390i0.f52671e.getClass();
                        int max = Math.max(ServiceStarter.ERROR_UNKNOWN, 256);
                        if (uri2.length() > max) {
                            uri2 = I(max - 3, uri2, true);
                        }
                        if (!TextUtils.isEmpty(uri2)) {
                            bundle.putString("deep_link_url", uri2);
                        }
                    }
                    return bundle;
                }
            } catch (UnsupportedOperationException e10) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52431j.c(e10, "Install referrer url isn't a hierarchical URI");
                return null;
            }
        }
        return null;
    }

    @Override // nc.AbstractC4407o0
    public final boolean C() {
        return true;
    }

    public final boolean D0(String str, String str2) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (str2 == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52430i.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52430i.c(str, "Name is required and can't be empty. Type");
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            S s11 = c4390i0.f52673g;
            C4390i0.m(s11);
            s11.f52430i.d(str, str2, "Name must start with a letter. Type, name");
            return false;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                S s12 = c4390i0.f52673g;
                C4390i0.m(s12);
                s12.f52430i.d(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public final boolean E0(String str, String str2) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (str2 == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52430i.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52430i.c(str, "Name is required and can't be empty. Type");
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            if (codePointAt != 95) {
                S s11 = c4390i0.f52673g;
                C4390i0.m(s11);
                s11.f52430i.d(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                return false;
            }
            codePointAt = 95;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                S s12 = c4390i0.f52673g;
                C4390i0.m(s12);
                s12.f52430i.d(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    public final boolean F(String str, String str2, int i10, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String obj2 = obj.toString();
        if (obj2.codePointCount(0, obj2.length()) > i10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52433l.e("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(obj2.length()));
            return false;
        }
        return true;
    }

    public final boolean F0(String str, String[] strArr, String[] strArr2, String str2) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (str2 == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52430i.c(str, "Name is required and can't be null. Type");
            return false;
        }
        Preconditions.checkNotNull(str2);
        for (int i10 = 0; i10 < 3; i10++) {
            if (str2.startsWith(f52368j[i10])) {
                S s10 = c4390i0.f52673g;
                C4390i0.m(s10);
                s10.f52430i.d(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !b0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && b0(str2, strArr2)) {
            return true;
        }
        S s11 = c4390i0.f52673g;
        C4390i0.m(s11);
        s11.f52430i.d(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final void G(String str, String str2, Bundle bundle, List list, boolean z5) {
        int K02;
        int J10;
        List list2 = list;
        if (bundle == null) {
            return;
        }
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        C4380f c4380f = c4390i0.f52671e;
        S s6 = c4390i0.f52673g;
        C4364L c4364l = c4390i0.f52677k;
        K1 k12 = ((C4390i0) c4380f.f50144b).f52676j;
        C4390i0.k(k12);
        int i10 = true != k12.k0(231100000) ? 0 : 35;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i11 = 0;
        boolean z6 = false;
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (list2 == null || !list2.contains(str3)) {
                K02 = !z5 ? K0(str3) : 0;
                if (K02 == 0) {
                    K02 = L0(str3);
                }
            } else {
                K02 = 0;
            }
            if (K02 != 0) {
                P(bundle, K02, str3, K02 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (M0(bundle.get(str3))) {
                    C4390i0.m(s6);
                    s6.f52433l.e("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    J10 = 22;
                } else {
                    J10 = J(str, str3, bundle.get(str3), bundle, list2, z5, false);
                }
                if (J10 != 0 && !"_ev".equals(str3)) {
                    P(bundle, J10, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (A0(str3) && !b0(str3, AbstractC4420v0.f52870d)) {
                    i11++;
                    if (!k0(231100000)) {
                        C4390i0.m(s6);
                        s6.f52430i.d(c4364l.a(str), c4364l.e(bundle), "Item array not supported on client's version of Google Play Services (Android Only)");
                        Y(23, bundle);
                        bundle.remove(str3);
                    } else if (i11 > i10) {
                        if (!z6) {
                            C4390i0.m(s6);
                            s6.f52430i.d(c4364l.a(str), c4364l.e(bundle), Rh.C.t(new StringBuilder(String.valueOf(i10).length() + 55), "Item can't contain more than ", i10, " item-scoped custom params"));
                        }
                        Y(28, bundle);
                        bundle.remove(str3);
                        list2 = list;
                        z6 = true;
                    }
                }
            }
            list2 = list;
        }
    }

    public final boolean G0(int i10, String str, String str2) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (str2 == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52430i.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i10) {
            return true;
        }
        S s10 = c4390i0.f52673g;
        C4390i0.m(s10);
        s10.f52430i.e("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i10), str2);
        return false;
    }

    public final boolean H(String str) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (TextUtils.isEmpty(str)) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52430i.b("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        Preconditions.checkNotNull(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        S s10 = c4390i0.f52673g;
        C4390i0.m(s10);
        s10.f52430i.c(S.J(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return false;
    }

    public final int H0(String str) {
        if (!E0("event", str)) {
            return 2;
        }
        if (F0("event", AbstractC4418u0.f52846a, ((C4390i0) this.f50144b).f52671e.M(null, AbstractC4427z.f52959f1) ? AbstractC4418u0.f52848c : AbstractC4418u0.f52847b, str)) {
            return !G0(40, "event", str) ? 2 : 0;
        }
        return 13;
    }

    public final boolean I0(String str) {
        return ((C4390i0) this.f50144b).f52671e.M(null, AbstractC4427z.f52959f1) ? b0(str, AbstractC4418u0.f52850e) : b0(str, AbstractC4418u0.f52849d);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int J(java.lang.String r13, java.lang.String r14, java.lang.Object r15, android.os.Bundle r16, java.util.List r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.K1.J(java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    public final int J0(String str) {
        if (!E0("user property", str)) {
            return 6;
        }
        if (!F0("user property", AbstractC4418u0.f52853h, null, str)) {
            return 15;
        }
        ((C4390i0) this.f50144b).getClass();
        return !G0(24, "user property", str) ? 6 : 0;
    }

    public final Object K(Object obj, String str) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        boolean equals = "_ev".equals(str);
        int i10 = ServiceStarter.ERROR_UNKNOWN;
        if (equals) {
            c4390i0.f52671e.getClass();
            return Z(Math.max(ServiceStarter.ERROR_UNKNOWN, 256), obj, true, true);
        }
        if (e0(str)) {
            c4390i0.f52671e.getClass();
            i10 = Math.max(ServiceStarter.ERROR_UNKNOWN, 256);
        } else {
            c4390i0.f52671e.getClass();
        }
        return Z(i10, obj, false, true);
    }

    public final int K0(String str) {
        if (!D0("event param", str)) {
            return 3;
        }
        if (!F0("event param", null, null, str)) {
            return 14;
        }
        ((C4390i0) this.f50144b).getClass();
        return !G0(40, "event param", str) ? 3 : 0;
    }

    public final Bundle L(String str, Bundle bundle, List list, boolean z5) {
        int K02;
        List list2 = list;
        boolean b0 = b0(str, AbstractC4418u0.f52852g);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        C4380f c4380f = c4390i0.f52671e;
        C4364L c4364l = c4390i0.f52677k;
        K1 k12 = ((C4390i0) c4380f.f50144b).f52676j;
        C4390i0.k(k12);
        int i10 = k12.k0(201500000) ? 100 : 25;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i11 = 0;
        boolean z6 = false;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (list2 == null || !list2.contains(str2)) {
                K02 = !z5 ? K0(str2) : 0;
                if (K02 == 0) {
                    K02 = L0(str2);
                }
            } else {
                K02 = 0;
            }
            if (K02 != 0) {
                P(bundle2, K02, str2, K02 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int J10 = J(str, str2, bundle.get(str2), bundle2, list2, z5, b0);
                if (J10 == 17) {
                    P(bundle2, 17, str2, Boolean.FALSE);
                } else if (J10 != 0 && !"_ev".equals(str2)) {
                    P(bundle2, J10, J10 == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (A0(str2)) {
                    i11++;
                    if (i11 > i10) {
                        if (!z6) {
                            String t9 = Rh.C.t(new StringBuilder(String.valueOf(i10).length() + 37), "Event can't contain more than ", i10, " params");
                            S s6 = c4390i0.f52673g;
                            C4390i0.m(s6);
                            s6.f52430i.d(c4364l.a(str), c4364l.e(bundle), t9);
                        }
                        Y(5, bundle2);
                        bundle2.remove(str2);
                        z6 = true;
                    }
                    list2 = list;
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    public final int L0(String str) {
        if (!E0("event param", str)) {
            return 3;
        }
        if (!F0("event param", null, null, str)) {
            return 14;
        }
        ((C4390i0) this.f50144b).getClass();
        return !G0(40, "event param", str) ? 3 : 0;
    }

    public final void M(T t9, int i10) {
        Bundle bundle = t9.f52440e;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i11 = 0;
        boolean z5 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (A0(str) && (i11 = i11 + 1) > i10) {
                if (!z5) {
                    String t10 = Rh.C.t(new StringBuilder(String.valueOf(i10).length() + 37), "Event can't contain more than ", i10, " params");
                    C4390i0 c4390i0 = (C4390i0) this.f50144b;
                    S s6 = c4390i0.f52673g;
                    C4364L c4364l = c4390i0.f52677k;
                    C4390i0.m(s6);
                    s6.f52430i.d(c4364l.a(t9.f52436a), c4364l.e(bundle), t10);
                    Y(5, bundle);
                }
                bundle.remove(str);
                z5 = true;
            }
        }
    }

    public final void N(Parcelable[] parcelableArr, int i10) {
        Preconditions.checkNotNull(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i11 = 0;
            boolean z5 = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (A0(str) && !b0(str, AbstractC4420v0.f52870d) && (i11 = i11 + 1) > i10) {
                    if (!z5) {
                        C4390i0 c4390i0 = (C4390i0) this.f50144b;
                        S s6 = c4390i0.f52673g;
                        C4364L c4364l = c4390i0.f52677k;
                        C4390i0.m(s6);
                        s6.f52430i.d(c4364l.b(str), c4364l.e(bundle), Rh.C.t(new StringBuilder(String.valueOf(i10).length() + 60), "Param can't contain more than ", i10, " item-scoped custom parameters"));
                    }
                    Y(28, bundle);
                    bundle.remove(str);
                    z5 = true;
                }
            }
        }
    }

    public final void O(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                K1 k12 = ((C4390i0) this.f50144b).f52676j;
                C4390i0.k(k12);
                k12.S(str, bundle, bundle2.get(str));
            }
        }
    }

    public final void P(Bundle bundle, int i10, String str, Object obj) {
        if (Y(i10, bundle)) {
            ((C4390i0) this.f50144b).getClass();
            bundle.putString("_ev", I(40, str, true));
            if (obj != null) {
                Preconditions.checkNotNull(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    public final int Q(Object obj, String str) {
        return "_ldl".equals(str) ? F("user property referrer", str, a0(str), obj) : F("user property", str, a0(str), obj) ? 0 : 7;
    }

    public final Object R(Object obj, String str) {
        return "_ldl".equals(str) ? Z(a0(str), obj, true, false) : Z(a0(str), obj, false, false);
    }

    public final void S(String str, Bundle bundle, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            C4390i0 c4390i0 = (C4390i0) this.f50144b;
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52433l.d(c4390i0.f52677k.b(str), simpleName, "Not putting event parameter. Invalid value type. name, type");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long X() {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.K1.X():long");
    }

    public final Object Z(int i10, Object obj, boolean z5, boolean z6) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return I(i10, obj.toString(), z5);
        }
        if (!z6) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle g02 = g0((Bundle) parcelable);
                if (!g02.isEmpty()) {
                    arrayList.add(g02);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final int a0(String str) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if ("_ldl".equals(str)) {
            c4390i0.getClass();
            return 2048;
        }
        if ("_id".equals(str)) {
            c4390i0.getClass();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            c4390i0.getClass();
            return 100;
        }
        c4390i0.getClass();
        return 36;
    }

    public final boolean d0(String str) {
        B();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (Wrappers.packageManager(c4390i0.f52668b).checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.n.c(str, "Permission not granted");
        return false;
    }

    public final boolean f0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((C4390i0) this.f50144b).f52671e.F("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle g0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object K5 = K(bundle.get(str), str);
                if (K5 == null) {
                    C4390i0 c4390i0 = (C4390i0) this.f50144b;
                    S s6 = c4390i0.f52673g;
                    C4390i0.m(s6);
                    s6.f52433l.c(c4390i0.f52677k.b(str), "Param value can't be null");
                } else {
                    S(str, bundle2, K5);
                }
            }
        }
        return bundle2;
    }

    public final zzbh h0(String str, Bundle bundle, String str2, long j10, long j11, boolean z5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (H0(str) != 0) {
            C4390i0 c4390i0 = (C4390i0) this.f50144b;
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(c4390i0.f52677k.c(str), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle L10 = L(str, bundle2, CollectionUtils.listOf("_o"), true);
        if (z5) {
            L10 = g0(L10);
        }
        Preconditions.checkNotNull(L10);
        return new zzbh(str, new zzbf(L10), str2, j10, j11);
    }

    public final boolean i0(Context context, String str) {
        Signature[] signatureArr;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo(str, 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e10) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(e10, "Package name not found");
            return true;
        } catch (CertificateException e11) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.c(e11, "Error obtaining certificate");
            return true;
        }
    }

    public final boolean k0(int i10) {
        Boolean bool = ((C4390i0) this.f50144b).p().f52699f;
        if (l0() < i10 / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final int l0() {
        if (this.f52375i == null) {
            this.f52375i = Integer.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(((C4390i0) this.f50144b).f52668b) / 1000);
        }
        return this.f52375i.intValue();
    }

    public final void m0(Bundle bundle, long j10) {
        long j11 = bundle.getLong("_et");
        if (j11 != 0) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(Long.valueOf(j11), "Params already contained engagement");
        } else {
            j11 = 0;
        }
        bundle.putLong("_et", j10 + j11);
    }

    public final void n0(String str, InterfaceC2168f3 interfaceC2168f3) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            interfaceC2168f3.p0(bundle);
        } catch (RemoteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error returning string value to wrapper");
        }
    }

    public final void o0(InterfaceC2168f3 interfaceC2168f3, long j10) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j10);
        try {
            interfaceC2168f3.p0(bundle);
        } catch (RemoteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error returning long value to wrapper");
        }
    }

    public final void p0(InterfaceC2168f3 interfaceC2168f3, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i10);
        try {
            interfaceC2168f3.p0(bundle);
        } catch (RemoteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error returning int value to wrapper");
        }
    }

    public final void q0(InterfaceC2168f3 interfaceC2168f3, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            interfaceC2168f3.p0(bundle);
        } catch (RemoteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error returning byte array to wrapper");
        }
    }

    public final void r0(InterfaceC2168f3 interfaceC2168f3, boolean z5) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z5);
        try {
            interfaceC2168f3.p0(bundle);
        } catch (RemoteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error returning boolean value to wrapper");
        }
    }

    public final void s0(InterfaceC2168f3 interfaceC2168f3, Bundle bundle) {
        try {
            interfaceC2168f3.p0(bundle);
        } catch (RemoteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error returning bundle value to wrapper");
        }
    }

    public final void t0(InterfaceC2168f3 interfaceC2168f3, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            interfaceC2168f3.p0(bundle);
        } catch (RemoteException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error returning bundle list to wrapper");
        }
    }

    public final String x0() {
        byte[] bArr = new byte[16];
        z0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final long y0() {
        long andIncrement;
        long j10;
        AtomicLong atomicLong = this.f52371e;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f52371e;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long nextLong = new Random(System.nanoTime() ^ ((C4390i0) this.f50144b).f52678l.currentTimeMillis()).nextLong();
            int i10 = this.f52372f + 1;
            this.f52372f = i10;
            j10 = nextLong + i10;
        }
        return j10;
    }

    public final SecureRandom z0() {
        B();
        if (this.f52370d == null) {
            this.f52370d = new SecureRandom();
        }
        return this.f52370d;
    }
}
