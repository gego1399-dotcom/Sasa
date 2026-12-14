package com.huawei.hms.adapter.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.KeyEvent;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.utils.RegionUtils;
import com.huawei.hms.utils.ResolutionFlagUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class BaseResolutionAdapter implements IBridgeActivityDelegate {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f33632a;

    /* renamed from: b, reason: collision with root package name */
    private String f33633b = "";

    /* renamed from: c, reason: collision with root package name */
    private long f33634c = 0;

    private void a(long j10) {
        if (!RegionUtils.isChinaROM(c())) {
            HMSLog.i("BaseResolutionAdapter", "not ChinaROM");
            return;
        }
        Activity c2 = c();
        if (c2 == null || c2.isFinishing()) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("package", c2.getPackageName());
        hashMap.put(CommonCode.MapKey.RESOLUTION_FLAG, this.f33634c + "-" + j10);
        HiAnalyticsUtils.getInstance().onEvent(c2, HiAnalyticsConstant.HMS_SDK_BASE_START_RESOLUTION, hashMap);
        HMSLog.e("BaseResolutionAdapter", "check resolution flag failed, transactionId: " + this.f33633b + ", carriedTimeStamp: " + this.f33634c + ", savedTimeStamp: " + j10);
    }

    private void b() {
        Activity c2 = c();
        if (c2 == null || c2.isFinishing()) {
            return;
        }
        c2.finish();
    }

    private Activity c() {
        WeakReference<Activity> weakReference = this.f33632a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private void d() {
        SystemManager.getInstance().notifyResolutionResult(null, this.f33633b);
        b();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBridgeActivityCreate(android.app.Activity r10) {
        /*
            r9 = this;
            java.lang.String r1 = "BaseResolutionAdapter"
            if (r10 != 0) goto Ld
            java.lang.String r10 = "activity is null"
            com.huawei.hms.support.log.HMSLog.e(r1, r10)
            r9.d()
            return
        Ld:
            boolean r0 = r10.isFinishing()
            if (r0 == 0) goto L19
            java.lang.String r10 = "activity is finishing"
            com.huawei.hms.support.log.HMSLog.e(r1, r10)
            return
        L19:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r10)
            r9.f33632a = r0
            android.content.Intent r0 = r10.getIntent()
            if (r0 != 0) goto L2a
            r9.d()
            return
        L2a:
            android.os.Bundle r2 = r0.getExtras()     // Catch: java.lang.Throwable -> L43
            java.lang.String r3 = "transaction_id"
            java.lang.String r3 = r0.getStringExtra(r3)     // Catch: java.lang.Throwable -> L41
            r9.f33633b = r3     // Catch: java.lang.Throwable -> L41
            java.lang.String r3 = "resolution_flag"
            r4 = 0
            long r3 = r0.getLongExtra(r3, r4)     // Catch: java.lang.Throwable -> L41
            r9.f33634c = r3     // Catch: java.lang.Throwable -> L41
            goto L56
        L41:
            r0 = move-exception
            goto L45
        L43:
            r0 = move-exception
            r2 = 0
        L45:
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r3 = "get transaction_id or resolution_flag exception:"
            java.lang.String r0 = r3.concat(r0)
            com.huawei.hms.support.log.HMSLog.e(r1, r0)
        L56:
            boolean r0 = r9.a()
            if (r0 != 0) goto L60
            r9.d()
            return
        L60:
            java.lang.String r0 = r9.f33633b
            if (r0 == 0) goto L78
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r0 < r3) goto L78
            java.lang.String r0 = "remove apk resolution failed task."
            com.huawei.hms.support.log.HMSLog.i(r1, r0)
            com.huawei.hms.adapter.sysobs.ApkResolutionFailedManager r0 = com.huawei.hms.adapter.sysobs.ApkResolutionFailedManager.getInstance()
            java.lang.String r3 = r9.f33633b
            r0.removeTask(r3)
        L78:
            if (r2 != 0) goto L7e
            r9.d()
            return
        L7e:
            java.lang.String r0 = "resolution"
            android.os.Parcelable r0 = r2.getParcelable(r0)
            if (r0 != 0) goto L8a
            r9.d()
            return
        L8a:
            boolean r2 = r0 instanceof android.content.Intent
            if (r2 == 0) goto La3
            android.content.Intent r0 = (android.content.Intent) r0     // Catch: java.lang.Throwable -> L9a
            android.content.Intent r0 = com.huawei.hms.utils.IntentUtil.modifyIntentBehaviorsSafe(r0)     // Catch: java.lang.Throwable -> L9a
            r2 = 1001(0x3e9, float:1.403E-42)
            r10.startActivityForResult(r0, r2)     // Catch: java.lang.Throwable -> L9a
            goto Lc0
        L9a:
            r9.d()
            java.lang.String r10 = "ActivityNotFoundException:exception"
            com.huawei.hms.support.log.HMSLog.e(r1, r10)
            goto Lc0
        La3:
            boolean r2 = r0 instanceof android.app.PendingIntent
            if (r2 == 0) goto Lc0
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0     // Catch: android.content.IntentSender.SendIntentException -> Lb8
            android.content.IntentSender r3 = r0.getIntentSender()     // Catch: android.content.IntentSender.SendIntentException -> Lb8
            r7 = 0
            r8 = 0
            r4 = 1001(0x3e9, float:1.403E-42)
            r5 = 0
            r6 = 0
            r2 = r10
            r2.startIntentSenderForResult(r3, r4, r5, r6, r7, r8)     // Catch: android.content.IntentSender.SendIntentException -> Lb8
            goto Lc0
        Lb8:
            r9.d()
            java.lang.String r10 = "SendIntentException:exception"
            com.huawei.hms.support.log.HMSLog.e(r1, r10)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.adapter.ui.BaseResolutionAdapter.onBridgeActivityCreate(android.app.Activity):void");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.i("BaseResolutionAdapter", "onBridgeActivityDestroy");
        this.f33632a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i10, int i11, Intent intent) {
        if (i10 != getRequestCode()) {
            return false;
        }
        AbstractC1704b.i(i11, "onBridgeActivityResult, resultCode: ", "BaseResolutionAdapter");
        if (i11 == 1001 || i11 == 1002) {
            if (intent == null) {
                intent = new Intent();
            }
            intent.putExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT, i11);
        }
        if (i11 == -1 || intent.hasExtra(KpmsConstant.KIT_UPDATE_RESULT) || intent.hasExtra(CommonCode.MapKey.PRIVACY_STATEMENT_CONFIRM_RESULT)) {
            SystemManager.getInstance().notifyResolutionResult(intent, this.f33633b);
        } else {
            SystemManager.getInstance().notifyResolutionResult(null, this.f33633b);
        }
        b();
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.i("BaseResolutionAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i10, KeyEvent keyEvent) {
        HMSLog.i("BaseResolutionAdapter", "On key up when resolve conn error");
    }

    private boolean a() {
        long resolutionFlag = ResolutionFlagUtil.getInstance().getResolutionFlag(this.f33633b);
        ResolutionFlagUtil.getInstance().removeResolutionFlag(this.f33633b);
        if (resolutionFlag != 0 && resolutionFlag == this.f33634c) {
            return true;
        }
        a(resolutionFlag);
        return false;
    }
}
