package com.incognia.internal;

import android.content.pm.InstallSourceInfo;

/* loaded from: classes.dex */
public final class YJ5 {
    public static fKw b(InstallSourceInfo installSourceInfo) {
        CnH cnH = CnH.f35271b;
        return new fKw(CnH.b(cnH, 33, 0, 2) ? Integer.valueOf(installSourceInfo.getPackageSource()) : null, installSourceInfo.getInstallingPackageName(), installSourceInfo.getInitiatingPackageName(), CnH.b(cnH, 34, 0, 2) ? installSourceInfo.getUpdateOwnerPackageName() : null);
    }
}
