package com.fingerprintjs.android.fpjs_pro;

import android.os.Process;
import kotlin.Metadata;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static int f26912a;

    /* renamed from: b, reason: collision with root package name */
    public static int f26913b;

    public static int a() {
        int i10 = f26912a;
        int i11 = i10 % 7214533;
        f26912a = i10 + 1;
        if (i11 != 0) {
            return f26913b;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f26913b = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
