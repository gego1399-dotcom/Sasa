package gd;

import I2.C0495m;

/* loaded from: classes.dex */
public final class u implements s {

    /* renamed from: d, reason: collision with root package name */
    public static final C0495m f45313d = new C0495m(2);

    /* renamed from: a, reason: collision with root package name */
    public final Object f45314a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public volatile s f45315b;

    /* renamed from: c, reason: collision with root package name */
    public Object f45316c;

    public u(s sVar) {
        sVar.getClass();
        this.f45315b = sVar;
    }

    @Override // gd.s
    public final Object get() {
        s sVar = this.f45315b;
        C0495m c0495m = f45313d;
        if (sVar != c0495m) {
            synchronized (this.f45314a) {
                try {
                    if (this.f45315b != c0495m) {
                        Object obj = this.f45315b.get();
                        this.f45316c = obj;
                        this.f45315b = c0495m;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f45316c;
    }

    public final String toString() {
        Object obj = this.f45315b;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (obj == f45313d) {
            obj = "<supplier that returned " + this.f45316c + ">";
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
