package xk;

import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0113j;
import Ak.C0122t;
import java.io.IOException;
import uk.C4982a;

/* loaded from: classes4.dex */
public final class e extends AbstractC0120q {

    /* renamed from: j, reason: collision with root package name */
    public static final e f57713j;

    /* renamed from: k, reason: collision with root package name */
    public static final C4982a f57714k = new C4982a(26);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f57715a;

    /* renamed from: b, reason: collision with root package name */
    public int f57716b;

    /* renamed from: c, reason: collision with root package name */
    public b f57717c;

    /* renamed from: d, reason: collision with root package name */
    public c f57718d;

    /* renamed from: e, reason: collision with root package name */
    public c f57719e;

    /* renamed from: f, reason: collision with root package name */
    public c f57720f;

    /* renamed from: g, reason: collision with root package name */
    public c f57721g;

    /* renamed from: h, reason: collision with root package name */
    public byte f57722h;

    /* renamed from: i, reason: collision with root package name */
    public int f57723i;

    static {
        e eVar = new e();
        f57713j = eVar;
        eVar.f57717c = b.f57691g;
        c cVar = c.f57699g;
        eVar.f57718d = cVar;
        eVar.f57719e = cVar;
        eVar.f57720f = cVar;
        eVar.f57721g = cVar;
    }

    public e() {
        this.f57722h = (byte) -1;
        this.f57723i = -1;
        this.f57715a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f57723i;
        if (i10 != -1) {
            return i10;
        }
        int f6 = (this.f57716b & 1) == 1 ? C0111h.f(1, this.f57717c) : 0;
        if ((this.f57716b & 2) == 2) {
            f6 += C0111h.f(2, this.f57718d);
        }
        if ((this.f57716b & 4) == 4) {
            f6 += C0111h.f(3, this.f57719e);
        }
        if ((this.f57716b & 8) == 8) {
            f6 += C0111h.f(4, this.f57720f);
        }
        if ((this.f57716b & 16) == 16) {
            f6 += C0111h.f(5, this.f57721g);
        }
        int size = this.f57715a.size() + f6;
        this.f57723i = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return d.e();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        d e10 = d.e();
        e10.f(this);
        return e10;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f57716b & 1) == 1) {
            c0111h.E(1, this.f57717c);
        }
        if ((this.f57716b & 2) == 2) {
            c0111h.E(2, this.f57718d);
        }
        if ((this.f57716b & 4) == 4) {
            c0111h.E(3, this.f57719e);
        }
        if ((this.f57716b & 8) == 8) {
            c0111h.E(4, this.f57720f);
        }
        if ((this.f57716b & 16) == 16) {
            c0111h.E(5, this.f57721g);
        }
        c0111h.H(this.f57715a);
    }

    public final c g() {
        return this.f57721g;
    }

    public final boolean h() {
        return (this.f57716b & 16) == 16;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        if (this.f57722h == 1) {
            return true;
        }
        this.f57722h = (byte) 1;
        return true;
    }

    public e(C0109f c0109f, C0113j c0113j) {
        this.f57722h = (byte) -1;
        this.f57723i = -1;
        this.f57717c = b.f57691g;
        c cVar = c.f57699g;
        this.f57718d = cVar;
        this.f57719e = cVar;
        this.f57720f = cVar;
        this.f57721g = cVar;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        a aVar = null;
                        if (n == 10) {
                            if ((this.f57716b & 1) == 1) {
                                b bVar = this.f57717c;
                                bVar.getClass();
                                aVar = new a(0);
                                aVar.f(bVar);
                            }
                            b bVar2 = (b) c0109f.g(b.f57692h, c0113j);
                            this.f57717c = bVar2;
                            if (aVar != null) {
                                aVar.f(bVar2);
                                this.f57717c = aVar.d();
                            }
                            this.f57716b |= 1;
                        } else if (n == 18) {
                            if ((this.f57716b & 2) == 2) {
                                c cVar2 = this.f57718d;
                                cVar2.getClass();
                                aVar = c.k(cVar2);
                            }
                            c cVar3 = (c) c0109f.g(c.f57700h, c0113j);
                            this.f57718d = cVar3;
                            if (aVar != null) {
                                aVar.g(cVar3);
                                this.f57718d = aVar.e();
                            }
                            this.f57716b |= 2;
                        } else if (n == 26) {
                            if ((this.f57716b & 4) == 4) {
                                c cVar4 = this.f57719e;
                                cVar4.getClass();
                                aVar = c.k(cVar4);
                            }
                            c cVar5 = (c) c0109f.g(c.f57700h, c0113j);
                            this.f57719e = cVar5;
                            if (aVar != null) {
                                aVar.g(cVar5);
                                this.f57719e = aVar.e();
                            }
                            this.f57716b |= 4;
                        } else if (n == 34) {
                            if ((this.f57716b & 8) == 8) {
                                c cVar6 = this.f57720f;
                                cVar6.getClass();
                                aVar = c.k(cVar6);
                            }
                            c cVar7 = (c) c0109f.g(c.f57700h, c0113j);
                            this.f57720f = cVar7;
                            if (aVar != null) {
                                aVar.g(cVar7);
                                this.f57720f = aVar.e();
                            }
                            this.f57716b |= 8;
                        } else if (n != 42) {
                            if (!c0109f.q(n, t9)) {
                            }
                        } else {
                            if ((this.f57716b & 16) == 16) {
                                c cVar8 = this.f57721g;
                                cVar8.getClass();
                                aVar = c.k(cVar8);
                            }
                            c cVar9 = (c) c0109f.g(c.f57700h, c0113j);
                            this.f57721g = cVar9;
                            if (aVar != null) {
                                aVar.g(cVar9);
                                this.f57721g = aVar.e();
                            }
                            this.f57716b |= 16;
                        }
                    }
                    z5 = true;
                } catch (C0122t e10) {
                    e10.f944a = this;
                    throw e10;
                } catch (IOException e11) {
                    C0122t c0122t = new C0122t(e11.getMessage());
                    c0122t.f944a = this;
                    throw c0122t;
                }
            } catch (Throwable th2) {
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f57715a = c0107d.c();
                    throw th3;
                }
                this.f57715a = c0107d.c();
                throw th2;
            }
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f57715a = c0107d.c();
            throw th4;
        }
        this.f57715a = c0107d.c();
    }

    public e(d dVar) {
        this.f57722h = (byte) -1;
        this.f57723i = -1;
        this.f57715a = dVar.f931a;
    }
}
