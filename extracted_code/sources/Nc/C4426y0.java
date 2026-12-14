package nc;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

/* renamed from: nc.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4426y0 {

    /* renamed from: a, reason: collision with root package name */
    public final C4390i0 f52891a;

    public C4426y0(C4390i0 c4390i0) {
        this.f52891a = c4390i0;
    }

    public boolean a() {
        S s6 = this.f52891a.f52673g;
        C4390i0.m(s6);
        return Log.isLoggable(s6.L(), 3);
    }

    public void b(Bundle bundle, String str) {
        String uri;
        C4390i0 c4390i0 = this.f52891a;
        C4384g0 c4384g0 = c4390i0.f52674h;
        Z z5 = c4390i0.f52672f;
        C4390i0.m(c4384g0);
        c4384g0.B();
        if (c4390i0.f()) {
            return;
        }
        if (bundle.isEmpty()) {
            uri = null;
        } else {
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            uri = builder.build().toString();
        }
        if (TextUtils.isEmpty(uri)) {
            return;
        }
        C4390i0.k(z5);
        z5.f52553x.d(uri);
        z5.f52554y.h(c4390i0.f52678l.currentTimeMillis());
    }

    public boolean c() {
        if (!d()) {
            return false;
        }
        C4390i0 c4390i0 = this.f52891a;
        long currentTimeMillis = c4390i0.f52678l.currentTimeMillis();
        Z z5 = c4390i0.f52672f;
        C4390i0.k(z5);
        return currentTimeMillis - z5.f52554y.g() > c4390i0.f52671e.J(null, AbstractC4427z.f52967i0);
    }

    public boolean d() {
        Z z5 = this.f52891a.f52672f;
        C4390i0.k(z5);
        return z5.f52554y.g() > 0;
    }

    public C4426y0(C4428z0 c4428z0, C4390i0 c4390i0) {
        this.f52891a = c4390i0;
    }
}
