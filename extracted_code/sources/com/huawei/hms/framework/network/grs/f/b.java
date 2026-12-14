package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.AssetsUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private static final Map<String, b> f34098b = new ConcurrentHashMap(16);

    /* renamed from: c, reason: collision with root package name */
    private static final Object f34099c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private a f34100a;

    public b(Context context, boolean z5) {
        a(context, z5);
        f34098b.put(context.getPackageName(), this);
    }

    public static b a(String str) {
        return f34098b.get(str);
    }

    public Set<String> b() {
        return this.f34100a.b();
    }

    public com.huawei.hms.framework.network.grs.local.model.a a() {
        return this.f34100a.a();
    }

    public String a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z5) {
        String a2;
        synchronized (f34099c) {
            a2 = this.f34100a.a(context, aVar, grsBaseInfo, str, str2, z5);
        }
        return a2;
    }

    public Map<String, String> a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, boolean z5) {
        Map<String, String> a2;
        synchronized (f34099c) {
            a2 = this.f34100a.a(context, aVar, grsBaseInfo, str, z5);
        }
        return a2;
    }

    private void a(Context context, boolean z5) {
        long currentTimeMillis;
        String[] split;
        StringBuilder sb2;
        long currentTimeMillis2 = System.currentTimeMillis();
        String a2 = com.huawei.hms.framework.network.grs.h.c.a("grs_route_config_files_list.txt", context);
        Logger.i("LocalManagerProxy", "Io.getConfigContent timeCost:" + (System.currentTimeMillis() - currentTimeMillis2));
        Logger.i("LocalManagerProxy", "initLocalManager configFileListContent:" + a2);
        if (TextUtils.isEmpty(a2)) {
            Logger.i("LocalManagerProxy", "Get config files list by AssetsManager");
            currentTimeMillis = System.currentTimeMillis();
            split = AssetsUtil.list(context, GrsApp.getInstance().getBrand(""));
            sb2 = new StringBuilder("list timeCost:");
        } else {
            currentTimeMillis = System.currentTimeMillis();
            Logger.i("LocalManagerProxy", "Get config files list use configFileListContent: " + a2);
            split = a2.split("#");
            sb2 = new StringBuilder("list timeCost:");
        }
        sb2.append(System.currentTimeMillis() - currentTimeMillis);
        Logger.i("LocalManagerProxy", sb2.toString());
        List<String> arrayList = split == null ? new ArrayList<>() : Arrays.asList(split);
        String appConfigName = GrsApp.getInstance().getAppConfigName();
        Logger.i("LocalManagerProxy", "appConfigName is: " + appConfigName);
        Logger.i("LocalManagerProxy", "contains APP_20_CONFIG_FILE_NAME: " + arrayList.contains("grs_app_global_route_config.json"));
        this.f34100a = new d(false, z5);
        if (arrayList.contains("grs_app_global_route_config.json") || !TextUtils.isEmpty(appConfigName)) {
            this.f34100a = new d(context, appConfigName, z5);
        }
        if (!this.f34100a.c() && arrayList.contains("grs_sdk_global_route_config.json")) {
            this.f34100a = new c(context, z5);
        }
        this.f34100a.a(context, arrayList);
        StringBuilder sb3 = new StringBuilder("on initLocalManager finish, check appGrs: ");
        sb3.append(this.f34100a.f34093a == null);
        Logger.i("LocalManagerProxy", sb3.toString());
    }
}
