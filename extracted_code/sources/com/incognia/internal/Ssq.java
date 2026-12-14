package com.incognia.internal;

import Sd.a;
import android.content.Context;
import android.content.pm.ApkChecksum;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.incognia.internal.Ssq;
import com.incognia.internal.toy;
import java.security.cert.Certificate;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class Ssq {

    /* renamed from: R, reason: collision with root package name */
    public static final String f36417R = (String) wGk.mU4.getValue();

    /* renamed from: J, reason: collision with root package name */
    public r3 f36418J;
    public fKw PqK;

    /* renamed from: V, reason: collision with root package name */
    public Signature f36419V;

    /* renamed from: W, reason: collision with root package name */
    public final PackageManager f36420W;

    /* renamed from: b, reason: collision with root package name */
    public final XMI f36421b;

    /* renamed from: f9, reason: collision with root package name */
    public final boolean f36422f9;
    public final String olU;
    public final H2T sVU = new H2T();
    public final YJ5 gmP = new YJ5();

    public Ssq(Context context, vY vYVar, XMI xmi) {
        this.f36421b = xmi;
        this.f36420W = context.getPackageManager();
        this.f36422f9 = vYVar.sVU;
        this.olU = context.getPackageName();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if ((r5.protectionLevel & 15) == 1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean W(java.lang.String r5) {
        /*
            r4 = this;
            android.content.pm.PackageManager r0 = r4.f36420W     // Catch: java.lang.Throwable -> L28
            r1 = 128(0x80, float:1.794E-43)
            android.content.pm.PermissionInfo r5 = r0.getPermissionInfo(r5, r1)     // Catch: java.lang.Throwable -> L28
            com.incognia.internal.CnH r0 = com.incognia.internal.CnH.f35271b     // Catch: java.lang.Throwable -> L28
            r1 = 28
            r2 = 2
            r3 = 0
            boolean r0 = com.incognia.internal.CnH.b(r0, r1, r3, r2)     // Catch: java.lang.Throwable -> L28
            r1 = 1
            if (r0 == 0) goto L1c
            int r5 = r5.getProtection()     // Catch: java.lang.Throwable -> L28
            if (r5 != r1) goto L23
            goto L22
        L1c:
            int r5 = r5.protectionLevel     // Catch: java.lang.Throwable -> L28
            r5 = r5 & 15
            if (r5 != r1) goto L23
        L22:
            r3 = r1
        L23:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L28
            return r5
        L28:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Ssq.W(java.lang.String):java.lang.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {all -> 0x0050, blocks: (B:4:0x0002, B:6:0x0006, B:8:0x001e, B:12:0x004a, B:13:0x0023, B:21:0x003f, B:25:0x004c), top: B:3:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.incognia.internal.r3 b() {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            com.incognia.internal.r3 r1 = r5.f36418J     // Catch: java.lang.Throwable -> L50
            if (r1 != 0) goto L4c
            com.incognia.internal.gLt r1 = com.incognia.internal.gLt.f37263b     // Catch: java.lang.Throwable -> L50
            com.incognia.internal.OFM r2 = com.incognia.internal.OFM.f36083b     // Catch: java.lang.Throwable -> L50
            int r2 = r2.b()     // Catch: java.lang.Throwable -> L50
            r2 = r2 | 4224(0x1080, float:5.919E-42)
            com.incognia.internal.XMI r3 = r5.f36421b     // Catch: java.lang.Throwable -> L50
            boolean r1 = r3.b(r1)     // Catch: java.lang.Throwable -> L50
            java.lang.String r3 = r5.olU     // Catch: java.lang.Throwable -> L50
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r3)     // Catch: java.lang.Throwable -> L50
            if (r4 != 0) goto L23
            boolean r4 = r5.f36422f9     // Catch: java.lang.Throwable -> L50
            if (r4 != 0) goto L23
            goto L49
        L23:
            android.content.pm.PackageManager r4 = r5.f36420W     // Catch: java.lang.Throwable -> L50
            android.content.pm.PackageInfo r2 = com.incognia.internal.Uck.b(r4, r3, r2)     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L3c
            if (r2 == 0) goto L3c
            android.content.pm.ApplicationInfo r1 = r2.applicationInfo     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L3c
            android.content.pm.PackageManager r3 = r5.f36420W     // Catch: java.lang.Throwable -> L3c
            java.lang.CharSequence r1 = r3.getApplicationLabel(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3c
            goto L3d
        L3c:
            r1 = r0
        L3d:
            if (r2 == 0) goto L49
            com.incognia.internal.H2T r3 = r5.sVU     // Catch: java.lang.Throwable -> L50
            r3.getClass()     // Catch: java.lang.Throwable -> L50
            com.incognia.internal.r3 r1 = com.incognia.internal.H2T.b(r2, r1)     // Catch: java.lang.Throwable -> L50
            goto L4a
        L49:
            r1 = r0
        L4a:
            r5.f36418J = r1     // Catch: java.lang.Throwable -> L50
        L4c:
            com.incognia.internal.r3 r0 = r5.f36418J     // Catch: java.lang.Throwable -> L50
            monitor-exit(r5)
            return r0
        L50:
            monitor-exit(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.Ssq.b():com.incognia.internal.r3");
    }

    public final fKw f9(String str) {
        if (CnH.b(CnH.f35271b, 30, 0, 2)) {
            InstallSourceInfo installSourceInfo = this.f36420W.getInstallSourceInfo(str);
            this.gmP.getClass();
            return YJ5.b(installSourceInfo);
        }
        String installerPackageName = this.f36420W.getInstallerPackageName(str);
        this.gmP.getClass();
        return new fKw(null, installerPackageName, null, null);
    }

    public final Boolean b(byte[] bArr) {
        Object m66constructorimpl;
        if (!CnH.b(CnH.f35271b, 28, 0, 2)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(Boolean.valueOf(this.f36420W.hasSigningCertificate(this.olU, bArr, 0)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return (Boolean) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
    }

    public final Boolean b(String str) {
        try {
            return Boolean.valueOf(this.f36420W.hasSystemFeature(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void b(final toy toyVar) {
        List<Certificate> list;
        try {
            if (CnH.b(CnH.f35271b, 31, 0, 2)) {
                PackageManager packageManager = this.f36420W;
                String str = this.olU;
                list = PackageManager.TRUST_NONE;
                packageManager.requestChecksums(str, false, 1, list, new PackageManager.OnChecksumsReadyListener() { // from class: dg.x
                    @Override // android.content.pm.PackageManager.OnChecksumsReadyListener
                    public final void onChecksumsReady(List list2) {
                        Ssq.b(toy.this, list2);
                    }
                });
                return;
            }
            toyVar.b(null);
        } catch (Throwable unused) {
            toyVar.b(null);
        }
    }

    public static final void b(toy toyVar, List list) {
        String str;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ApkChecksum d7 = a.d(it.next());
            if (d7.getType() == 1) {
                str = cT.f9(2, d7.getValue());
                break;
            }
        }
        toyVar.b(str);
    }
}
