package com.fingerprintjs.android.fpjs_pro_internal;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/app/ActivityManager;", "b", "()Landroid/app/ActivityManager;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class O extends Lambda implements Function0<ActivityManager> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27303d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27304e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27305c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Context context) {
        super(0);
        this.f27305c = context;
    }

    public final ActivityManager b() {
        f27304e = (f27303d + 101) % 128;
        Object systemService = this.f27305c.getSystemService("activity");
        if (!(systemService instanceof ActivityManager)) {
            int i10 = f27304e;
            int i11 = ((i10 | 121) << 1) - (i10 ^ 121);
            f27303d = i11 % 128;
            if (i11 % 2 == 0) {
                return null;
            }
            throw null;
        }
        int i12 = f27303d;
        int i13 = i12 + 15;
        f27304e = i13 % 128;
        ActivityManager activityManager = (ActivityManager) systemService;
        if (i13 % 2 == 0) {
            int i14 = 32 / 0;
        }
        f27304e = (i12 + 119) % 128;
        return activityManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ ActivityManager invoke() {
        f27304e = (f27303d + 83) % 128;
        ActivityManager b7 = b();
        int i10 = f27303d;
        f27304e = (((i10 | 1) << 1) - (i10 ^ 1)) % 128;
        return b7;
    }
}
