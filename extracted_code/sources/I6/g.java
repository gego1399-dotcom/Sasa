package I6;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class g implements C6.f {

    /* renamed from: b, reason: collision with root package name */
    public final h f7531b;

    /* renamed from: c, reason: collision with root package name */
    public final URL f7532c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7533d;

    /* renamed from: e, reason: collision with root package name */
    public String f7534e;

    /* renamed from: f, reason: collision with root package name */
    public URL f7535f;

    /* renamed from: g, reason: collision with root package name */
    public volatile byte[] f7536g;

    /* renamed from: h, reason: collision with root package name */
    public int f7537h;

    public g(URL url) {
        k kVar = h.f7538a;
        Y6.g.c(url, "Argument must not be null");
        this.f7532c = url;
        this.f7533d = null;
        Y6.g.c(kVar, "Argument must not be null");
        this.f7531b = kVar;
    }

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        if (this.f7536g == null) {
            this.f7536g = c().getBytes(C6.f.f2625a);
        }
        messageDigest.update(this.f7536g);
    }

    public final String c() {
        String str = this.f7533d;
        if (str != null) {
            return str;
        }
        URL url = this.f7532c;
        Y6.g.c(url, "Argument must not be null");
        return url.toString();
    }

    public final URL d() {
        if (this.f7535f == null) {
            if (TextUtils.isEmpty(this.f7534e)) {
                String str = this.f7533d;
                if (TextUtils.isEmpty(str)) {
                    URL url = this.f7532c;
                    Y6.g.c(url, "Argument must not be null");
                    str = url.toString();
                }
                this.f7534e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f7535f = new URL(this.f7534e);
        }
        return this.f7535f;
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (c().equals(gVar.c()) && this.f7531b.equals(gVar.f7531b)) {
                return true;
            }
        }
        return false;
    }

    @Override // C6.f
    public final int hashCode() {
        if (this.f7537h == 0) {
            int hashCode = c().hashCode();
            this.f7537h = hashCode;
            this.f7537h = this.f7531b.hashCode() + (hashCode * 31);
        }
        return this.f7537h;
    }

    public final String toString() {
        return c();
    }

    public g(String str) {
        k kVar = h.f7538a;
        this.f7532c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f7533d = str;
            Y6.g.c(kVar, "Argument must not be null");
            this.f7531b = kVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
