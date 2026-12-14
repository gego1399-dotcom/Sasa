package Zc;

import android.content.Context;

/* loaded from: classes3.dex */
public final class d implements ed.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19240a;

    /* renamed from: b, reason: collision with root package name */
    public final ed.l f19241b;

    public /* synthetic */ d(ed.l lVar, int i10) {
        this.f19240a = i10;
        this.f19241b = lVar;
    }

    @Override // ed.n
    public /* bridge */ /* synthetic */ Object a() {
        switch (this.f19240a) {
            case 0:
                return new c((g) this.f19241b.a());
            default:
                return new v((r) this.f19241b.a());
        }
    }

    public d(Context context, int i10) {
        this.f19240a = i10;
        switch (i10) {
            case 3:
                G6.e eVar = new G6.e(context, 13);
                ed.l b7 = ed.l.b(new Ve.a(eVar, ed.l.b(y.f19294b), new V2.f(eVar, y.f19295c)));
                this.f19241b = ed.l.b(new V2.r(8, b7, ed.l.b(new d(b7, 1))));
                break;
            default:
                G6.e eVar2 = new G6.e(context, 13);
                this.f19241b = ed.l.b(new d(ed.l.b(new V2.r(eVar2, ed.l.b(k.f19258b), new V2.f(eVar2, k.f19259c))), 0));
                break;
        }
    }
}
