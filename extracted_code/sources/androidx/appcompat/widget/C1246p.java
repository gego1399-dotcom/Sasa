package androidx.appcompat.widget;

import android.view.MenuItem;
import l.C4089H;
import q.SubMenuC4614C;

/* renamed from: androidx.appcompat.widget.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1246p implements q.i, q.v, InterfaceC1219b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f20580a;

    public /* synthetic */ C1246p(Object obj) {
        this.f20580a = obj;
    }

    @Override // q.i
    public boolean a(q.k kVar, MenuItem menuItem) {
        boolean onMenuItemSelected;
        InterfaceC1248q interfaceC1248q = ((ActionMenuView) this.f20580a).f20309A;
        if (interfaceC1248q != null) {
            Toolbar toolbar = ((c1) interfaceC1248q).f20496a;
            if (toolbar.mMenuHostHelper.c(menuItem)) {
                onMenuItemSelected = true;
            } else {
                g1 g1Var = toolbar.mOnMenuItemClickListener;
                onMenuItemSelected = g1Var != null ? ((C4089H) g1Var).f51022a.f51024b.onMenuItemSelected(0, menuItem) : false;
            }
            if (onMenuItemSelected) {
                return true;
            }
        }
        return false;
    }

    @Override // q.i
    public void b(q.k kVar) {
        q.i iVar = ((ActionMenuView) this.f20580a).f20315v;
        if (iVar != null) {
            iVar.b(kVar);
        }
    }

    @Override // q.v
    public void c(q.k kVar, boolean z5) {
        if (kVar instanceof SubMenuC4614C) {
            ((SubMenuC4614C) kVar).f54084A.k().c(false);
        }
        q.v vVar = ((C1240m) this.f20580a).f20550e;
        if (vVar != null) {
            vVar.c(kVar, z5);
        }
    }

    public void d(int i10) {
    }

    public void e(int i10, float f6) {
    }

    @Override // q.v
    public boolean f(q.k kVar) {
        C1240m c1240m = (C1240m) this.f20580a;
        if (kVar == c1240m.f20548c) {
            return false;
        }
        ((SubMenuC4614C) kVar).f54085B.getClass();
        c1240m.getClass();
        q.v vVar = c1240m.f20550e;
        if (vVar != null) {
            return vVar.f(kVar);
        }
        return false;
    }

    public void g(int i10) {
    }
}
