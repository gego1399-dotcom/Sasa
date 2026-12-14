package pi;

import io.ktor.utils.io.J;
import oi.C4526b;

/* renamed from: pi.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4598i extends C4595f {

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f54020f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f54021g;

    public C4598i(C4526b c4526b, Bi.b bVar, Ci.c cVar, byte[] bArr) {
        super(c4526b);
        this.f54020f = bArr;
        this.f54014b = new C4591b(this, bVar, 1);
        this.f54015c = new Ci.a(this, bArr, cVar);
        AbstractC4599j.c(jc.g.n(cVar), bArr.length, bVar.getMethod());
        this.f54021g = true;
    }

    @Override // pi.C4595f
    public final boolean b() {
        return this.f54021g;
    }

    @Override // pi.C4595f
    public final Object e() {
        return J.a(this.f54020f);
    }
}
