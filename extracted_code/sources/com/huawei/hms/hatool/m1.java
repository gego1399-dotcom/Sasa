package com.huawei.hms.hatool;

/* loaded from: classes4.dex */
public class m1 {

    /* renamed from: b, reason: collision with root package name */
    private static m1 f34306b = new m1();

    /* renamed from: a, reason: collision with root package name */
    private a f34307a = new a();

    public class a {

        /* renamed from: a, reason: collision with root package name */
        String f34308a;

        /* renamed from: b, reason: collision with root package name */
        String f34309b;

        /* renamed from: c, reason: collision with root package name */
        long f34310c = 0;

        public a() {
        }

        public void a(long j10) {
            m1.this.f34307a.f34310c = j10;
        }

        public void b(String str) {
            m1.this.f34307a.f34308a = str;
        }

        public void a(String str) {
            m1.this.f34307a.f34309b = str;
        }
    }

    public static m1 d() {
        return f34306b;
    }

    public long b() {
        return this.f34307a.f34310c;
    }

    public String c() {
        return this.f34307a.f34308a;
    }

    public String a() {
        return this.f34307a.f34309b;
    }

    public void a(String str, String str2) {
        long b7 = b();
        String c2 = w0.c(str, str2);
        if (c2 == null || c2.isEmpty()) {
            v.e("WorkKeyHandler", "get rsa pubkey config error");
            return;
        }
        if (b7 == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            String c4 = Ef.a.c(16);
            String a2 = h0.a(c2, c4);
            this.f34307a.a(currentTimeMillis);
            this.f34307a.b(c4);
            this.f34307a.a(a2);
            return;
        }
        if (System.currentTimeMillis() - b7 > 43200000) {
            String c10 = Ef.a.c(16);
            String a10 = h0.a(c2, c10);
            this.f34307a.a(b7);
            this.f34307a.b(c10);
            this.f34307a.a(a10);
        }
    }
}
