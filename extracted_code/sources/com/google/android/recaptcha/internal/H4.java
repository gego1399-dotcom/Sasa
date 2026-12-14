package com.google.android.recaptcha.internal;

import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.UrlResponseInfo;

/* loaded from: classes3.dex */
public final class H4 {

    /* renamed from: a, reason: collision with root package name */
    public final UrlResponseInfo f31763a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f31764b;

    public H4(UrlResponseInfo urlResponseInfo, byte[] bArr) {
        this.f31763a = urlResponseInfo;
        this.f31764b = bArr;
    }

    public final void a() {
        C2592y3 c2592y3;
        C2583x3 c2583x3 = C2583x3.f32783o;
        C2583x3 c2583x32 = C2583x3.f32741I0;
        C2583x3 c2583x33 = C2583x3.f32729C0;
        try {
            int httpStatusCode = this.f31763a.getHttpStatusCode();
            if (httpStatusCode != 200) {
                if (httpStatusCode == 400) {
                    throw new C2592y3(c2583x33, C2583x3.f32740I, (String) null, 12);
                }
                if (httpStatusCode == 503) {
                    c2592y3 = new C2592y3(c2583x32, c2583x3, (String) null, 12);
                } else {
                    if (httpStatusCode != 403) {
                        if (httpStatusCode == 404) {
                            throw new C2592y3(c2583x33, C2583x3.f32775j, (String) null, 12);
                        }
                        throw new C2592y3(c2583x33, C2583x3.f32785p, (String) null, 12);
                    }
                    c2592y3 = new C2592y3(c2583x32, c2583x3, (String) null, 12);
                }
            }
        } catch (Exception e10) {
            throw new C2592y3(c2583x33, C2583x3.f32798w, e10.getMessage(), 8);
        }
    }

    public final AbstractC2552u b(T t9) {
        C2583x3 c2583x3 = C2583x3.f32729C0;
        a();
        byte[] bArr = this.f31764b;
        if (bArr.length == 0) {
            throw new C2592y3(c2583x3, C2583x3.f32738H, (String) null, 12);
        }
        try {
            S s6 = (S) ((InterfaceC2518q0) t9.u(7));
            s6.getClass();
            T s10 = T.s(s6.f31957a, bArr, bArr.length, S.f31956b);
            if (s10 != null && !T.r(s10, true)) {
                throw new C2392c0(new C0().getMessage());
            }
            Intrinsics.b(s10, "null cannot be cast to non-null type T of com.google.android.libraries.abuse.recaptcha.network.stack.CaptchaFeResponse.getResponse");
            return s10;
        } catch (Exception e10) {
            throw new C2592y3(c2583x3, C2583x3.m, e10.getMessage(), 8);
        }
    }
}
