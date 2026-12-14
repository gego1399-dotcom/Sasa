package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import q.AbstractC4616b;
import q.InterfaceC4612A;

/* renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1236k extends A0 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f20530j = 1;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f20531k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1236k(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f20531k = actionMenuItemView;
    }

    @Override // androidx.appcompat.widget.A0
    public final InterfaceC4612A b() {
        C1230h c1230h;
        switch (this.f20530j) {
            case 0:
                C1230h c1230h2 = ((C1238l) this.f20531k).f20545a.f20562s;
                if (c1230h2 == null) {
                    return null;
                }
                return c1230h2.a();
            default:
                AbstractC4616b abstractC4616b = ((ActionMenuItemView) this.f20531k).f20219f;
                if (abstractC4616b == null || (c1230h = ((C1232i) abstractC4616b).f20506a.f20563t) == null) {
                    return null;
                }
                return c1230h.a();
        }
    }

    @Override // androidx.appcompat.widget.A0
    public final boolean c() {
        InterfaceC4612A b7;
        switch (this.f20530j) {
            case 0:
                ((C1238l) this.f20531k).f20545a.l();
                return true;
            default:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f20531k;
                q.j jVar = actionMenuItemView.f20217d;
                return jVar != null && jVar.a(actionMenuItemView.f20214a) && (b7 = b()) != null && b7.a();
        }
    }

    @Override // androidx.appcompat.widget.A0
    public boolean d() {
        switch (this.f20530j) {
            case 0:
                C1240m c1240m = ((C1238l) this.f20531k).f20545a;
                if (c1240m.u != null) {
                    return false;
                }
                c1240m.b();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1236k(C1238l c1238l, C1238l c1238l2) {
        super(c1238l2);
        this.f20531k = c1238l;
    }
}
