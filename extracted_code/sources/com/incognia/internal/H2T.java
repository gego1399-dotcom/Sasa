package com.incognia.internal;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Bundle;
import java.security.MessageDigest;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class H2T {
    public static r3 b(PackageInfo packageInfo, String str) {
        List k02;
        List list;
        String str2;
        Signature signature;
        Signature signature2;
        SigningInfo signingInfo;
        Signature[] signingCertificateHistory;
        CnH cnH = CnH.f35271b;
        long longVersionCode = CnH.b(cnH, 28, 0, 2) ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        String str3 = null;
        if (CnH.b(cnH, 28, 0, 2)) {
            signingInfo = packageInfo.signingInfo;
            if (signingInfo == null || !signingInfo.hasMultipleSigners()) {
                if (signingInfo != null && (signingCertificateHistory = signingInfo.getSigningCertificateHistory()) != null) {
                    k02 = ArraysKt.k0(signingCertificateHistory);
                    list = k02;
                }
                list = null;
            } else {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                if (apkContentsSigners != null) {
                    k02 = ArraysKt.k0(apkContentsSigners);
                    list = k02;
                }
                list = null;
            }
        } else {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr != null) {
                k02 = ArraysKt.k0(signatureArr);
                list = k02;
            }
            list = null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        long j10 = packageInfo.lastUpdateTime;
        long j11 = packageInfo.firstInstallTime;
        boolean z5 = (applicationInfo == null || (applicationInfo.flags & 1) == 0) ? false : true;
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        List k03 = serviceInfoArr != null ? ArraysKt.k0(serviceInfoArr) : null;
        ActivityInfo[] activityInfoArr = packageInfo.receivers;
        List k04 = activityInfoArr != null ? ArraysKt.k0(activityInfoArr) : null;
        String[] strArr = packageInfo.requestedPermissions;
        List k05 = strArr != null ? ArraysKt.k0(strArr) : null;
        Integer valueOf = applicationInfo != null ? Integer.valueOf(applicationInfo.targetSdkVersion) : null;
        String str4 = packageInfo.packageName;
        String str5 = packageInfo.versionName;
        Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
        String str6 = applicationInfo != null ? applicationInfo.publicSourceDir : null;
        Integer valueOf2 = applicationInfo != null ? Integer.valueOf(applicationInfo.icon) : null;
        ActivityInfo[] activityInfoArr2 = packageInfo.activities;
        List k06 = activityInfoArr2 != null ? ArraysKt.k0(activityInfoArr2) : null;
        if (list != null && (signature2 = (Signature) CollectionsKt.L(list)) != null) {
            try {
                byte[] byteArray = signature2.toByteArray();
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(byteArray);
                str2 = cT.f9(2, messageDigest.digest());
            } catch (Throwable unused) {
            }
            if (list != null && (signature = (Signature) CollectionsKt.L(list)) != null) {
                try {
                    byte[] byteArray2 = signature.toByteArray();
                    t9 t9Var = new t9();
                    t9Var.b(byteArray2);
                    str3 = cT.f9(2, t9Var.b());
                } catch (Throwable unused2) {
                }
            }
            return new r3(longVersionCode, j10, j11, z5, k03, k04, list, k05, valueOf, str4, str5, bundle, str6, valueOf2, str, k06, str2, str3);
        }
        str2 = null;
        if (list != null) {
            byte[] byteArray22 = signature.toByteArray();
            t9 t9Var2 = new t9();
            t9Var2.b(byteArray22);
            str3 = cT.f9(2, t9Var2.b());
        }
        return new r3(longVersionCode, j10, j11, z5, k03, k04, list, k05, valueOf, str4, str5, bundle, str6, valueOf2, str, k06, str2, str3);
    }
}
