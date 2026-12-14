package xk;

import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0122t;
import Ak.x;
import com.adjust.sdk.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import uk.C4982a;

/* loaded from: classes4.dex */
public final class i extends AbstractC0120q {
    public static final i m;
    public static final C4982a n = new C4982a(28);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f57739a;

    /* renamed from: b, reason: collision with root package name */
    public int f57740b;

    /* renamed from: c, reason: collision with root package name */
    public int f57741c;

    /* renamed from: d, reason: collision with root package name */
    public int f57742d;

    /* renamed from: e, reason: collision with root package name */
    public Object f57743e;

    /* renamed from: f, reason: collision with root package name */
    public h f57744f;

    /* renamed from: g, reason: collision with root package name */
    public List f57745g;

    /* renamed from: h, reason: collision with root package name */
    public int f57746h;

    /* renamed from: i, reason: collision with root package name */
    public List f57747i;

    /* renamed from: j, reason: collision with root package name */
    public int f57748j;

    /* renamed from: k, reason: collision with root package name */
    public byte f57749k;

    /* renamed from: l, reason: collision with root package name */
    public int f57750l;

    static {
        i iVar = new i();
        m = iVar;
        iVar.f57741c = 1;
        iVar.f57742d = 0;
        iVar.f57743e = "";
        iVar.f57744f = h.NONE;
        List list = Collections.EMPTY_LIST;
        iVar.f57745g = list;
        iVar.f57747i = list;
    }

    public i() {
        this.f57746h = -1;
        this.f57748j = -1;
        this.f57749k = (byte) -1;
        this.f57750l = -1;
        this.f57739a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        AbstractC0108e abstractC0108e;
        int i10 = this.f57750l;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f57740b & 1) == 1 ? C0111h.d(1, this.f57741c) : 0;
        if ((this.f57740b & 2) == 2) {
            d7 += C0111h.d(2, this.f57742d);
        }
        if ((this.f57740b & 8) == 8) {
            d7 += C0111h.c(3, this.f57744f.f57738a);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f57745g.size(); i12++) {
            i11 += C0111h.e(((Integer) this.f57745g.get(i12)).intValue());
        }
        int i13 = d7 + i11;
        if (!this.f57745g.isEmpty()) {
            i13 = i13 + 1 + C0111h.e(i11);
        }
        this.f57746h = i11;
        int i14 = 0;
        for (int i15 = 0; i15 < this.f57747i.size(); i15++) {
            i14 += C0111h.e(((Integer) this.f57747i.get(i15)).intValue());
        }
        int i16 = i13 + i14;
        if (!this.f57747i.isEmpty()) {
            i16 = i16 + 1 + C0111h.e(i14);
        }
        this.f57748j = i14;
        if ((this.f57740b & 4) == 4) {
            Object obj = this.f57743e;
            if (obj instanceof String) {
                try {
                    abstractC0108e = new x(((String) obj).getBytes(Constants.ENCODING));
                    this.f57743e = abstractC0108e;
                } catch (UnsupportedEncodingException e10) {
                    throw new RuntimeException("UTF-8 not supported?", e10);
                }
            } else {
                abstractC0108e = (AbstractC0108e) obj;
            }
            i16 += abstractC0108e.size() + C0111h.h(abstractC0108e.size()) + C0111h.j(6);
        }
        int size = this.f57739a.size() + i16;
        this.f57750l = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return g.e();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        g e10 = g.e();
        e10.f(this);
        return e10;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        AbstractC0108e abstractC0108e;
        a();
        if ((this.f57740b & 1) == 1) {
            c0111h.C(1, this.f57741c);
        }
        if ((this.f57740b & 2) == 2) {
            c0111h.C(2, this.f57742d);
        }
        if ((this.f57740b & 8) == 8) {
            c0111h.B(3, this.f57744f.f57738a);
        }
        if (this.f57745g.size() > 0) {
            c0111h.L(34);
            c0111h.L(this.f57746h);
        }
        for (int i10 = 0; i10 < this.f57745g.size(); i10++) {
            c0111h.D(((Integer) this.f57745g.get(i10)).intValue());
        }
        if (this.f57747i.size() > 0) {
            c0111h.L(42);
            c0111h.L(this.f57748j);
        }
        for (int i11 = 0; i11 < this.f57747i.size(); i11++) {
            c0111h.D(((Integer) this.f57747i.get(i11)).intValue());
        }
        if ((this.f57740b & 4) == 4) {
            Object obj = this.f57743e;
            if (obj instanceof String) {
                try {
                    abstractC0108e = new x(((String) obj).getBytes(Constants.ENCODING));
                    this.f57743e = abstractC0108e;
                } catch (UnsupportedEncodingException e10) {
                    throw new RuntimeException("UTF-8 not supported?", e10);
                }
            } else {
                abstractC0108e = (AbstractC0108e) obj;
            }
            c0111h.N(6, 2);
            c0111h.L(abstractC0108e.size());
            c0111h.H(abstractC0108e);
        }
        c0111h.H(this.f57739a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        if (this.f57749k == 1) {
            return true;
        }
        this.f57749k = (byte) 1;
        return true;
    }

