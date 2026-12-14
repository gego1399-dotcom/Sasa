package com.google.android.recaptcha.internal;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.google.android.recaptcha.internal.o4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2504o4 {

    /* renamed from: a, reason: collision with root package name */
    public final C2584x4 f32567a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f32568b;

    /* renamed from: c, reason: collision with root package name */
    public final long f32569c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32570d;

    public C2504o4(C2584x4 c2584x4, int i10, Integer num) {
        this.f32567a = c2584x4;
        this.f32570d = i10;
        this.f32568b = num;
        long currentTimeMillis = System.currentTimeMillis();
        B0 b7 = M0.b((int) ((currentTimeMillis % 1000) * 1000000), currentTimeMillis / 1000);
        M0.a(b7);
        long w6 = b7.w();
        int x10 = b7.x();
        ((SimpleDateFormat) M0.f31842a.get()).format(new Date(w6 * 1000));
        if (x10 != 0) {
            if (x10 % 1000000 == 0) {
                String.format(Locale.ENGLISH, "%1$03d", Integer.valueOf(x10 / 1000000));
            } else if (x10 % 1000 == 0) {
                String.format(Locale.ENGLISH, "%1$06d", Integer.valueOf(x10 / 1000));
            } else {
                String.format(Locale.ENGLISH, "%1$09d", Integer.valueOf(x10));
            }
        }
        this.f32569c = System.currentTimeMillis();
    }

    public final void a(C2592y3 c2592y3) {
        V0 w6 = W0.w();
        String valueOf = String.valueOf(c2592y3.f32824a.f32806a);
        w6.b();
        ((W0) w6.f31925b).x(valueOf);
        int i10 = c2592y3.f32825b.f32806a;
        w6.b();
        ((W0) w6.f31925b).y(i10);
        int i11 = c2592y3.a().f44674a.f44672a;
        w6.b();
        ((W0) w6.f31925b).A(i11);
        String str = c2592y3.f32826c;
        if (str != null) {
            w6.b();
            ((W0) w6.f31925b).z(str);
        }
        this.f32567a.b(b(4), (W0) w6.e());
    }

    public final C2375a1 b(int i10) {
        C2375a1 A9 = C2384b1.A();
        A9.b();
        ((C2384b1) A9.f31925b).M(this.f32570d);
        String str = C2477l4.f32486d;
        A9.b();
        ((C2384b1) A9.f31925b).C(str);
        C2584x4 c2584x4 = this.f32567a;
        String str2 = c2584x4.f32810d;
        A9.b();
        ((C2384b1) A9.f31925b).E(str2);
        C2566v4 c2566v4 = c2584x4.f32809c;
        String str3 = c2566v4.f32698d;
        A9.b();
        ((C2384b1) A9.f31925b).D(str3);
        int i11 = c2566v4.f32699e;
        A9.b();
        ((C2384b1) A9.f31925b).N(i11);
        A9.b();
        ((C2384b1) A9.f31925b).x(i10);
        long j10 = this.f32569c;
        B0 b7 = M0.b((int) ((j10 % 1000) * 1000000), j10 / 1000);
        A9.b();
        ((C2384b1) A9.f31925b).I(b7);
        long currentTimeMillis = System.currentTimeMillis() - j10;
        L b8 = L0.b((int) ((currentTimeMillis % 1000) * 1000000), currentTimeMillis / 1000);
        A9.b();
        ((C2384b1) A9.f31925b).F(b8);
        Integer num = this.f32568b;
        if (num != null) {
            int intValue = num.intValue();
            A9.b();
            ((C2384b1) A9.f31925b).K(intValue);
        }
        return A9;
    }
}
