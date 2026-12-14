package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import android.location.LocationManager;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/location/Location;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/location/Location;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.p2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1989p2 extends Lambda implements Function1<SafeWithTimeoutProContext, Location> {

    /* renamed from: e, reason: collision with root package name */
    public static int f28349e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f28350f = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1996r2 f28351c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f28352d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1989p2(C1996r2 c1996r2, String str) {
        super(1);
        this.f28351c = c1996r2;
        this.f28352d = str;
    }

    public final Location a(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        f28349e = (f28350f + 71) % 128;
        LocationManager c2 = C1996r2.c(this.f28351c);
        Intrinsics.checkNotNull(c2);
        Location lastKnownLocation = c2.getLastKnownLocation(this.f28352d);
        int i10 = f28349e;
        int i11 = ((i10 | 21) << 1) - (i10 ^ 21);
        f28350f = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 14 / 0;
        }
        return lastKnownLocation;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Location invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f28350f;
        f28349e = (((i10 | 111) << 1) - (i10 ^ 111)) % 128;
        Location a2 = a(safeWithTimeoutProContext);
        int i11 = f28350f;
        int i12 = (i11 ^ 51) + ((i11 & 51) << 1);
        f28349e = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 76 / 0;
        }
        return a2;
    }
}
