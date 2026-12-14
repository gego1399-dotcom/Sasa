package tk;

import Ek.f;
import sk.l;
import sk.m;
import zk.C5431b;
import zk.C5435f;

/* renamed from: tk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4891c implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4893e f55259b;

    public /* synthetic */ C4891c(C4893e c4893e, int i10) {
        this.f55258a = i10;
        this.f55259b = c4893e;
    }

    private final void a(C5435f c5435f, Object obj) {
    }

    private final void c(C5435f c5435f, f fVar) {
    }

    private final void f(C5435f c5435f, f fVar) {
    }

    private final void g(C5435f c5435f, f fVar) {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    private final void k(C5435f c5435f, C5431b c5431b, C5435f c5435f2) {
    }

    private final void l(C5435f c5435f, C5431b c5431b, C5435f c5435f2) {
    }

    private final void m(C5435f c5435f, C5431b c5431b, C5435f c5435f2) {
    }

    @Override // sk.l
    public final void b() {
        int i10 = this.f55258a;
    }

    @Override // sk.l
    public final void d(C5435f c5435f, C5431b c5431b, C5435f c5435f2) {
        int i10 = this.f55258a;
    }

    @Override // sk.l
    public final l e(C5431b c5431b, C5435f c5435f) {
        switch (this.f55258a) {
        }
        return null;
    }

    @Override // sk.l
    public final void t(C5435f c5435f, f fVar) {
        int i10 = this.f55258a;
    }

    @Override // sk.l
    public final m v(C5435f c5435f) {
        switch (this.f55258a) {
            case 0:
                String b7 = c5435f.b();
                if ("d1".equals(b7)) {
                    return new C4890b(this, 0);
                }
                if ("d2".equals(b7)) {
                    return new C4890b(this, 1);
                }
                return null;
            case 1:
                if ("b".equals(c5435f.b())) {
                    return new C4890b(this, 2);
                }
                return null;
            default:
                String b8 = c5435f.b();
                if ("data".equals(b8) || "filePartClassNames".equals(b8)) {
                    return new C4892d(this, 0);
                }
                if ("strings".equals(b8)) {
                    return new C4892d(this, 1);
                }
                return null;
        }
    }

    @Override // sk.l
    public final void y(C5435f c5435f, Object obj) {
        switch (this.f55258a) {
            case 0:
                String b7 = c5435f.b();
                boolean equals = "k".equals(b7);
                C4893e c4893e = this.f55259b;
                if (!equals) {
                    if (!"mv".equals(b7)) {
                        if (!"xs".equals(b7)) {
                            if (!"xi".equals(b7)) {
                                "pn".equals(b7);
                                break;
                            } else if (obj instanceof Integer) {
                                c4893e.f55266c = ((Integer) obj).intValue();
                                break;
                            }
                        } else if (obj instanceof String) {
                            String str = (String) obj;
                            if (!str.isEmpty()) {
                                c4893e.f55265b = str;
                                break;
                            }
                        }
                    } else if (obj instanceof int[]) {
                        c4893e.f55264a = (int[]) obj;
                        break;
                    }
                } else if (obj instanceof Integer) {
                    EnumC4889a enumC4889a = (EnumC4889a) EnumC4889a.f55247b.get((Integer) obj);
                    if (enumC4889a == null) {
                        enumC4889a = EnumC4889a.UNKNOWN;
                    }
                    c4893e.f55270g = enumC4889a;
                    break;
                }
                break;
            case 1:
                break;
            default:
                String b8 = c5435f.b();
                boolean equals2 = "version".equals(b8);
                C4893e c4893e2 = this.f55259b;
                if (!equals2) {
                    if ("multifileClassName".equals(b8)) {
                        c4893e2.f55265b = obj instanceof String ? (String) obj : null;
                        break;
                    }
                } else if (obj instanceof int[]) {
                    c4893e2.f55264a = (int[]) obj;
                    break;
                }
                break;
        }
    }
}
