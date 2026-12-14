package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Lcom/fingerprintjs/android/fpjs_pro_internal/Q1;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Lcom/fingerprintjs/android/fpjs_pro_internal/Q1;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class R2 extends Lambda implements Function1<SafeWithTimeoutProContext, Q1> {

    /* renamed from: e, reason: collision with root package name */
    public static int f27772e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f27773f = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pC2922 f27774c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R2(pC2922 pc2922, int i10) {
        super(1);
        this.f27774c = pc2922;
        this.f27775d = i10;
    }

    public final Q1 a(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        f27772e = (f27773f + 29) % 128;
        pC2922 pc2922 = this.f27774c;
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(((getAutofillType) pC2922.c(new Object[]{pc2922}, C1959j0.a(), C1959j0.a(), -511601479, C1959j0.a(), 511601479, C1959j0.a())).f28105a);
        Intrinsics.checkNotNull(fusedLocationProviderClient);
        Y1 y12 = new Y1(fusedLocationProviderClient);
        C1930d1 c1930d1 = new C1930d1();
        y12.invoke(c1930d1);
        Location location = (Location) c1930d1.b();
        int i10 = getAutofillType.f28103f + 15;
        getAutofillType.f28104g = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        safeWithTimeoutProContext.getClass();
        SafeWithTimeoutProContext.a();
        Q1 a2 = pC2922.a(pc2922, location, P28427.L0.f27423e.vD14832N6715(), this.f27775d);
        int i11 = f27772e;
        int i12 = (i11 & 93) + (i11 | 93);
        f27773f = i12 % 128;
        if (i12 % 2 != 0) {
            return a2;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Q1 invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f27773f;
        int i11 = (i10 ^ 39) + ((i10 & 39) << 1);
        f27772e = i11 % 128;
        SafeWithTimeoutProContext safeWithTimeoutProContext2 = safeWithTimeoutProContext;
        if (i11 % 2 == 0) {
            return a(safeWithTimeoutProContext2);
        }
        a(safeWithTimeoutProContext2);
        throw null;
    }
}
