package com.oppwa.mobile.connect.provider;

/* loaded from: classes4.dex */
class b {

    /* renamed from: b, reason: collision with root package name */
    private static b f39851b;

    /* renamed from: a, reason: collision with root package name */
    private OppPaymentProvider f39852a;

    private b() {
    }

    public static b a() {
        if (f39851b == null) {
            f39851b = new b();
        }
        return f39851b;
    }

    public OppPaymentProvider b() {
        return this.f39852a;
    }

    public void a(OppPaymentProvider oppPaymentProvider) {
        this.f39852a = oppPaymentProvider;
    }
}
