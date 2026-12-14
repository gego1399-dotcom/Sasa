package ug;

import android.bluetooth.le.ScanCallback;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class u0 extends ScanCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f55773a;

    public u0(v0 v0Var) {
        this.f55773a = v0Var;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onBatchScanResults(List list) {
        EnumC4941m enumC4941m = T.f55596a;
        T.d("onBatchScanResults: " + list);
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i10) {
        String str;
        EnumC4941m enumC4941m = T.f55596a;
        StringBuilder sb2 = new StringBuilder("OnScanFailed: ");
        ConcurrentHashMap concurrentHashMap = S.f55594a;
        switch (i10) {
            case 1:
                str = "SCAN_FAILED_ALREADY_STARTED";
                break;
            case 2:
                str = "SCAN_FAILED_APPLICATION_REGISTRATION_FAILED";
                break;
            case 3:
                str = "SCAN_FAILED_INTERNAL_ERROR";
                break;
            case 4:
                str = "SCAN_FAILED_FEATURE_UNSUPPORTED";
                break;
            case 5:
                str = "SCAN_FAILED_OUT_OF_HARDWARE_RESOURCES";
                break;
            case 6:
                str = "SCAN_FAILED_SCANNING_TOO_FREQUENTLY";
                break;
            default:
                str = j0.f.f(i10, "ErrorCode: ");
                break;
        }
        sb2.append(str);
        T.c(sb2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022e  */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // android.bluetooth.le.ScanCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScanResult(int r21, android.bluetooth.le.ScanResult r22) {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ug.u0.onScanResult(int, android.bluetooth.le.ScanResult):void");
    }
}
