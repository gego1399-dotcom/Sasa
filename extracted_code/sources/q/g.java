package q;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import l.C4097d;
import l.C4100g;
import l.DialogInterfaceC4101h;

/* loaded from: classes3.dex */
public final class g implements w, AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Context f54129a;

    /* renamed from: b, reason: collision with root package name */
    public LayoutInflater f54130b;

    /* renamed from: c, reason: collision with root package name */
    public k f54131c;

    /* renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f54132d;

    /* renamed from: e, reason: collision with root package name */
    public v f54133e;

    /* renamed from: f, reason: collision with root package name */
    public f f54134f;

    public g(Context context) {
        this.f54129a = context;
        this.f54130b = LayoutInflater.from(context);
    }

    @Override // q.w
    public final void c(k kVar, boolean z5) {
        v vVar = this.f54133e;
        if (vVar != null) {
            vVar.c(kVar, z5);
        }
    }

    @Override // q.w
    public final boolean d(SubMenuC4614C subMenuC4614C) {
        boolean hasVisibleItems = subMenuC4614C.hasVisibleItems();
        Context context = subMenuC4614C.f54142a;
        if (!hasVisibleItems) {
            return false;
        }
        l lVar = new l();
        lVar.f54164a = subMenuC4614C;
        C4100g c4100g = new C4100g(context);
        g gVar = new g(c4100g.getContext());
        lVar.f54166c = gVar;
        gVar.f54133e = lVar;
        subMenuC4614C.b(gVar, context);
        g gVar2 = lVar.f54166c;
        if (gVar2.f54134f == null) {
            gVar2.f54134f = new f(gVar2);
        }
        f fVar = gVar2.f54134f;
        C4097d c4097d = c4100g.f51108a;
        c4097d.m = fVar;
        c4097d.n = lVar;
        View view = subMenuC4614C.f54154o;
        if (view != null) {
            c4097d.f51068e = view;
        } else {
            c4097d.f51066c = subMenuC4614C.n;
            c4100g.setTitle(subMenuC4614C.m);
        }
        c4097d.f51075l = lVar;
        DialogInterfaceC4101h create = c4100g.create();
        lVar.f54165b = create;
        create.setOnDismissListener(lVar);
        WindowManager.LayoutParams attributes = lVar.f54165b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        lVar.f54165b.show();
        v vVar = this.f54133e;
        if (vVar == null) {
            return true;
        }
        vVar.f(subMenuC4614C);
        return true;
    }

    @Override // q.w
    public final void e() {
        f fVar = this.f54134f;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // q.w
    public final boolean f(m mVar) {
        return false;
    }

    @Override // q.w
    public final void g(Context context, k kVar) {
        if (this.f54129a != null) {
            this.f54129a = context;
            if (this.f54130b == null) {
                this.f54130b = LayoutInflater.from(context);
            }
        }
        this.f54131c = kVar;
        f fVar = this.f54134f;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // q.w
    public final boolean h(m mVar) {
        return false;
    }

    @Override // q.w
    public final boolean i() {
        return false;
    }

    @Override // q.w
    public final void j(v vVar) {
        throw null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f54131c.q(this.f54134f.getItem(i10), this, 0);
    }
}
