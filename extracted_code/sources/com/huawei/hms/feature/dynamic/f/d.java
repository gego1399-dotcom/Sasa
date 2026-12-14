package com.huawei.hms.feature.dynamic.f;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.framework.common.ContainerUtils;
import j0.f;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* loaded from: classes4.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f34035a = "SignVerifier";

    /* renamed from: b, reason: collision with root package name */
    private static final String f34036b = "com.huawei.hms.fingerprint_signature";

    /* renamed from: c, reason: collision with root package name */
    private static final String f34037c = "com.huawei.hms.sign_certchain";

    /* renamed from: d, reason: collision with root package name */
    private static final String f34038d = "..";

    private static String a(PackageInfo packageInfo) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length == 0) {
            Logger.e(f34035a, "Failed to get application signature certificate fingerprint.");
            return null;
        }
        byte[] byteArray = signatureArr[0].toByteArray();
        if (byteArray == null || byteArray.length == 0) {
            return null;
        }
        return b.b(a(byteArray), true);
    }

    public static boolean b(Context context, String str) {
        String str2;
        if (context == null || TextUtils.isEmpty(str) || str.contains(f34038d)) {
            str2 = "The context is null or module path is invalid.";
        } else if (!a(str)) {
            str2 = "The module file is in wrong format.";
        } else {
            if (a(context, str)) {
                return true;
            }
            str2 = "check signature failed.";
        }
        Logger.e(f34035a, str2);
        return false;
    }

    private static boolean a(Context context, String str) {
        ApplicationInfo applicationInfo;
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 192);
        if (packageArchiveInfo == null || (applicationInfo = packageArchiveInfo.applicationInfo) == null) {
            Logger.e(f34035a, "PackageArchiveInfo is null.");
            return false;
        }
        String str2 = packageArchiveInfo.packageName;
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null) {
            Logger.e(f34035a, "Verify package " + str2 + " failed for metadata is null.");
            return false;
        }
        if (!bundle.containsKey(f34036b)) {
            Logger.e(f34035a, "Verify package " + str2 + " failed for no signer.");
            return false;
        }
        if (!bundle.containsKey(f34037c)) {
            Logger.e(f34035a, "Verify package " + str2 + " failed for no cert chain.");
            return false;
        }
        String a2 = a(packageArchiveInfo);
        if (TextUtils.isEmpty(a2)) {
            Logger.e(f34035a, "Get PackageSignature failed: null.");
            return false;
        }
        if (a(bundle.getString(f34036b), bundle.getString(f34037c), f.i(str2, ContainerUtils.FIELD_DELIMITER, a2))) {
            Logger.i(f34035a, "verify signature with cert chain success.");
            return true;
        }
        Logger.e(f34035a, "Check CertChain failed.");
        return false;
    }

    private static boolean a(String str) {
        String str2;
        try {
            new ZipFile(str).close();
            return true;
        } catch (ZipException unused) {
            str2 = "Check module file ZipException: not a valid zip.";
            Logger.w(f34035a, str2);
            return false;
        } catch (IOException unused2) {
            str2 = "Check module file IOException";
            Logger.w(f34035a, str2);
            return false;
        }
    }

    private static boolean a(String str, String str2, String str3) {
        String str4;
        byte[] bArr;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str4 = "Args is invalid.";
        } else {
            List<X509Certificate> b7 = e.b(str2);
            if (b7.size() == 0) {
                str4 = "CertChain is empty.";
            } else if (e.a(e.a(), b7)) {
                X509Certificate x509Certificate = b7.get(0);
                if (!e.a(x509Certificate, "Huawei CBG HMS Kit")) {
                    str4 = "CN is invalid";
                } else if (e.b(x509Certificate, "Huawei CBG Cloud Security Signer")) {
                    try {
                        bArr = str3.getBytes(Constants.ENCODING);
                    } catch (UnsupportedEncodingException e10) {
                        Logger.e(f34035a, "checkCertChain UnsupportedEncodingException:", e10);
                        bArr = null;
                    }
                    if (e.a(x509Certificate, bArr, a.a(str))) {
                        return true;
                    }
                    str4 = "signature is invalid: ";
                } else {
                    str4 = "OU is invalid";
                }
            } else {
                str4 = "failed to verify cert chain";
            }
        }
        Logger.e(f34035a, str4);
        return false;
    }

    private static byte[] a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            Logger.e(f34035a, "NoSuchAlgorithmException" + e10.getMessage());
            return new byte[0];
        }
    }
}
