package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.talabat.R;
import java.util.ArrayList;
import q.SubMenuC4614C;

/* renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1240m implements q.w {

    /* renamed from: a, reason: collision with root package name */
    public final Context f20546a;

    /* renamed from: b, reason: collision with root package name */
    public Context f20547b;

    /* renamed from: c, reason: collision with root package name */
    public q.k f20548c;

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f20549d;

    /* renamed from: e, reason: collision with root package name */
    public q.v f20550e;

    /* renamed from: h, reason: collision with root package name */
    public q.y f20553h;

    /* renamed from: i, reason: collision with root package name */
    public C1238l f20554i;

    /* renamed from: j, reason: collision with root package name */
    public Drawable f20555j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f20556k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f20557l;
    public boolean m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f20558o;

    /* renamed from: p, reason: collision with root package name */
    public int f20559p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f20560q;

    /* renamed from: s, reason: collision with root package name */
    public C1230h f20562s;

    /* renamed from: t, reason: collision with root package name */
    public C1230h f20563t;
    public RunnableC1234j u;

    /* renamed from: v, reason: collision with root package name */
    public C1232i f20564v;

    /* renamed from: f, reason: collision with root package name */
    public final int f20551f = R.layout.abc_action_menu_layout;

    /* renamed from: g, reason: collision with root package name */
    public final int f20552g = R.layout.abc_action_menu_item_layout;

    /* renamed from: r, reason: collision with root package name */
    public final SparseBooleanArray f20561r = new SparseBooleanArray();

    /* renamed from: w, reason: collision with root package name */
    public final C1246p f20565w = new C1246p(this);

    public C1240m(Context context) {
        this.f20546a = context;
        this.f20549d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [q.x] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View a(q.m mVar, View view, ViewGroup viewGroup) {
        View actionView = mVar.getActionView();
        if (actionView == null || mVar.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof q.x ? (q.x) view : (q.x) this.f20549d.inflate(this.f20552g, viewGroup, false);
            actionMenuItemView.d(mVar);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f20553h);
            if (this.f20564v == null) {
                this.f20564v = new C1232i(this);
            }
            actionMenuItemView2.setPopupCallback(this.f20564v);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(mVar.f54169C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C1244o)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    public final boolean b() {
        Object obj;
        RunnableC1234j runnableC1234j = this.u;
        if (runnableC1234j != null && (obj = this.f20553h) != null) {
            ((View) obj).removeCallbacks(runnableC1234j);
            this.u = null;
            return true;
        }
        C1230h c1230h = this.f20562s;
        if (c1230h == null) {
            return false;
        }
        if (c1230h.b()) {
            c1230h.f54212i.dismiss();
        }
        return true;
    }

    @Override // q.w
    public final void c(q.k kVar, boolean z5) {
        b();
        C1230h c1230h = this.f20563t;
        if (c1230h != null && c1230h.b()) {
            c1230h.f54212i.dismiss();
        }
        q.v vVar = this.f20550e;
        if (vVar != null) {
            vVar.c(kVar, z5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q.w
    public final boolean d(SubMenuC4614C subMenuC4614C) {
        boolean z5;
        if (subMenuC4614C.hasVisibleItems()) {
            SubMenuC4614C subMenuC4614C2 = subMenuC4614C;
            while (true) {
                q.k kVar = subMenuC4614C2.f54084A;
                if (kVar == this.f20548c) {
                    break;
                }
                subMenuC4614C2 = (SubMenuC4614C) kVar;
            }
            q.m mVar = subMenuC4614C2.f54085B;
            ViewGroup viewGroup = (ViewGroup) this.f20553h;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i10 = 0;
                while (true) {
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i10);
                    if ((childAt instanceof q.x) && ((q.x) childAt).getItemData() == mVar) {
                        view = childAt;
                        break;
                    }
                    i10++;
                }
            }
            if (view != null) {
                subMenuC4614C.f54085B.getClass();
                int size = subMenuC4614C.f54147f.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        z5 = false;
                        break;
                    }
                    MenuItem item = subMenuC4614C.getItem(i11);
                    if (item.isVisible() && item.getIcon() != null) {
                        z5 = true;
                        break;
                    }
                    i11++;
                }
                C1230h c1230h = new C1230h(this, this.f20547b, subMenuC4614C, view);
                this.f20563t = c1230h;
                c1230h.f54210g = z5;
                q.s sVar = c1230h.f54212i;
                if (sVar != null) {
                    sVar.o(z5);
                }
                C1230h c1230h2 = this.f20563t;
                if (!c1230h2.b()) {
                    if (c1230h2.f54208e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c1230h2.d(0, 0, false, false);
                }
                q.v vVar = this.f20550e;
                if (vVar != null) {
                    vVar.f(subMenuC4614C);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q.w
    public final void e() {
        int i10;
        ViewGroup viewGroup = (ViewGroup) this.f20553h;
        ArrayList arrayList = null;
        boolean z5 = false;
        if (viewGroup != null) {
            q.k kVar = this.f20548c;
            if (kVar != null) {
                kVar.i();
                ArrayList l10 = this.f20548c.l();
                int size = l10.size();
                i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    q.m mVar = (q.m) l10.get(i11);
                    if ((mVar.f54190x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i10);
                        q.m itemData = childAt instanceof q.x ? ((q.x) childAt).getItemData() : null;
                        View a2 = a(mVar, childAt, viewGroup);
                        if (mVar != itemData) {
                            a2.setPressed(false);
                            a2.jumpDrawablesToCurrentState();
                        }
                        if (a2 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a2.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a2);
                            }
                            ((ViewGroup) this.f20553h).addView(a2, i10);
                        }
                        i10++;
                    }
                }
            } else {
                i10 = 0;
            }
            while (i10 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i10) == this.f20554i) {
                    i10++;
                } else {
                    viewGroup.removeViewAt(i10);
                }
            }
        }
        ((View) this.f20553h).requestLayout();
        q.k kVar2 = this.f20548c;
        if (kVar2 != null) {
            kVar2.i();
            ArrayList arrayList2 = kVar2.f54150i;
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                q.n nVar = ((q.m) arrayList2.get(i12)).f54167A;
            }
        }
        q.k kVar3 = this.f20548c;
        if (kVar3 != null) {
            kVar3.i();
            arrayList = kVar3.f54151j;
        }
        if (this.f20557l && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z5 = !((q.m) arrayList.get(0)).f54169C;
            } else if (size3 > 0) {
                z5 = true;
            }
        }
        if (z5) {
            if (this.f20554i == null) {
                this.f20554i = new C1238l(this, this.f20546a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f20554i.getParent();
            if (viewGroup3 != this.f20553h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f20554i);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f20553h;
                C1238l c1238l = this.f20554i;
                actionMenuView.getClass();
                C1244o j10 = ActionMenuView.j();
                j10.f20568a = true;
                actionMenuView.addView(c1238l, j10);
            }
        } else {
            C1238l c1238l2 = this.f20554i;
            if (c1238l2 != null) {
                Object parent = c1238l2.getParent();
                Object obj = this.f20553h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f20554i);
                }
            }
        }
        ((ActionMenuView) this.f20553h).setOverflowReserved(this.f20557l);
    }

    @Override // q.w
    public final boolean f(q.m mVar) {
        return false;
    }

    @Override // q.w
    public final void g(Context context, q.k kVar) {
        this.f20547b = context;
        LayoutInflater.from(context);
        this.f20548c = kVar;
        Resources resources = context.getResources();
        if (!this.m) {
            this.f20557l = true;
        }
        int i10 = 2;
        this.n = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i11 > 600 || ((i11 > 960 && i12 > 720) || (i11 > 720 && i12 > 960))) {
            i10 = 5;
        } else if (i11 >= 500 || ((i11 > 640 && i12 > 480) || (i11 > 480 && i12 > 640))) {
            i10 = 4;
        } else if (i11 >= 360) {
            i10 = 3;
        }
        this.f20559p = i10;
        int i13 = this.n;
        if (this.f20557l) {
            if (this.f20554i == null) {
                C1238l c1238l = new C1238l(this, this.f20546a);
                this.f20554i = c1238l;
                if (this.f20556k) {
                    c1238l.setImageDrawable(this.f20555j);
                    this.f20555j = null;
                    this.f20556k = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f20554i.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i13 -= this.f20554i.getMeasuredWidth();
        } else {
            this.f20554i = null;
        }
        this.f20558o = i13;
        float f6 = resources.getDisplayMetrics().density;
    }

    @Override // q.w
    public final boolean h(q.m mVar) {
        return false;
    }

    @Override // q.w
    public final boolean i() {
        int i10;
        ArrayList arrayList;
        int i11;
        boolean z5;
        C1240m c1240m = this;
        q.k kVar = c1240m.f20548c;
        if (kVar != null) {
            arrayList = kVar.l();
            i10 = arrayList.size();
        } else {
            i10 = 0;
            arrayList = null;
        }
        int i12 = c1240m.f20559p;
        int i13 = c1240m.f20558o;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c1240m.f20553h;
        int i14 = 0;
        boolean z6 = false;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i11 = 2;
            z5 = true;
            if (i14 >= i10) {
                break;
            }
            q.m mVar = (q.m) arrayList.get(i14);
            int i17 = mVar.f54191y;
            if ((i17 & 2) == 2) {
                i15++;
            } else if ((i17 & 1) == 1) {
                i16++;
            } else {
                z6 = true;
            }
            if (c1240m.f20560q && mVar.f54169C) {
                i12 = 0;
            }
            i14++;
        }
        if (c1240m.f20557l && (z6 || i16 + i15 > i12)) {
            i12--;
        }
        int i18 = i12 - i15;
        SparseBooleanArray sparseBooleanArray = c1240m.f20561r;
        sparseBooleanArray.clear();
        int i19 = 0;
        int i20 = 0;
        while (i19 < i10) {
            q.m mVar2 = (q.m) arrayList.get(i19);
            int i21 = mVar2.f54191y;
            boolean z10 = (i21 & 2) == i11 ? z5 : false;
            int i22 = mVar2.f54171b;
            if (z10) {
                View a2 = c1240m.a(mVar2, null, viewGroup);
                a2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a2.getMeasuredWidth();
                i13 -= measuredWidth;
                if (i20 == 0) {
                    i20 = measuredWidth;
                }
                if (i22 != 0) {
                    sparseBooleanArray.put(i22, z5);
                }
                mVar2.f(z5);
            } else if ((i21 & 1) == z5) {
                boolean z11 = sparseBooleanArray.get(i22);
                boolean z12 = ((i18 > 0 || z11) && i13 > 0) ? z5 : false;
                if (z12) {
                    View a10 = c1240m.a(mVar2, null, viewGroup);
                    a10.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a10.getMeasuredWidth();
                    i13 -= measuredWidth2;
                    if (i20 == 0) {
                        i20 = measuredWidth2;
                    }
                    z12 &= i13 + i20 > 0;
                }
                if (z12 && i22 != 0) {
                    sparseBooleanArray.put(i22, true);
                } else if (z11) {
                    sparseBooleanArray.put(i22, false);
                    for (int i23 = 0; i23 < i19; i23++) {
                        q.m mVar3 = (q.m) arrayList.get(i23);
                        if (mVar3.f54171b == i22) {
                            if ((mVar3.f54190x & 32) == 32) {
                                i18++;
                            }
                            mVar3.f(false);
                        }
                    }
                }
                if (z12) {
                    i18--;
                }
                mVar2.f(z12);
            } else {
                mVar2.f(false);
                i19++;
                i11 = 2;
                c1240m = this;
                z5 = true;
            }
            i19++;
            i11 = 2;
            c1240m = this;
            z5 = true;
        }
        return z5;
    }

    @Override // q.w
    public final void j(q.v vVar) {
        throw null;
    }

    public final boolean k() {
        C1230h c1230h = this.f20562s;
        return c1230h != null && c1230h.b();
    }

    public final boolean l() {
        q.k kVar;
        if (!this.f20557l || k() || (kVar = this.f20548c) == null || this.f20553h == null || this.u != null) {
            return false;
        }
        kVar.i();
        if (kVar.f54151j.isEmpty()) {
            return false;
        }
        RunnableC1234j runnableC1234j = new RunnableC1234j(this, new C1230h(this, this.f20547b, this.f20548c, this.f20554i));
        this.u = runnableC1234j;
        ((View) this.f20553h).post(runnableC1234j);
        return true;
    }
}
