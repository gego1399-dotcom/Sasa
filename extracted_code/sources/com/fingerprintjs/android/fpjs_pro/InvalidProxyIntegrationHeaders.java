package com.fingerprintjs.android.fpjs_pro;

import android.os.Process;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/InvalidProxyIntegrationHeaders;", "Lcom/fingerprintjs/android/fpjs_pro/Error;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InvalidProxyIntegrationHeaders extends Error {

    /* renamed from: e, reason: collision with root package name */
    public static int f26890e;

    /* renamed from: f, reason: collision with root package name */
    public static int f26891f;

    public static int D8871() {
        int i10 = f26890e;
        int i11 = i10 % 8198851;
        f26890e = i10 + 1;
        if (i11 != 0) {
            return f26891f;
        }
        int myTid = Process.myTid();
        f26891f = myTid;
        return myTid;
    }
}
