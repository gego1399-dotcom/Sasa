package io.sentry;

import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.Constants;
import com.checkout.components.wallet.BuildConfig;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.android.SystemUtils;
import io.sentry.SentryBaseEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class ProfilingTraceData implements P {

    /* renamed from: A, reason: collision with root package name */
    public final Map f47883A;

    /* renamed from: C, reason: collision with root package name */
    public ConcurrentHashMap f47885C;

    /* renamed from: a, reason: collision with root package name */
    public final File f47886a;

    /* renamed from: b, reason: collision with root package name */
    public final Callable f47887b;

    /* renamed from: c, reason: collision with root package name */
    public int f47888c;

    /* renamed from: e, reason: collision with root package name */
    public String f47890e;

    /* renamed from: f, reason: collision with root package name */
    public String f47891f;

    /* renamed from: g, reason: collision with root package name */
    public String f47892g;

    /* renamed from: h, reason: collision with root package name */
    public String f47893h;

    /* renamed from: i, reason: collision with root package name */
    public String f47894i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f47895j;

    /* renamed from: k, reason: collision with root package name */
    public String f47896k;
    public String m;
    public String n;

    /* renamed from: o, reason: collision with root package name */
    public String f47898o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f47899p;

    /* renamed from: q, reason: collision with root package name */
    public String f47900q;

    /* renamed from: r, reason: collision with root package name */
    public String f47901r;

    /* renamed from: s, reason: collision with root package name */
    public String f47902s;

    /* renamed from: t, reason: collision with root package name */
    public String f47903t;
    public String u;

    /* renamed from: v, reason: collision with root package name */
    public String f47904v;

    /* renamed from: w, reason: collision with root package name */
    public String f47905w;

    /* renamed from: x, reason: collision with root package name */
    public String f47906x;

    /* renamed from: y, reason: collision with root package name */
    public String f47907y;

    /* renamed from: z, reason: collision with root package name */
    public Date f47908z;

    /* renamed from: l, reason: collision with root package name */
    public List f47897l = new ArrayList();

    /* renamed from: B, reason: collision with root package name */
    public String f47884B = null;

    /* renamed from: d, reason: collision with root package name */
    public String f47889d = Locale.getDefault().toString();

    public ProfilingTraceData(File file, Date date, ArrayList arrayList, String str, String str2, String str3, String str4, int i10, String str5, Callable callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, Map map) {
        this.f47886a = file;
        this.f47908z = date;
        this.f47896k = str5;
        this.f47887b = callable;
        this.f47888c = i10;
        this.f47890e = str6 == null ? "" : str6;
        this.f47891f = str7 == null ? "" : str7;
        this.f47894i = str8 != null ? str8 : "";
        this.f47895j = bool != null ? bool.booleanValue() : false;
        this.m = str9 != null ? str9 : "0";
        this.f47892g = "";
        this.f47893h = BuildConfig.PLATFORM_TYPE;
        this.n = BuildConfig.PLATFORM_TYPE;
        this.f47898o = str10 != null ? str10 : "";
        this.f47899p = arrayList;
        this.f47900q = str.isEmpty() ? SystemUtils.UNKNOWN : str;
        this.f47901r = str4;
        this.f47902s = "";
        this.f47903t = str11 != null ? str11 : "";
        this.u = str2;
        this.f47904v = str3;
        this.f47905w = androidx.room.I.e1();
        this.f47906x = str12 != null ? str12 : AdjustConfig.ENVIRONMENT_PRODUCTION;
        this.f47907y = str13;
        if (!str13.equals(Constants.NORMAL) && !this.f47907y.equals("timeout") && !this.f47907y.equals("backgrounded")) {
            this.f47907y = Constants.NORMAL;
        }
        this.f47883A = map;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("android_api_level").I(iLogger, Integer.valueOf(this.f47888c));
        objectWriter.q("device_locale").I(iLogger, this.f47889d);
        objectWriter.q("device_manufacturer").u(this.f47890e);
        objectWriter.q("device_model").u(this.f47891f);
        objectWriter.q("device_os_build_number").u(this.f47892g);
        objectWriter.q("device_os_name").u(this.f47893h);
        objectWriter.q("device_os_version").u(this.f47894i);
        objectWriter.q("device_is_emulator").i(this.f47895j);
        objectWriter.q("architecture").I(iLogger, this.f47896k);
        objectWriter.q("device_cpu_frequencies").I(iLogger, this.f47897l);
        objectWriter.q("device_physical_memory_bytes").u(this.m);
        objectWriter.q(SentryBaseEvent.JsonKeys.PLATFORM).u(this.n);
        objectWriter.q("build_id").u(this.f47898o);
        objectWriter.q("transaction_name").u(this.f47900q);
        objectWriter.q("duration_ns").u(this.f47901r);
        objectWriter.q("version_name").u(this.f47903t);
        objectWriter.q("version_code").u(this.f47902s);
        ArrayList arrayList = this.f47899p;
        if (!arrayList.isEmpty()) {
            objectWriter.q("transactions").I(iLogger, arrayList);
        }
        objectWriter.q(CommonCode.MapKey.TRANSACTION_ID).u(this.u);
        objectWriter.q("trace_id").u(this.f47904v);
        objectWriter.q("profile_id").u(this.f47905w);
        objectWriter.q(SentryBaseEvent.JsonKeys.ENVIRONMENT).u(this.f47906x);
        objectWriter.q("truncation_reason").u(this.f47907y);
        if (this.f47884B != null) {
            objectWriter.q("sampled_profile").u(this.f47884B);
        }
        String w6 = objectWriter.w();
        objectWriter.A("");
        objectWriter.q("measurements").I(iLogger, this.f47883A);
        objectWriter.A(w6);
        objectWriter.q("timestamp").I(iLogger, this.f47908z);
        ConcurrentHashMap concurrentHashMap = this.f47885C;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                Rh.C.z(this.f47885C, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
