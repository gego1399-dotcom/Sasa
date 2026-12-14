package com.google.android.recaptcha.internal;

import com.huawei.hms.adapter.internal.BaseCode;
import kotlin.coroutines.Continuation;

/* renamed from: com.google.android.recaptcha.internal.b3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2386b3 implements Y2 {

    /* renamed from: a, reason: collision with root package name */
    public final C2449i3 f32188a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f32189b = true;

    /* renamed from: c, reason: collision with root package name */
    public final Qf.c f32190c;

    public C2386b3(Qf.c cVar, C2449i3 c2449i3) {
        this.f32190c = cVar;
        this.f32188a = c2449i3;
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final V2 a(Exception exc) {
        int i10;
        Throwable cause = exc.getCause();
        if (cause != null) {
            exc = cause;
        }
        if (exc instanceof Zc.b) {
            int i11 = ((Zc.b) exc).f5104a.f28743a;
            if (i11 == -100) {
                i10 = 44;
            } else if (i11 == -12) {
                i10 = 39;
            } else if (i11 == -3) {
                i10 = 30;
            } else if (i11 == -2) {
                i10 = 29;
            } else if (i11 != -1) {
                switch (i11) {
                    case -19:
                        i10 = 54;
                        break;
                    case -18:
                        i10 = 53;
                        break;
                    case -17:
                        i10 = 52;
                        break;
                    case -16:
                        i10 = 43;
                        break;
                    case -15:
                        i10 = 42;
                        break;
                    case -14:
                        i10 = 41;
                        break;
                    default:
                        switch (i11) {
                            case BaseCode.NO_AVAILABLE_LIB_ERROR /* -9 */:
                                i10 = 36;
                                break;
                            case BaseCode.SOLUTION_GET_RESPONSE_CODE_ERROR /* -8 */:
                                i10 = 35;
                                break;
                            case BaseCode.DATA_NULL_IN_INTENT /* -7 */:
                                i10 = 34;
                                break;
                            case BaseCode.TRANSACTION_IS_NULL /* -6 */:
                                i10 = 33;
                                break;
                            case BaseCode.URI_IS_NULL /* -5 */:
                                i10 = 32;
                                break;
                            default:
                                i10 = 2;
                                break;
                        }
                }
            } else {
                i10 = 28;
            }
        } else {
            i10 = 45;
        }
        Z1 w6 = C2376a2.w();
        w6.b();
        ((C2376a2) w6.f31925b).z(i10);
        w6.b();
        ((C2376a2) w6.f31925b).y(15);
        return AbstractC2550t6.p(this, (C2376a2) w6.e());
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final int b() {
        return 2;
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final C2557u4 c(C2501o1 c2501o1) {
        return new C2557u4(new A.F(c2501o1, this, (Continuation) null, 25));
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final boolean d() {
        return this.f32189b;
    }

    @Override // com.google.android.recaptcha.internal.Y2
    public final C2557u4 e(C2590y1 c2590y1) {
        return new C2557u4(new A.F(this, c2590y1, (Continuation) null, 26));
    }
}
