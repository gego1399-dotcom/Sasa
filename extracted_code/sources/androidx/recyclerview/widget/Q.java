package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

/* loaded from: classes3.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public boolean f22070a;

    /* renamed from: b, reason: collision with root package name */
    public int f22071b;

    /* renamed from: c, reason: collision with root package name */
    public int f22072c;

    /* renamed from: d, reason: collision with root package name */
    public int f22073d;

    /* renamed from: e, reason: collision with root package name */
    public int f22074e;

    /* renamed from: f, reason: collision with root package name */
    public int f22075f;

    /* renamed from: g, reason: collision with root package name */
    public int f22076g;

    /* renamed from: h, reason: collision with root package name */
    public int f22077h;

    /* renamed from: i, reason: collision with root package name */
    public int f22078i;

    /* renamed from: j, reason: collision with root package name */
    public int f22079j;

    /* renamed from: k, reason: collision with root package name */
    public List f22080k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f22081l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.f22080k.size();
        View view2 = null;
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            View view3 = ((G0) this.f22080k.get(i11)).itemView;
            C1383p0 c1383p0 = (C1383p0) view3.getLayoutParams();
            if (view3 != view && !c1383p0.f22294a.isRemoved() && (layoutPosition = (c1383p0.f22294a.getLayoutPosition() - this.f22073d) * this.f22074e) >= 0 && layoutPosition < i10) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i10 = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.f22073d = -1;
        } else {
            this.f22073d = ((C1383p0) view2.getLayoutParams()).f22294a.getLayoutPosition();
        }
    }

    public final View b(v0 v0Var) {
        List list = this.f22080k;
        if (list == null) {
            View view = v0Var.k(this.f22073d, Long.MAX_VALUE).itemView;
            this.f22073d += this.f22074e;
            return view;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = ((G0) this.f22080k.get(i10)).itemView;
            C1383p0 c1383p0 = (C1383p0) view2.getLayoutParams();
            if (!c1383p0.f22294a.isRemoved() && this.f22073d == c1383p0.f22294a.getLayoutPosition()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
