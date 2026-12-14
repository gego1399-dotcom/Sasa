package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import com.talabat.R;
import q.SubMenuC4614C;

/* renamed from: androidx.appcompat.widget.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1230h extends q.u {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f20505l = 0;
    public final /* synthetic */ C1240m m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230h(C1240m c1240m, Context context, q.k kVar, View view) {
        super(context, kVar, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = c1240m;
        this.f54209f = 8388613;
        C1246p c1246p = c1240m.f20565w;
        this.f54211h = c1246p;
        q.s sVar = this.f54212i;
        if (sVar != null) {
            sVar.j(c1246p);
        }
    }

    @Override // q.u
    public final void c() {
        switch (this.f20505l) {
            case 0:
                C1240m c1240m = this.m;
                c1240m.f20563t = null;
                c1240m.getClass();
                super.c();
                break;
            default:
                C1240m c1240m2 = this.m;
                q.k kVar = c1240m2.f20548c;
                if (kVar != null) {
                    kVar.c(true);
                }
                c1240m2.f20562s = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230h(C1240m c1240m, Context context, SubMenuC4614C subMenuC4614C, View view) {
        super(context, subMenuC4614C, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = c1240m;
        if ((subMenuC4614C.f54085B.f54190x & 32) != 32) {
            View view2 = c1240m.f20554i;
            this.f54208e = view2 == null ? (View) c1240m.f20553h : view2;
        }
        C1246p c1246p = c1240m.f20565w;
        this.f54211h = c1246p;
        q.s sVar = this.f54212i;
        if (sVar != null) {
            sVar.j(c1246p);
        }
    }
}
