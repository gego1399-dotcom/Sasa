package q;

import A0.ViewOnAttachStateChangeListenerC0062f;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.widget.C1262x0;
import androidx.appcompat.widget.L0;
import androidx.appcompat.widget.O0;
import com.talabat.R;
import java.util.ArrayList;
import java.util.Iterator;
import o2.C4479d;

/* loaded from: classes3.dex */
public final class e extends s implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: b, reason: collision with root package name */
    public final Context f54105b;

    /* renamed from: c, reason: collision with root package name */
    public final int f54106c;

    /* renamed from: d, reason: collision with root package name */
    public final int f54107d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f54108e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f54109f;

    /* renamed from: j, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0062f f54113j;

    /* renamed from: k, reason: collision with root package name */
    public final C4479d f54114k;
    public View n;

    /* renamed from: o, reason: collision with root package name */
    public View f54116o;

    /* renamed from: p, reason: collision with root package name */
    public int f54117p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f54118q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f54119r;

    /* renamed from: s, reason: collision with root package name */
    public int f54120s;

    /* renamed from: t, reason: collision with root package name */
    public int f54121t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f54122v;

    /* renamed from: w, reason: collision with root package name */
    public v f54123w;

    /* renamed from: x, reason: collision with root package name */
    public ViewTreeObserver f54124x;

    /* renamed from: y, reason: collision with root package name */
    public PopupWindow.OnDismissListener f54125y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f54126z;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f54110g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f54111h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC4617c f54112i = new ViewTreeObserverOnGlobalLayoutListenerC4617c(this, 0);

    /* renamed from: l, reason: collision with root package name */
    public int f54115l = 0;
    public int m = 0;
    public boolean u = false;

    public e(Context context, View view, int i10, boolean z5) {
        int i11 = 6;
        this.f54113j = new ViewOnAttachStateChangeListenerC0062f(i11, this);
        this.f54114k = new C4479d(i11, this);
        this.f54105b = context;
        this.n = view;
        this.f54107d = i10;
        this.f54108e = z5;
        this.f54117p = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f54106c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f54109f = new Handler();
    }

    @Override // q.InterfaceC4612A
    public final boolean a() {
        ArrayList arrayList = this.f54111h;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).f54102a.f20397z.isShowing();
    }

    @Override // q.InterfaceC4612A
    public final void b() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.f54110g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((k) it.next());
        }
        arrayList.clear();
        View view = this.n;
        this.f54116o = view;
        if (view != null) {
            boolean z5 = this.f54124x == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f54124x = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f54112i);
            }
            this.f54116o.addOnAttachStateChangeListener(this.f54113j);
        }
    }

    @Override // q.w
    public final void c(k kVar, boolean z5) {
        ArrayList arrayList = this.f54111h;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (kVar == ((d) arrayList.get(i10)).f54103b) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        int i11 = i10 + 1;
        if (i11 < arrayList.size()) {
            ((d) arrayList.get(i11)).f54103b.c(false);
        }
        d dVar = (d) arrayList.remove(i10);
        k kVar2 = dVar.f54103b;
        O0 o02 = dVar.f54102a;
        androidx.appcompat.widget.C c2 = o02.f20397z;
        kVar2.r(this);
        if (this.f54126z) {
            L0.b(c2, null);
            c2.setAnimationStyle(0);
        }
        o02.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f54117p = ((d) arrayList.get(size2 - 1)).f54104c;
        } else {
            this.f54117p = this.n.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z5) {
                ((d) arrayList.get(0)).f54103b.c(false);
                return;
            }
            return;
        }
        dismiss();
        v vVar = this.f54123w;
        if (vVar != null) {
            vVar.c(kVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f54124x;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f54124x.removeGlobalOnLayoutListener(this.f54112i);
            }
            this.f54124x = null;
        }
        this.f54116o.removeOnAttachStateChangeListener(this.f54113j);
        this.f54125y.onDismiss();
    }

    @Override // q.w
    public final boolean d(SubMenuC4614C subMenuC4614C) {
        Iterator it = this.f54111h.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (subMenuC4614C == dVar.f54103b) {
                dVar.f54102a.f20377c.requestFocus();
                return true;
            }
        }
        if (!subMenuC4614C.hasVisibleItems()) {
            return false;
        }
        k(subMenuC4614C);
        v vVar = this.f54123w;
        if (vVar != null) {
            vVar.f(subMenuC4614C);
        }
        return true;
    }

    @Override // q.InterfaceC4612A
    public final void dismiss() {
        ArrayList arrayList = this.f54111h;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f54102a.f20397z.isShowing()) {
                    dVar.f54102a.dismiss();
                }
            }
        }
    }

    @Override // q.w
    public final void e() {
        Iterator it = this.f54111h.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f54102a.f20377c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((h) adapter).notifyDataSetChanged();
        }
    }

    @Override // q.w
    public final boolean i() {
        return false;
    }

    @Override // q.w
    public final void j(v vVar) {
        this.f54123w = vVar;
    }

    @Override // q.s
    public final void k(k kVar) {
        kVar.b(this, this.f54105b);
        if (a()) {
            u(kVar);
        } else {
            this.f54110g.add(kVar);
        }
    }

    @Override // q.s
    public final void m(View view) {
        if (this.n != view) {
            this.n = view;
            this.m = Gravity.getAbsoluteGravity(this.f54115l, view.getLayoutDirection());
        }
    }

    @Override // q.InterfaceC4612A
    public final C1262x0 n() {
        ArrayList arrayList = this.f54111h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) j0.f.d(1, arrayList)).f54102a.f20377c;
    }

    @Override // q.s
    public final void o(boolean z5) {
        this.u = z5;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f54111h;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i10);
            if (!dVar.f54102a.f20397z.isShowing()) {
                break;
            } else {
                i10++;
            }
        }
        if (dVar != null) {
            dVar.f54103b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // q.s
    public final void p(int i10) {
        if (this.f54115l != i10) {
            this.f54115l = i10;
            this.m = Gravity.getAbsoluteGravity(i10, this.n.getLayoutDirection());
        }
    }

    @Override // q.s
    public final void q(int i10) {
        this.f54118q = true;
        this.f54120s = i10;
    }

    @Override // q.s
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f54125y = onDismissListener;
    }

    @Override // q.s
    public final void s(boolean z5) {
        this.f54122v = z5;
    }

    @Override // q.s
    public final void t(int i10) {
        this.f54119r = true;
        this.f54121t = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0154, code lost:
    
        if (((r9.getWidth() + r10[0]) + r5) > r11.right) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0156, code lost:
    
        r13 = 0;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0159, code lost:
    
        r9 = 1;
        r13 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x015f, code lost:
    
        if ((r10[0] - r5) < 0) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(q.k r18) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.e.u(q.k):void");
    }
}
