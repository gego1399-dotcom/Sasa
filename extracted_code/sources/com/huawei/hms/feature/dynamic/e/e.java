package com.huawei.hms.feature.dynamic.e;

import Rh.C;
import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.DynamicModule;

/* loaded from: classes4.dex */
public class e implements DynamicModule.VersionPolicy {

    /* renamed from: a, reason: collision with root package name */
    private static final String f34025a = "e";

    @Override // com.huawei.hms.feature.dynamic.DynamicModule.VersionPolicy
    public Bundle getModuleInfo(Context context, String str) throws DynamicModule.LoadingException {
        Bundle remoteModuleInfo = DynamicModule.getRemoteModuleInfo(context, str);
        if (remoteModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34000k) > 0) {
            String str2 = f34025a;
            StringBuilder v10 = C.v("Prefer remote: The version of remote module ", str, ":");
            v10.append(remoteModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34000k));
            Logger.i(str2, v10.toString());
            return remoteModuleInfo;
        }
        Bundle localModuleInfo = DynamicModule.getLocalModuleInfo(context, str);
        if (localModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34001l) <= 0) {
            Logger.i(f34025a, "Cannot get module info in remote or local.");
            return new Bundle();
        }
        String str3 = f34025a;
        StringBuilder v11 = C.v("Choose local: The version of local module ", str, ":");
        v11.append(localModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34001l));
        Logger.i(str3, v11.toString());
        return localModuleInfo;
    }
}
