package com.shakebugs.shake.internal;

import com.shakebugs.shake.ShakeScreen;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h7 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2803w1 f40617a;

    /* renamed from: b, reason: collision with root package name */
    private final g8 f40618b;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40619a;

        static {
            int[] iArr = new int[ShakeScreen.values().length];
            try {
                iArr[ShakeScreen.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShakeScreen.CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40619a = iArr;
        }
    }

    public h7(InterfaceC2803w1 featureFlagProvider, g8 shakeReportOpener) {
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(shakeReportOpener, "shakeReportOpener");
        this.f40617a = featureFlagProvider;
        this.f40618b = shakeReportOpener;
    }

    public final void a() {
        if (this.f40617a.s()) {
            d4.a("Screenshot invocation");
            ShakeScreen t9 = this.f40617a.t();
            int i10 = t9 == null ? -1 : a.f40619a[t9.ordinal()];
            if (i10 == 1) {
                this.f40618b.a();
            } else if (i10 != 2) {
                this.f40618b.a(this.f40617a.p(), true, true);
            } else {
                this.f40618b.b();
            }
        }
    }
}
