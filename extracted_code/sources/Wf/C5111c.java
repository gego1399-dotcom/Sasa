package wf;

import R6.p;
import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import r0.j;
import rk.C4745q;
import uf.e;
import vf.AbstractC5060a;
import yf.C5346b;

/* renamed from: wf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5111c extends AbstractC5060a {

    /* renamed from: c, reason: collision with root package name */
    public final Context f57041c;

    /* renamed from: d, reason: collision with root package name */
    public final String f57042d;

    /* renamed from: e, reason: collision with root package name */
    public volatile C4745q f57043e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f57044f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public uf.b f57045g = uf.b.f55494b;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f57046h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public volatile p f57047i;

    public C5111c(Context context, String str) {
        this.f57041c = context;
        this.f57042d = str;
    }

    @Override // uf.d
    public final String a() {
        return "DEFAULT_INSTANCE";
    }

    @Override // uf.d
    public final uf.b b() {
        if (this.f57045g == uf.b.f55494b && this.f57043e == null) {
            d();
        }
        return this.f57045g;
    }

    public final void d() {
        if (this.f57043e == null) {
            synchronized (this.f57044f) {
                try {
                    if (this.f57043e == null) {
                        this.f57043e = new C4745q(this.f57041c, this.f57042d);
                        this.f57047i = new p(this.f57043e);
                    }
                    if (this.f57045g == uf.b.f55494b) {
                        if (this.f57043e != null) {
                            this.f57045g = j.i(this.f57043e.getString("/region", null), this.f57043e.getString("/agcgw/url", null));
                        } else {
                            Log.w("AGConnectServiceConfig", "get route fail , config not ready");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // uf.d
    public final Context getContext() {
        return this.f57041c;
    }

    @Override // uf.d
    public final String getString(String str) {
        return getString(str, null);
    }

    @Override // uf.d
    public final String getString(String str, String str2) {
        C5346b c5346b;
        if (str == null) {
            throw new NullPointerException("path must not be null.");
        }
        if (this.f57043e == null) {
            d();
        }
        int i10 = 0;
        if (str.length() > 0) {
            while (str.charAt(i10) == '/') {
                i10++;
            }
        }
        String str3 = "/" + str.substring(i10);
        String str4 = (String) this.f57046h.get(str3);
        if (str4 != null) {
            return str4;
        }
        HashMap hashMap = e.f55500a;
        String str5 = null;
        if (hashMap.containsKey(str3) && (c5346b = (C5346b) hashMap.get(str3)) != null) {
            str5 = c5346b.a(this);
        }
        if (str5 != null) {
            return str5;
        }
        String string = this.f57043e.getString(str3, str2);
        return p.c(string) ? this.f57047i.n(string, str2) : string;
    }
}
