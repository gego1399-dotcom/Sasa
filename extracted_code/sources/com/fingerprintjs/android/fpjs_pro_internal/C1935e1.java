package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import android.os.Build;
import android.os.SystemClock;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.e1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1935e1 extends Lambda implements Function1<SafeWithTimeoutProContext, Boolean> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28041d;

    /* renamed from: e, reason: collision with root package name */
    public static int f28042e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Location f28043c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1935e1(Location location) {
        super(1);
        this.f28043c = location;
    }

    public static int vD14832N6715() {
        int i10 = f28041d;
        int i11 = i10 % 5390796;
        f28041d = i10 + 1;
        if (i11 != 0) {
            return f28042e;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f28042e = uptimeMillis;
        return uptimeMillis;
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = Build.VERSION.SDK_INT;
        Location location = this.f28043c;
        return Boolean.valueOf(i10 < 31 ? location.isFromMockProvider() : location.isMock());
    }
}
