package Gl;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public D f5840a;

    /* renamed from: b, reason: collision with root package name */
    public B f5841b;

    /* renamed from: d, reason: collision with root package name */
    public String f5843d;

    /* renamed from: e, reason: collision with root package name */
    public C0419p f5844e;

    /* renamed from: g, reason: collision with root package name */
    public L f5846g;

    /* renamed from: h, reason: collision with root package name */
    public I f5847h;

    /* renamed from: i, reason: collision with root package name */
    public I f5848i;

    /* renamed from: j, reason: collision with root package name */
    public I f5849j;

    /* renamed from: k, reason: collision with root package name */
    public long f5850k;

    /* renamed from: l, reason: collision with root package name */
    public long f5851l;
    public Kl.e m;

    /* renamed from: c, reason: collision with root package name */
    public int f5842c = -1;

    /* renamed from: f, reason: collision with root package name */
    public q f5845f = new q(0);

    public static void b(I i10, String str) {
        if (i10 != null) {
            if (i10.f5858g != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (i10.f5859h != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (i10.f5860i != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (i10.f5861j != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final I a() {
        int i10 = this.f5842c;
        if (i10 < 0) {
            throw new IllegalStateException(("code < 0: " + this.f5842c).toString());
        }
        D d7 = this.f5840a;
        if (d7 == null) {
            throw new IllegalStateException("request == null");
        }
        B b7 = this.f5841b;
        if (b7 == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.f5843d;
        if (str != null) {
            return new I(d7, b7, str, i10, this.f5844e, this.f5845f.d(), this.f5846g, this.f5847h, this.f5848i, this.f5849j, this.f5850k, this.f5851l, this.m);
        }
        throw new IllegalStateException("message == null");
    }
}
