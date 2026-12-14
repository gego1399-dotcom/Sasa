package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import com.fingerprintjs.android.fpjs_pro_internal.B1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/location/Location;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/location/Location;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class C3 extends Lambda implements Function1<SafeWithTimeoutProContext, Location> {

    /* renamed from: e, reason: collision with root package name */
    public static int f27033e;

    /* renamed from: f, reason: collision with root package name */
    public static int f27034f;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D3 f27035c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27036d;

    static {
        d();
        b();
        f27033e = 0;
        f27034f = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3(D3 d32, long j10) {
        super(1);
        this.f27035c = d32;
        this.f27036d = j10;
    }

    public static void b() {
    }

    public static void d() {
    }

    public final Location a(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f27033e + 103;
        f27034f = i10 % 128;
        int i11 = i10 % 2;
        long j10 = this.f27036d;
        D3 d32 = this.f27035c;
        if (i11 != 0) {
            Location a2 = ((getAutofillType) D3.c(new Object[]{d32}, 213583762, B1.Companion.b(), B1.Companion.b(), B1.Companion.b(), -213583761, B1.Companion.b())).a(j10);
            safeWithTimeoutProContext.getClass();
            SafeWithTimeoutProContext.a();
            return a2;
        }
        Location a10 = ((getAutofillType) D3.c(new Object[]{d32}, 213583762, B1.Companion.b(), B1.Companion.b(), B1.Companion.b(), -213583761, B1.Companion.b())).a(j10);
        safeWithTimeoutProContext.getClass();
        SafeWithTimeoutProContext.a();
        int i12 = 90 / 0;
        return a10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Location invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f27034f;
        f27033e = (((i10 | 49) << 1) - (i10 ^ 49)) % 128;
        Location a2 = a(safeWithTimeoutProContext);
        int i11 = f27033e + 29;
        f27034f = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 75 / 0;
        }
        return a2;
    }
}
