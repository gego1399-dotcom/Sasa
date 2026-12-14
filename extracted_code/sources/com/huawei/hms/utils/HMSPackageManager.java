package com.huawei.hms.utils;

import Rh.C;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidException;
import android.util.Pair;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.common.HmsCheckedState;
import com.huawei.hms.common.PackageConstants;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import j0.f;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public class HMSPackageManager {

    /* renamed from: o, reason: collision with root package name */
    private static HMSPackageManager f35073o;

    /* renamed from: p, reason: collision with root package name */
    private static final Object f35074p = new Object();

    /* renamed from: q, reason: collision with root package name */
    private static final Object f35075q = new Object();

    /* renamed from: r, reason: collision with root package name */
    private static final Object f35076r = new Object();

    /* renamed from: s, reason: collision with root package name */
    private static final Map<String, String> f35077s;

    /* renamed from: a, reason: collision with root package name */
    private final Context f35078a;

    /* renamed from: b, reason: collision with root package name */
    private final PackageManagerHelper f35079b;

    /* renamed from: c, reason: collision with root package name */
    private String f35080c;

    /* renamed from: d, reason: collision with root package name */
    private String f35081d;

    /* renamed from: e, reason: collision with root package name */
    private int f35082e;

    /* renamed from: f, reason: collision with root package name */
    private String f35083f;

    /* renamed from: g, reason: collision with root package name */
    private String f35084g;

    /* renamed from: h, reason: collision with root package name */
    private String f35085h;

    /* renamed from: i, reason: collision with root package name */
    private String f35086i;

    /* renamed from: j, reason: collision with root package name */
    private int f35087j;

    /* renamed from: k, reason: collision with root package name */
    private int f35088k;

    /* renamed from: l, reason: collision with root package name */
    private long f35089l;
    private boolean m;
    private int n;

    public static class PackagePriorityInfo implements Comparable<PackagePriorityInfo> {

        /* renamed from: a, reason: collision with root package name */
        private String f35090a;

        /* renamed from: b, reason: collision with root package name */
        private String f35091b;

        /* renamed from: c, reason: collision with root package name */
        private String f35092c;

        /* renamed from: d, reason: collision with root package name */
        private String f35093d;

        /* renamed from: e, reason: collision with root package name */
        private String f35094e;

        /* renamed from: f, reason: collision with root package name */
        private Long f35095f;

        public PackagePriorityInfo(String str, String str2, String str3, String str4, String str5, long j10) {
            this.f35090a = str;
            this.f35091b = str2;
            this.f35092c = str3;
            this.f35093d = str4;
            this.f35094e = str5;
            this.f35095f = Long.valueOf(j10);
        }

        @Override // java.lang.Comparable
        public int compareTo(PackagePriorityInfo packagePriorityInfo) {
            return TextUtils.equals(this.f35094e, packagePriorityInfo.f35094e) ? this.f35095f.compareTo(packagePriorityInfo.f35095f) : this.f35094e.compareTo(packagePriorityInfo.f35094e);
        }
    }

    public class a implements Comparator<ResolveInfo> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
            String str = resolveInfo.serviceInfo.applicationInfo.packageName;
            String str2 = resolveInfo2.serviceInfo.applicationInfo.packageName;
            if (HMSPackageManager.f35077s.containsKey(str) && HMSPackageManager.f35077s.containsKey(str2)) {
                return str.compareTo(str2);
            }
            if (HMSPackageManager.f35077s.containsKey(str)) {
                return -1;
            }
            return HMSPackageManager.f35077s.containsKey(str2) ? 1 : 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HMSLog.i("HMSPackageManager", "enter asyncOnceCheckMDMState");
            try {
                List<ResolveInfo> queryIntentServices = HMSPackageManager.this.f35078a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
                if (queryIntentServices == null || queryIntentServices.size() == 0) {
                    return;
                }
                Iterator<ResolveInfo> it = queryIntentServices.iterator();
                while (it.hasNext()) {
                    if ("com.huawei.hwid".equals(it.next().serviceInfo.applicationInfo.packageName)) {
                        HMSPackageManager.this.d();
                    }
                }
                HMSLog.i("HMSPackageManager", "quit asyncOnceCheckMDMState");
            } catch (Exception e10) {
                C.y(e10, new StringBuilder("asyncOnceCheckMDMState query hms action failed. "), "HMSPackageManager");
            }
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f35077s = hashMap;
        hashMap.put("com.huawei.hwid", "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05");
        hashMap.put("com.huawei.hwid.tv", "3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C");
    }

    private HMSPackageManager(Context context) {
        this.f35078a = context;
        this.f35079b = new PackageManagerHelper(context);
    }

    private boolean c(String str, String str2) {
        return Objects.equals(str2, this.f35079b.getPackageSigningCertificate(str)) || Objects.equals(str2, this.f35079b.getPackageSignature(str));
    }

    private Pair<String, String> d(String str, String str2) {
        if (!f35077s.containsKey(str) || !PackageConstants.SERVICES_SIGNATURE_V3.equalsIgnoreCase(str2)) {
            return null;
        }
        this.n = 3;
        return new Pair<>(str, str2);
    }

    private void e(String str) {
        if (SystemUtils.isHuawei() || SystemUtils.isSystemApp(this.f35078a, str) || Build.VERSION.SDK_INT < 28 || b(str)) {
            AgHmsUpdateState.getInstance().setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
        }
    }

    private void f() {
        synchronized (f35075q) {
            this.f35080c = null;
            this.f35081d = null;
            this.f35082e = 0;
        }
    }

    private Pair<String, String> g() {
        try {
            List<ResolveInfo> queryIntentServices = this.f35078a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
            if (queryIntentServices == null || queryIntentServices.size() == 0) {
                HMSLog.e("HMSPackageManager", "query hms action, resolveInfoList is null or empty.");
                return null;
            }
            a(queryIntentServices);
            for (ResolveInfo resolveInfo : queryIntentServices) {
                String str = resolveInfo.serviceInfo.applicationInfo.packageName;
                String packageSigningCertificate = this.f35079b.getPackageSigningCertificate(str);
                String packageSignature = this.f35079b.getPackageSignature(str);
                Pair<String, String> d7 = d(str, packageSigningCertificate);
                if (d7 != null) {
                    HMSLog.i("HMSPackageManager", "signature V3 check success");
                    return d7;
                }
                Pair<String, String> a2 = a(resolveInfo.serviceInfo.metaData, str, packageSigningCertificate, packageSignature);
                if (a2 != null) {
                    HMSLog.i("HMSPackageManager", "DSS signature check success");
                    return a2;
                }
                Pair<String, String> a10 = a(str, packageSignature);
                if (a10 != null) {
                    HMSLog.i("HMSPackageManager", "signature V2 check success");
                    return a10;
                }
            }
            return null;
        } catch (Exception e10) {
            C.y(e10, new StringBuilder("getHmsPackageName query hms action failed. "), "HMSPackageManager");
            return null;
        }
    }

    public static HMSPackageManager getInstance(Context context) {
        synchronized (f35074p) {
            try {
                if (f35073o == null && context != null) {
                    if (context.getApplicationContext() != null) {
                        f35073o = new HMSPackageManager(context.getApplicationContext());
                    } else {
                        f35073o = new HMSPackageManager(context);
                    }
                    f35073o.k();
                    f35073o.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f35073o;
    }

    private Pair<String, String> h() {
        Pair<String, String> g8 = g();
        if (g8 != null) {
            HMSLog.i("HMSPackageManager", "aidlService pkgName: " + ((String) g8.first));
            this.f35085h = "com.huawei.hms.core.aidlservice";
            this.f35086i = null;
            return g8;
        }
        ArrayList<PackagePriorityInfo> i10 = i();
        if (i10 == null) {
            HMSLog.e("HMSPackageManager", "PackagePriorityInfo list is null");
            return null;
        }
        Iterator<PackagePriorityInfo> it = i10.iterator();
        while (it.hasNext()) {
            PackagePriorityInfo next = it.next();
            String str = next.f35090a;
            String str2 = next.f35091b;
            String str3 = next.f35092c;
            String str4 = next.f35093d;
            String packageSignature = this.f35079b.getPackageSignature(str);
            if (a(str + ContainerUtils.FIELD_DELIMITER + packageSignature + ContainerUtils.FIELD_DELIMITER + str2, str3, str4)) {
                StringBuilder p10 = f.p("result: ", str, ", ", str2, ", ");
                p10.append(next.f35095f);
                HMSLog.i("HMSPackageManager", p10.toString());
                this.f35085h = PackageConstants.GENERAL_SERVICES_ACTION;
                d(str2);
                return new Pair<>(str, packageSignature);
            }
        }
        return null;
    }

    private ArrayList<PackagePriorityInfo> i() {
        try {
            List<ResolveInfo> queryIntentServices = this.f35078a.getPackageManager().queryIntentServices(new Intent(PackageConstants.GENERAL_SERVICES_ACTION), 128);
            if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                HMSLog.e("HMSPackageManager", "query aglite action, resolveInfoList is null or empty");
                return null;
            }
            ArrayList<PackagePriorityInfo> arrayList = new ArrayList<>();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                String str = resolveInfo.serviceInfo.applicationInfo.packageName;
                long packageFirstInstallTime = this.f35079b.getPackageFirstInstallTime(str);
                Bundle bundle = resolveInfo.serviceInfo.metaData;
                if (bundle == null) {
                    HMSLog.e("HMSPackageManager", "package " + str + " get metaData is null");
                } else {
                    String a2 = a(bundle, "hms_app_checker_config");
                    String a10 = a(a2);
                    if (TextUtils.isEmpty(a10)) {
                        HMSLog.i("HMSPackageManager", "get priority fail. hmsCheckerCfg: " + a2);
                    } else {
                        String a11 = a(bundle, "hms_app_signer_v2");
                        if (TextUtils.isEmpty(a11)) {
                            HMSLog.i("HMSPackageManager", "get signerV2 fail.");
                        } else {
                            String a12 = a(bundle, "hms_app_cert_chain");
                            if (TextUtils.isEmpty(a12)) {
                                HMSLog.i("HMSPackageManager", "get certChain fail.");
                            } else {
                                StringBuilder p10 = f.p("add: ", str, ", ", a2, ", ");
                                p10.append(packageFirstInstallTime);
                                HMSLog.i("HMSPackageManager", p10.toString());
                                arrayList.add(new PackagePriorityInfo(str, a2, a11, a12, a10, packageFirstInstallTime));
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList);
            return arrayList;
        } catch (Exception e10) {
            C.y(e10, new StringBuilder("query aglite action failed. "), "HMSPackageManager");
            return null;
        }
    }

    private void j() {
        synchronized (f35075q) {
            try {
                Pair<String, String> g8 = g();
                if (g8 == null) {
                    HMSLog.e("HMSPackageManager", "<initHmsPackageInfo> Failed to find HMS apk");
                    f();
                    return;
                }
                String str = (String) g8.first;
                this.f35080c = str;
                this.f35081d = (String) g8.second;
                this.f35082e = this.f35079b.getPackageVersionCode(str);
                HMSLog.i("HMSPackageManager", "<initHmsPackageInfo> Succeed to find HMS apk: " + this.f35080c + " version: " + this.f35082e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void k() {
        synchronized (f35075q) {
            try {
                Pair<String, String> h6 = h();
                if (h6 == null) {
                    HMSLog.e("HMSPackageManager", "<initHmsPackageInfoForMultiService> Failed to find HMS apk");
                    e();
                    AgHmsUpdateState.getInstance().setCheckedState(HmsCheckedState.NOT_NEED_UPDATE);
                    return;
                }
                this.f35083f = (String) h6.first;
                this.f35084g = (String) h6.second;
                this.f35087j = this.f35079b.getPackageVersionCode(getHMSPackageNameForMultiService());
                e(this.f35083f);
                HMSLog.i("HMSPackageManager", "<initHmsPackageInfoForMultiService> Succeed to find HMS apk: " + this.f35083f + " version: " + this.f35087j);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean l() {
        Bundle bundle;
        PackageManager packageManager = this.f35078a.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to get 'PackageManager' instance.");
            return true;
        }
        try {
        } catch (AndroidException unused) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.");
        } catch (RuntimeException e10) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.", e10);
        }
        if (TextUtils.isEmpty(this.f35085h) || (!this.f35085h.equals(PackageConstants.GENERAL_SERVICES_ACTION) && !this.f35085h.equals(PackageConstants.INTERNAL_SERVICES_ACTION))) {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(getHMSPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("com.huawei.hms.kit.api_level:hmscore") && (getHmsVersionCode() >= 50000000 || getHmsVersionCode() <= 19999999)) {
                HMSLog.i("HMSPackageManager", "MinApkVersion is disabled.");
                return false;
            }
            return true;
        }
        HMSLog.i("HMSPackageManager", "action = " + this.f35085h + " exist");
        return false;
    }

    public String getHMSFingerprint() {
        String str = this.f35081d;
        return str == null ? "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05" : str;
    }

    public String getHMSPackageName() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageName");
        refresh();
        String str = this.f35080c;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f35079b.getPackageStates(str))) {
                HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                j();
            }
            String str2 = this.f35080c;
            if (str2 != null) {
                return str2;
            }
        }
        HMSLog.i("HMSPackageManager", "return default packageName: com.huawei.hwid");
        return "com.huawei.hwid";
    }

    public String getHMSPackageNameForMultiService() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageNameForMultiService");
        refreshForMultiService();
        String str = this.f35083f;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f35079b.getPackageStates(str))) {
                HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                k();
            }
            String str2 = this.f35083f;
            if (str2 != null) {
                return str2;
            }
        }
        HMSLog.i("HMSPackageManager", "return default packageName: com.huawei.hwid");
        return "com.huawei.hwid";
    }

    public PackageManagerHelper.PackageStates getHMSPackageStates() {
        synchronized (f35074p) {
            try {
                refresh();
                PackageManagerHelper.PackageStates packageStates = this.f35079b.getPackageStates(this.f35080c);
                PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
                if (packageStates == packageStates2) {
                    f();
                    return packageStates2;
                }
                if ("com.huawei.hwid".equals(this.f35080c) && d() == 1) {
                    return PackageManagerHelper.PackageStates.SPOOF;
                }
                return (packageStates != PackageManagerHelper.PackageStates.ENABLED || c(this.f35080c, this.f35081d)) ? packageStates : packageStates2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public PackageManagerHelper.PackageStates getHMSPackageStatesForMultiService() {
        synchronized (f35074p) {
            try {
                refreshForMultiService();
                PackageManagerHelper.PackageStates packageStates = this.f35079b.getPackageStates(this.f35083f);
                PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
                if (packageStates == packageStates2) {
                    e();
                    return packageStates2;
                }
                if ("com.huawei.hwid".equals(this.f35083f) && d() == 1) {
                    return PackageManagerHelper.PackageStates.SPOOF;
                }
                return (packageStates != PackageManagerHelper.PackageStates.ENABLED || c(this.f35083f, this.f35084g)) ? packageStates : packageStates2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int getHmsMultiServiceVersion() {
        return this.f35079b.getPackageVersionCode(getHMSPackageNameForMultiService());
    }

    public int getHmsVersionCode() {
        return this.f35079b.getPackageVersionCode(getHMSPackageName());
    }

    public String getInnerServiceAction() {
        return PackageConstants.INTERNAL_SERVICES_ACTION;
    }

    public String getServiceAction() {
        return !TextUtils.isEmpty(this.f35085h) ? this.f35085h : "com.huawei.hms.core.aidlservice";
    }

    public boolean hmsVerHigherThan(int i10) {
        if (this.f35082e >= i10 || !l()) {
            return true;
        }
        int packageVersionCode = this.f35079b.getPackageVersionCode(getHMSPackageName());
        this.f35082e = packageVersionCode;
        return packageVersionCode >= i10;
    }

    public boolean isApkNeedUpdate(int i10) {
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", target version requirements: " + i10);
        return hmsVersionCode < i10;
    }

    public boolean isApkUpdateNecessary(int i10) {
        if (isUpdateHmsForThirdPartyDevice()) {
            return true;
        }
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", minimum version requirements: " + i10);
        return l() && hmsVersionCode < i10;
    }

    public boolean isUpdateHmsForThirdPartyDevice() {
        return "com.huawei.hwid".equals(this.f35083f) && AgHmsUpdateState.getInstance().isUpdateHms();
    }

    public boolean isUseOldCertificate() {
        return this.m;
    }

    public void refresh() {
        if (TextUtils.isEmpty(this.f35080c) || TextUtils.isEmpty(this.f35081d)) {
            j();
        }
        c(this.f35080c);
    }

    public void refreshForMultiService() {
        if (TextUtils.isEmpty(this.f35083f) || TextUtils.isEmpty(this.f35084g)) {
            k();
        }
        c(this.f35083f);
    }

    public void resetMultiServiceState() {
        e();
    }

    public void setUseOldCertificate(boolean z5) {
        this.m = z5;
    }

    private boolean b(String str) {
        return !"com.huawei.hwid".equals(str) || this.n == 3;
    }

    private void a(List<ResolveInfo> list) {
        if (list.size() <= 1) {
            return;
        }
        Collections.sort(list, new a());
    }

    private boolean b(String str, String str2) {
        Map<String, String> map = f35077s;
        return map.containsKey(str) && map.get(str).equalsIgnoreCase(str2);
    }

    private void c(String str) {
        if ("com.huawei.hwid".equals(str) && AgHmsUpdateState.getInstance().isUpdateHms() && this.f35079b.getPackageVersionCode(str) >= AgHmsUpdateState.getInstance().getTargetVersionCode()) {
            AgHmsUpdateState.getInstance().resetUpdateState();
            HMSLog.i("HMSPackageManager", "refresh update state for HMS V3");
        }
    }

    private Pair<String, String> a(Bundle bundle, String str, String str2, String str3) {
        String str4;
        if (bundle == null) {
            HMSLog.e("HMSPackageManager", "DSS check: " + str + " for metadata is null");
            return null;
        }
        this.n = 2;
        if (a(bundle, str, str2)) {
            HMSLog.i("HMSPackageManager", "support DSS V3 check");
            str3 = str2;
            str4 = "hms_app_signer_v3";
        } else {
            str4 = "hms_app_signer";
        }
        if (!bundle.containsKey(str4)) {
            HMSLog.e("HMSPackageManager", "skip package " + str + " for no " + str4);
            return null;
        }
        if (bundle.containsKey("hms_app_cert_chain")) {
            if (!a(f.i(str, ContainerUtils.FIELD_DELIMITER, str3), bundle.getString(str4), bundle.getString("hms_app_cert_chain"))) {
                HMSLog.e("HMSPackageManager", "checkSigner failed");
                return null;
            }
            if (str4.equals("hms_app_signer_v3")) {
                this.n = 3;
            }
            return new Pair<>(str, str3);
        }
        HMSLog.e("HMSPackageManager", "skip package " + str + " for no cert chain");
        return null;
    }

    private void b() {
        new Thread(new b(), "Thread-asyncOnceCheckMDMState").start();
    }

    private void d(String str) {
        String a2 = a(str);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        this.f35086i = a2.substring(9);
    }

    private void e() {
        synchronized (f35075q) {
            this.f35083f = null;
            this.f35084g = null;
            this.f35085h = null;
            this.f35086i = null;
            this.f35087j = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        synchronized (f35076r) {
            try {
                HMSLog.i("HMSPackageManager", "enter checkHmsIsSpoof");
                long packageFirstInstallTime = this.f35079b.getPackageFirstInstallTime("com.huawei.hwid");
                if (this.f35088k != 3 && this.f35089l == packageFirstInstallTime) {
                    HMSLog.i("HMSPackageManager", "quit checkHmsIsSpoof cached state: " + a(this.f35088k));
                    return this.f35088k;
                }
                this.f35088k = c() ? 2 : 1;
                this.f35089l = this.f35079b.getPackageFirstInstallTime("com.huawei.hwid");
                HMSLog.i("HMSPackageManager", "quit checkHmsIsSpoof state: " + a(this.f35088k));
                return this.f35088k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean c() {
        String hmsPath = ReadApkFileUtil.getHmsPath(this.f35078a);
        if (hmsPath == null) {
            HMSLog.i("HMSPackageManager", "hmsPath is null!");
            return false;
        }
        if (!ReadApkFileUtil.isCertFound(hmsPath)) {
            HMSLog.i("HMSPackageManager", "NO huawer.cer in HMS!");
            return false;
        }
        if (!ReadApkFileUtil.checkSignature()) {
            HMSLog.i("HMSPackageManager", "checkSignature fail!");
            return false;
        }
        if (ReadApkFileUtil.verifyApkHash(hmsPath)) {
            return true;
        }
        HMSLog.i("HMSPackageManager", "verifyApkHash fail!");
        return false;
    }

    private Pair<String, String> a(String str, String str2) {
        if (b(str, str2)) {
            return new Pair<>(str, str2);
        }
        HMSLog.w("HMSPackageManager", "check sign fail: " + str + "_" + str2);
        return null;
    }

    private boolean a(Bundle bundle, String str, String str2) {
        return bundle.containsKey("hms_app_signer_v3") && !b(str, str2) && Build.VERSION.SDK_INT >= 28;
    }

    private String a(Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            HMSLog.e("HMSPackageManager", "no " + str + " in metaData");
            return null;
        }
        return bundle.getString(str);
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf("priority=");
        if (indexOf == -1) {
            HMSLog.e("HMSPackageManager", "get indexOfIdentifier -1");
            return null;
        }
        int indexOf2 = str.indexOf(",", indexOf);
        if (indexOf2 == -1) {
            indexOf2 = str.length();
        }
        return str.substring(indexOf, indexOf2);
    }

    private boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            List<X509Certificate> b7 = com.huawei.hms.device.a.b(str3);
            if (b7.size() == 0) {
                HMSLog.e("HMSPackageManager", "certChain is empty");
                return false;
            }
            if (!com.huawei.hms.device.a.a(com.huawei.hms.device.a.a(this.f35078a), b7)) {
                HMSLog.e("HMSPackageManager", "failed to verify cert chain");
                return false;
            }
            X509Certificate x509Certificate = b7.get(b7.size() - 1);
            if (!com.huawei.hms.device.a.a(x509Certificate, "Huawei CBG HMS")) {
                HMSLog.e("HMSPackageManager", "CN is invalid");
                return false;
            }
            if (!com.huawei.hms.device.a.b(x509Certificate, "Huawei CBG Cloud Security Signer")) {
                HMSLog.e("HMSPackageManager", "OU is invalid");
                return false;
            }
            if (com.huawei.hms.device.a.a(x509Certificate, str, str2)) {
                return true;
            }
            HMSLog.e("HMSPackageManager", "signature is invalid: " + str);
            return false;
        }
        HMSLog.e("HMSPackageManager", "args is invalid");
        return false;
    }

    private static String a(int i10) {
        if (i10 == 1) {
            return "SPOOFED";
        }
        if (i10 == 2) {
            return "SUCCESS";
        }
        if (i10 == 3) {
            return "UNCHECKED";
        }
        HMSLog.e("HMSPackageManager", "invalid checkMDM state: " + i10);
        return "";
    }
}
