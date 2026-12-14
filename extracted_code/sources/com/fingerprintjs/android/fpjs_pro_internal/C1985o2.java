package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import android.os.SystemClock;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.o2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1985o2 extends Lambda implements Function1<SafeWithTimeoutProContext, Long> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28339d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28340e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Location f28341c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1985o2(Location location) {
        super(1);
        this.f28341c = location;
    }

    public final Long a(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f28340e + 55;
        f28339d = i10 % 128;
        int i11 = i10 % 2;
        Location location = this.f28341c;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long elapsedRealtimeNanos2 = location.getElapsedRealtimeNanos();
        return i11 != 0 ? Long.valueOf(1000000 | (elapsedRealtimeNanos % elapsedRealtimeNanos2)) : Long.valueOf((elapsedRealtimeNanos - elapsedRealtimeNanos2) / 1000000);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Long invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f28340e;
        f28339d = ((i10 & 51) + (i10 | 51)) % 128;
        Long a2 = a(safeWithTimeoutProContext);
        int i11 = f28339d;
        f28340e = (((i11 | 31) << 1) - (i11 ^ 31)) % 128;
        return a2;
    }
}
