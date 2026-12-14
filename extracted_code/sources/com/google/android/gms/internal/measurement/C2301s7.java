package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.checkout.components.wallet.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.measurement.s7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2301s7 implements H7 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f30420a;

    /* renamed from: d, reason: collision with root package name */
    public String f30423d;

    /* renamed from: c, reason: collision with root package name */
    public final Object f30422c = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final C2331v7 f30421b = new C2331v7();

    public C2301s7(E0 e02) {
        this.f30420a = (Context) e02.f29642a;
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final A7 a(Uri uri) {
        if (i(uri)) {
            throw new C2351x7("Android backend cannot perform remote operations without a remote backend");
        }
        File b7 = AbstractC2184h.b(h(uri));
        return new A7(new FileInputStream(b7), b7);
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final boolean b(Uri uri) {
        if (i(uri)) {
            throw new C2351x7("Android backend cannot perform remote operations without a remote backend");
        }
        return AbstractC2184h.b(h(uri)).exists();
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final String c() {
        return BuildConfig.PLATFORM_TYPE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0110  */
    @Override // com.google.android.gms.internal.measurement.H7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File d(android.net.Uri r10) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2301s7.d(android.net.Uri):java.io.File");
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final OutputStream e(Uri uri) {
        return this.f30421b.e(h(uri));
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final void f(Uri uri) {
        this.f30421b.f(h(uri));
    }

    @Override // com.google.android.gms.internal.measurement.H7
    public final void g(Uri uri, Uri uri2) {
        this.f30421b.g(h(uri), h(uri2));
    }

    public final Uri h(Uri uri) {
        if (i(uri)) {
            throw new C2361y7("Operation across authorities is not allowed.");
        }
        File d7 = d(uri);
        Uri.Builder path = new Uri.Builder().scheme("file").authority("").path("/");
        hd.E z5 = hd.J.z();
        path.path(d7.getAbsolutePath());
        hd.l0 g8 = z5.g();
        Pattern pattern = E7.f29650a;
        return path.encodedFragment(g8.isEmpty() ? null : "transform=".concat(String.valueOf(D2.a.r("+").p(g8)))).build();
    }

    public final boolean i(Uri uri) {
        return (TextUtils.isEmpty(uri.getAuthority()) || this.f30420a.getPackageName().equals(uri.getAuthority())) ? false : true;
    }
}
