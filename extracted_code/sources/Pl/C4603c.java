package pl;

/* renamed from: pl.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4603c implements InterfaceC4604d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4609i f54036a;

    /* renamed from: b, reason: collision with root package name */
    public final C4601a f54037b;

    /* renamed from: c, reason: collision with root package name */
    public C4607g f54038c;

    /* renamed from: d, reason: collision with root package name */
    public int f54039d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f54040e;

    /* renamed from: f, reason: collision with root package name */
    public long f54041f;

    public C4603c(InterfaceC4609i interfaceC4609i) {
        this.f54036a = interfaceC4609i;
        C4601a y6 = interfaceC4609i.y();
        this.f54037b = y6;
        C4607g c4607g = y6.f54032a;
        this.f54038c = c4607g;
        this.f54039d = c4607g != null ? c4607g.f54048b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r3 == r5.f54048b) goto L15;
     */
    @Override // pl.InterfaceC4604d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long U0(pl.C4601a r12, long r13) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pl.C4603c.U0(pl.a, long):long");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f54040e = true;
    }
}
