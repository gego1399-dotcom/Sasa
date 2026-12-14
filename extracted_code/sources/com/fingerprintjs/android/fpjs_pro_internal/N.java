package com.fingerprintjs.android.fpjs_pro_internal;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/app/ActivityManager;", "b", "()Landroid/app/ActivityManager;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class N extends Lambda implements Function0<ActivityManager> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27283d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27284e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27285c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(Context context) {
        super(0);
        this.f27285c = context;
    }

    public final ActivityManager b() {
        f27284e = (f27283d + 109) % 128;
        ActivityManager activityManager = (ActivityManager) this.f27285c.getSystemService("activity");
        int i10 = f27284e + 45;
        f27283d = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 19 / 0;
        }
        return activityManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ ActivityManager invoke() {
        int i10 = f27284e;
        int i11 = (i10 & 39) + (i10 | 39);
        f27283d = i11 % 128;
        if (i11 % 2 != 0) {
            b();
            throw null;
        }
        ActivityManager b7 = b();
        f27284e = (f27283d + 27) % 128;
        return b7;
    }
}
