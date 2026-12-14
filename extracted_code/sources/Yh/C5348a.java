package yh;

import Oh.b;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lyh/a;", "Lio/flutter/plugin/common/d;", "LOh/b;", "<init>", "()V", "package_info_plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: yh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5348a implements d, b {

    /* renamed from: a, reason: collision with root package name */
    public Context f58531a;

    /* renamed from: b, reason: collision with root package name */
    public MethodChannel f58532b;

    public static String b(byte[] bArr) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        Intrinsics.checkNotNull(digest);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[digest.length * 2];
        int length = digest.length;
        for (int i10 = 0; i10 < length; i10++) {
            byte b7 = digest[i10];
            int i11 = i10 * 2;
            cArr2[i11] = cArr[(b7 & 255) >>> 4];
            cArr2[i11 + 1] = cArr[b7 & 15];
        }
        return new String(cArr2);
    }

    public final String a(PackageManager packageManager) {
        SigningInfo signingInfo;
        try {
            if (Build.VERSION.SDK_INT < 28) {
                Context context = this.f58531a;
                Intrinsics.checkNotNull(context);
                Signature[] signatureArr = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr != null && signatureArr.length != 0 && ArraysKt.H(signatureArr) != null) {
                    byte[] byteArray = ((Signature) ArraysKt.H(signatureArr)).toByteArray();
                    Intrinsics.c(byteArray, "toByteArray(...)");
                    return b(byteArray);
                }
                return null;
            }
            Context context2 = this.f58531a;
            Intrinsics.checkNotNull(context2);
            signingInfo = packageManager.getPackageInfo(context2.getPackageName(), 134217728).signingInfo;
            if (signingInfo == null) {
                return null;
            }
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                Intrinsics.c(apkContentsSigners, "getApkContentsSigners(...)");
                byte[] byteArray2 = ((Signature) ArraysKt.H(apkContentsSigners)).toByteArray();
                Intrinsics.c(byteArray2, "toByteArray(...)");
                return b(byteArray2);
            }
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            Intrinsics.c(signingCertificateHistory, "getSigningCertificateHistory(...)");
            byte[] byteArray3 = ((Signature) ArraysKt.H(signingCertificateHistory)).toByteArray();
            Intrinsics.c(byteArray3, "toByteArray(...)");
            return b(byteArray3);
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f58531a = binding.f47276a;
        MethodChannel methodChannel = new MethodChannel(binding.f47278c, "dev.fluttercommunity.plus/package_info");
        this.f58532b = methodChannel;
        Intrinsics.checkNotNull(methodChannel);
        methodChannel.b(this);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f58531a = null;
        MethodChannel methodChannel = this.f58532b;
        Intrinsics.checkNotNull(methodChannel);
        methodChannel.b(null);
        this.f58532b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098 A[Catch: NameNotFoundException -> 0x0070, TryCatch #0 {NameNotFoundException -> 0x0070, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0045, B:8:0x0052, B:11:0x0063, B:13:0x0069, B:16:0x0073, B:19:0x008c, B:21:0x0098, B:22:0x00a0, B:24:0x00a9, B:26:0x00b0, B:27:0x00b5, B:30:0x009d, B:33:0x004e, B:34:0x00ce), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9 A[Catch: NameNotFoundException -> 0x0070, TryCatch #0 {NameNotFoundException -> 0x0070, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0045, B:8:0x0052, B:11:0x0063, B:13:0x0069, B:16:0x0073, B:19:0x008c, B:21:0x0098, B:22:0x00a0, B:24:0x00a9, B:26:0x00b0, B:27:0x00b5, B:30:0x009d, B:33:0x004e, B:34:0x00ce), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0 A[Catch: NameNotFoundException -> 0x0070, TryCatch #0 {NameNotFoundException -> 0x0070, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0045, B:8:0x0052, B:11:0x0063, B:13:0x0069, B:16:0x0073, B:19:0x008c, B:21:0x0098, B:22:0x00a0, B:24:0x00a9, B:26:0x00b0, B:27:0x00b5, B:30:0x009d, B:33:0x004e, B:34:0x00ce), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d A[Catch: NameNotFoundException -> 0x0070, TryCatch #0 {NameNotFoundException -> 0x0070, blocks: (B:3:0x0005, B:5:0x000f, B:7:0x0045, B:8:0x0052, B:11:0x0063, B:13:0x0069, B:16:0x0073, B:19:0x008c, B:21:0x0098, B:22:0x00a0, B:24:0x00a9, B:26:0x00b0, B:27:0x00b5, B:30:0x009d, B:33:0x004e, B:34:0x00ce), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r13, io.flutter.plugin.common.MethodChannel.Result r14) {
        /*
            r12 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.Intrinsics.d(r13, r0)
            java.lang.String r13 = r13.f47337a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r0 = "getAll"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r13 == 0) goto Lce
            android.content.Context r13 = r12.f58531a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.pm.PackageManager r13 = r13.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.Context r0 = r12.f58531a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r0 = r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r1 = 0
            android.content.pm.PackageInfo r0 = r13.getPackageInfo(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r1 = r12.a(r13)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.Context r2 = r12.f58531a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            android.content.Context r3 = r12.f58531a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r3 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r5 = 30
            if (r4 < r5) goto L4e
            android.content.pm.InstallSourceInfo r2 = r2.getInstallSourceInfo(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r2 = r2.getInitiatingPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            goto L52
        L4e:
            java.lang.String r2 = r2.getInstallerPackageName(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
        L52:
            long r5 = r0.firstInstallTime     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            long r7 = r0.lastUpdateTime     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.util.HashMap r3 = new java.util.HashMap     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r3.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r9 = "appName"
            android.content.pm.ApplicationInfo r10 = r0.applicationInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r11 = ""
            if (r10 == 0) goto L72
            java.lang.CharSequence r13 = r10.loadLabel(r13)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r13 == 0) goto L72
            java.lang.String r13 = r13.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r13 != 0) goto L73
            goto L72
        L70:
            r13 = move-exception
            goto Ld5
        L72:
            r13 = r11
        L73:
            r3.put(r9, r13)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r13 = "packageName"
            android.content.Context r9 = r12.f58531a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r9 = r9.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r3.put(r13, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r13 = "version"
            java.lang.String r9 = r0.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r9 != 0) goto L8b
            goto L8c
        L8b:
            r11 = r9
        L8c:
            r3.put(r13, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r13 = "buildNumber"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r9 = 28
            if (r4 < r9) goto L9d
            long r9 = r0.getLongVersionCode()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            goto La0
        L9d:
            int r0 = r0.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            long r9 = (long) r0     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
        La0:
            java.lang.String r0 = java.lang.String.valueOf(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r3.put(r13, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r1 == 0) goto Lae
            java.lang.String r13 = "buildSignature"
            r3.put(r13, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
        Lae:
            if (r2 == 0) goto Lb5
            java.lang.String r13 = "installerStore"
            r3.put(r13, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
        Lb5:
            java.lang.String r13 = "installTime"
            java.lang.String r0 = java.lang.String.valueOf(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r3.put(r13, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            java.lang.String r13 = "updateTime"
            java.lang.String r0 = java.lang.String.valueOf(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r3.put(r13, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r13 = r14
            io.flutter.plugin.common.a r13 = (io.flutter.plugin.common.a) r13     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r13.success(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            return
        Lce:
            r13 = r14
            io.flutter.plugin.common.a r13 = (io.flutter.plugin.common.a) r13     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r13.notImplemented()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            return
        Ld5:
            java.lang.String r13 = r13.getMessage()
            r0 = 0
            io.flutter.plugin.common.a r14 = (io.flutter.plugin.common.a) r14
            java.lang.String r1 = "Name not found"
            r14.error(r1, r13, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.C5348a.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
