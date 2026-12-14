package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.os.Process;
import com.fingerprintjs.android.fpjs_pro.raw_signal_providers.file_timestamps.FileTimestamps;
import java.util.List;

/* loaded from: classes3.dex */
public final class bh {

    /* renamed from: a, reason: collision with root package name */
    public static int f27946a;

    /* renamed from: b, reason: collision with root package name */
    public static int f27947b;

    public static int a() {
        int i10 = f27946a;
        int i11 = i10 % 6439363;
        f27946a = i10 + 1;
        if (i11 != 0) {
            return f27947b;
        }
        int myPid = Process.myPid();
        f27947b = myPid;
        return myPid;
    }

    public final native String D8871();

    public final native FileTimestamps component5(String str);

    public final native List<String> component9(List<String> list);

    public final native String setPivotYN16904(Context context);

    public final native Boolean vD14832N6715(Context context, String str);
}