    public i(C0109f c0109f) {
        h hVar;
        this.f57746h = -1;
        this.f57748j = -1;
        this.f57749k = (byte) -1;
        this.f57750l = -1;
        this.f57741c = 1;
        boolean z5 = false;
        this.f57742d = 0;
        this.f57743e = "";
        h hVar2 = h.NONE;
        this.f57744f = hVar2;
        List list = Collections.EMPTY_LIST;
        this.f57745g = list;
        this.f57747i = list;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        int i10 = 0;
        while (!z5) {
            try {
                try {
                    int n3 = c0109f.n();
                    if (n3 != 0) {
                        if (n3 == 8) {
                            this.f57740b |= 1;
                            this.f57741c = c0109f.k();
                        } else if (n3 == 16) {
                            this.f57740b |= 2;
                            this.f57742d = c0109f.k();
                        } else if (n3 == 24) {
                            int k10 = c0109f.k();
                            if (k10 == 0) {
                                hVar = hVar2;
                            } else if (k10 != 1) {
                                hVar = k10 != 2 ? null : h.DESC_TO_CLASS_ID;
                            } else {
                                hVar = h.INTERNAL_TO_CLASS_ID;
                            }
                            if (hVar == null) {
                                t9.L(n3);
                                t9.L(k10);
                            } else {
                                this.f57740b |= 8;
                                this.f57744f = hVar;
                            }
                        } else if (n3 == 32) {
                            if ((i10 & 16) != 16) {
                                this.f57745g = new ArrayList();
                                i10 |= 16;
                            }
                            this.f57745g.add(Integer.valueOf(c0109f.k()));
                        } else if (n3 == 34) {
                            int d7 = c0109f.d(c0109f.k());
                            if ((i10 & 16) != 16 && c0109f.b() > 0) {
                                this.f57745g = new ArrayList();
                                i10 |= 16;
                            }
                            while (c0109f.b() > 0) {
                                this.f57745g.add(Integer.valueOf(c0109f.k()));
                            }
                            c0109f.c(d7);
                        } else if (n3 == 40) {
                            if ((i10 & 32) != 32) {
                                this.f57747i = new ArrayList();
                                i10 |= 32;
                            }
                            this.f57747i.add(Integer.valueOf(c0109f.k()));
                        } else if (n3 == 42) {
                            int d8 = c0109f.d(c0109f.k());
                            if ((i10 & 32) != 32 && c0109f.b() > 0) {
                                this.f57747i = new ArrayList();
                                i10 |= 32;
                            }
                            while (c0109f.b() > 0) {
                                this.f57747i.add(Integer.valueOf(c0109f.k()));
                            }
                            c0109f.c(d8);
                        } else if (n3 != 50) {
                            if (!c0109f.q(n3, t9)) {
                            }
                        } else {
                            x e10 = c0109f.e();
                            this.f57740b |= 4;
                            this.f57743e = e10;
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    if ((i10 & 16) == 16) {
                        this.f57745g = Collections.unmodifiableList(this.f57745g);
                    }
                    if ((i10 & 32) == 32) {
                        this.f57747i = Collections.unmodifiableList(this.f57747i);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f57739a = c0107d.c();
                        throw th3;
                    }
                    this.f57739a = c0107d.c();
                    throw th2;
                }
            } catch (C0122t e11) {
                e11.f944a = this;
                throw e11;
            } catch (IOException e12) {
                C0122t c0122t = new C0122t(e12.getMessage());
                c0122t.f944a = this;
                throw c0122t;
            }
        }
        if ((i10 & 16) == 16) {
            this.f57745g = Collections.unmodifiableList(this.f57745g);
        }
        if ((i10 & 32) == 32) {
            this.f57747i = Collections.unmodifiableList(this.f57747i);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f57739a = c0107d.c();
            throw th4;
        }
        this.f57739a = c0107d.c();
    }

    public i(g gVar) {
        this.f57746h = -1;
        this.f57748j = -1;
        this.f57749k = (byte) -1;
        this.f57750l = -1;
        this.f57739a = gVar.f931a;
    }
}
