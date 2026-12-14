package com.fingerprintjs.android.fpjs_pro_internal;

import android.app.ActivityManager;
import android.content.pm.ConfigurationInfo;
import android.os.Process;
import com.google.android.gms.location.LocationRequest;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class n3 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28322d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28323e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static int f28324f;

    /* renamed from: g, reason: collision with root package name */
    public static int f28325g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ W2.o f28326c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(W2.o oVar) {
        super(0);
        this.f28326c = oVar;
    }

    public static int D8871() {
        int i10 = f28324f;
        int i11 = i10 % 6546874;
        f28324f = i10 + 1;
        if (i11 != 0) {
            return f28325g;
        }
        int myTid = Process.myTid();
        f28325g = myTid;
        return myTid;
    }

    public final String b() {
        int i10 = f28322d;
        f28323e = ((i10 & 73) + (i10 | 73)) % 128;
        int i11 = W2.o.f17404h;
        int i12 = (i11 & 61) + (i11 | 61);
        W2.o.f17405i = i12 % 128;
        int i13 = i12 % 2;
        ActivityManager activityManager = (ActivityManager) this.f28326c.f17407b;
        if (i13 == 0) {
            int i14 = 5 / 0;
        }
        Intrinsics.checkNotNull(activityManager);
        ConfigurationInfo deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo();
        Intrinsics.checkNotNull(deviceConfigurationInfo);
        String glEsVersion = deviceConfigurationInfo.getGlEsVersion();
        Intrinsics.checkNotNull(glEsVersion);
        int i15 = f28323e;
        f28322d = (((i15 | 89) << 1) - (i15 ^ 89)) % 128;
        return glEsVersion;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f28323e;
        f28322d = ((i10 ^ LocationRequest.PRIORITY_NO_POWER) + ((i10 & LocationRequest.PRIORITY_NO_POWER) << 1)) % 128;
        String b7 = b();
        f28322d = (f28323e + 85) % 128;
        return b7;
    }
}
