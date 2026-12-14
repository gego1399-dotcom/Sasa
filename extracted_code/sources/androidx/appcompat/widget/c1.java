package androidx.appcompat.widget;

import android.view.MenuItem;
import androidx.fragment.app.C1293a0;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class c1 implements q.i, InterfaceC1248q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Toolbar f20496a;

    public /* synthetic */ c1(Toolbar toolbar) {
        this.f20496a = toolbar;
    }

    @Override // q.i
    public boolean a(q.k kVar, MenuItem menuItem) {
        q.i iVar = this.f20496a.mMenuBuilderCallback;
        return iVar != null && iVar.a(kVar, menuItem);
    }

    @Override // q.i
    public void b(q.k kVar) {
        Toolbar toolbar = this.f20496a;
        C1240m c1240m = toolbar.mMenuView.f20314t;
        if (c1240m == null || !c1240m.k()) {
            Iterator it = toolbar.mMenuHostHelper.f13200b.iterator();
            while (it.hasNext()) {
                ((C1293a0) ((R1.r) it.next())).f21477a.t(kVar);
            }
        }
        q.i iVar = toolbar.mMenuBuilderCallback;
        if (iVar != null) {
            iVar.b(kVar);
        }
    }
}
