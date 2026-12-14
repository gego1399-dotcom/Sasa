package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.UUID;
import org.mp4parser.boxes.UserBox;

/* loaded from: classes4.dex */
public class j {

    /* renamed from: b, reason: collision with root package name */
    private static j f34265b;

    /* renamed from: a, reason: collision with root package name */
    private Context f34266a;

    public static class a extends e0 {

        /* renamed from: a, reason: collision with root package name */
        String f34267a;

        /* renamed from: b, reason: collision with root package name */
        String f34268b;

        public a(String str, String str2) {
            this.f34267a = str;
            this.f34268b = str2;
        }

        @Override // com.huawei.hms.hatool.e0
        public String a() {
            return z.d(this.f34267a, this.f34268b);
        }

        @Override // com.huawei.hms.hatool.e0
        public String b() {
            return z.g(this.f34267a, this.f34268b);
        }

        @Override // com.huawei.hms.hatool.e0
        public String c() {
            return z.j(this.f34267a, this.f34268b);
        }

        @Override // com.huawei.hms.hatool.e0
        public int d() {
            return (z.k(this.f34267a, this.f34268b) ? 4 : 0) | (z.e(this.f34267a, this.f34268b) ? 2 : 0) | (z.h(this.f34267a, this.f34268b) ? 1 : 0);
        }

        @Override // com.huawei.hms.hatool.e0
        public String a(String str) {
            return Cf.a.b(str);
        }
    }

    public static j a() {
        j jVar;
        synchronized (j.class) {
            try {
                if (f34265b == null) {
                    f34265b = new j();
                }
                jVar = f34265b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jVar;
    }

    public String b(String str, String str2) {
        return i0.b(this.f34266a, str, str2);
    }

    public i c(String str, String str2) {
        return new a(str, str2).a(this.f34266a);
    }

    public String d(String str, String str2) {
        return f1.b(str, str2);
    }

    public Pair<String, String> e(String str, String str2) {
        if (!z.f(str, str2)) {
            return new Pair<>("", "");
        }
        String p10 = s.c().b().p();
        String q5 = s.c().b().q();
        if (!TextUtils.isEmpty(p10) && !TextUtils.isEmpty(q5)) {
            return new Pair<>(p10, q5);
        }
        Pair<String, String> e10 = x0.e(this.f34266a);
        s.c().b().k((String) e10.first);
        s.c().b().l((String) e10.second);
        return e10;
    }

    public String f(String str, String str2) {
        return f1.a(str, str2);
    }

    public String a(String str, String str2) {
        return i0.a(this.f34266a, str, str2);
    }

    public String a(boolean z5) {
        if (!z5) {
            return "";
        }
        String e10 = q0.e();
        if (TextUtils.isEmpty(e10)) {
            e10 = d.a(this.f34266a, "global_v2", UserBox.TYPE, "");
            if (TextUtils.isEmpty(e10)) {
                e10 = UUID.randomUUID().toString().replace("-", "");
                d.b(this.f34266a, "global_v2", UserBox.TYPE, e10);
            }
            q0.h(e10);
        }
        return e10;
    }

    public void a(Context context) {
        if (this.f34266a == null) {
            this.f34266a = context;
        }
    }
}
