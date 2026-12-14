package y4;

/* loaded from: classes3.dex */
public final class z extends v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58353a;

    /* renamed from: b, reason: collision with root package name */
    public u f58354b;

    public /* synthetic */ z() {
        this.f58353a = 1;
    }

    @Override // y4.v, y4.s
    public void a(u uVar) {
        switch (this.f58353a) {
            case 0:
                C5306A c5306a = (C5306A) this.f58354b;
                c5306a.f58240E.remove(uVar);
                if (!c5306a.s()) {
                    c5306a.x(c5306a, t.f58316L0, false);
                    c5306a.f58338r = true;
                    c5306a.x(c5306a, t.f58315K0, false);
                    break;
                }
                break;
        }
    }

    @Override // y4.v, y4.s
    public void d(u uVar) {
        switch (this.f58353a) {
            case 1:
                C5306A c5306a = (C5306A) this.f58354b;
                int i10 = c5306a.f58242G - 1;
                c5306a.f58242G = i10;
                if (i10 == 0) {
                    c5306a.f58243H = false;
                    c5306a.m();
                }
                uVar.B(this);
                break;
            case 2:
                this.f58354b.E();
                uVar.B(this);
                break;
        }
    }

    @Override // y4.v, y4.s
    public void e(u uVar) {
        switch (this.f58353a) {
            case 1:
                C5306A c5306a = (C5306A) this.f58354b;
                if (!c5306a.f58243H) {
                    c5306a.M();
                    c5306a.f58243H = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ z(u uVar, int i10) {
        this.f58353a = i10;
        this.f58354b = uVar;
    }
}
