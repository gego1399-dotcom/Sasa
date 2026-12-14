package com.huawei.hms.feature.dynamic.e;

import Rh.C;
import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.DynamicModule;

/* loaded from: classes4.dex */
public class d implements DynamicModule.VersionPolicy {

    /* renamed from: a, reason: collision with root package name */
    private static final String f34024a = "d";

    @Override // com.huawei.hms.feature.dynamic.DynamicModule.VersionPolicy
    public Bundle getModuleInfo(Context context, String str) throws DynamicModule.LoadingException {
        Bundle remoteModuleInfo = DynamicModule.getRemoteModuleInfo(context, str);
        Bundle localModuleInfo = DynamicModule.getLocalModuleInfo(context, str);
        String str2 = f34024a;
        StringBuilder v10 = C.v("The version of remote module ", str, ":");
        v10.append(remoteModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34000k));
        Logger.i(str2, v10.toString());
        Logger.i(str2, "The version of local module " + str + ":" + localModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34001l));
        if (remoteModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34000k) >= localModuleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34001l)) {
            Logger.i(str2, "Choose remote module info.");
            return remoteModuleInfo;
        }
        Logger.i(str2, "Choose local module info.");
        return localModuleInfo;
    }
}
