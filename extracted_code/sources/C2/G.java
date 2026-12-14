package C2;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public Object f2266a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2267b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2268c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2269d;

    /* renamed from: e, reason: collision with root package name */
    public Object f2270e = new z2.O();

    /* renamed from: f, reason: collision with root package name */
    public Object f2271f;

    /* renamed from: g, reason: collision with root package name */
    public Object f2272g;

    /* renamed from: h, reason: collision with root package name */
    public Object f2273h;

    /* renamed from: i, reason: collision with root package name */
    public Object f2274i;

    /* renamed from: j, reason: collision with root package name */
    public Object f2275j;

    public G(I2.I i10, I2.C c2, I i11, int i12, int i13, int i14, int i15) {
        this.f2266a = i10;
        this.f2268c = c2;
        this.f2269d = i11;
        this.f2271f = i11.a(i10.u, new C0218k(1, this));
        this.f2272g = new C(this, i12);
        this.f2273h = new D(this, i13);
        this.f2274i = new E(this, i14);
        this.f2275j = new F(this, i15);
        B b7 = new B(this);
        this.f2267b = b7;
        i10.n.a(b7);
    }

    public void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.f2271f;
        if (hashMap == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap.put(str, str2);
    }

    public jb.h b() {
        String str = ((String) this.f2266a) == null ? " transportName" : "";
        if (((jb.l) this.f2268c) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f2269d) == null) {
            str = j0.f.h(str, " eventMillis");
        }
        if (((Long) this.f2270e) == null) {
            str = j0.f.h(str, " uptimeMillis");
        }
        if (((HashMap) this.f2271f) == null) {
            str = j0.f.h(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new jb.h((String) this.f2266a, (Integer) this.f2267b, (jb.l) this.f2268c, ((Long) this.f2269d).longValue(), ((Long) this.f2270e).longValue(), (HashMap) this.f2271f, (Integer) this.f2272g, (String) this.f2273h, (byte[]) this.f2274i, (byte[]) this.f2275j);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }
}
