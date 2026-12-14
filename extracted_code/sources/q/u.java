package q;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.talabat.R;

/* loaded from: classes3.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public final Context f54204a;

    /* renamed from: b, reason: collision with root package name */
    public final k f54205b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f54206c;

    /* renamed from: d, reason: collision with root package name */
    public final int f54207d;

    /* renamed from: e, reason: collision with root package name */
    public View f54208e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f54210g;

    /* renamed from: h, reason: collision with root package name */
    public v f54211h;

    /* renamed from: i, reason: collision with root package name */
    public s f54212i;

    /* renamed from: j, reason: collision with root package name */
    public PopupWindow.OnDismissListener f54213j;

    /* renamed from: f, reason: collision with root package name */
    public int f54209f = 8388611;

    /* renamed from: k, reason: collision with root package name */
    public final t f54214k = new t(this);

    public u(Context context, k kVar, View view, boolean z5, int i10, int i11) {
        this.f54204a = context;
        this.f54205b = kVar;
        this.f54208e = view;
        this.f54206c = z5;
        this.f54207d = i10;
    }

    public final s a() {
        s viewOnKeyListenerC4613B;
        if (this.f54212i == null) {
            Context context = this.f54204a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC4613B = new e(context, this.f54208e, this.f54207d, this.f54206c);
            } else {
                viewOnKeyListenerC4613B = new ViewOnKeyListenerC4613B(this.f54204a, this.f54205b, this.f54208e, this.f54207d, this.f54206c);
            }
            viewOnKeyListenerC4613B.k(this.f54205b);
            viewOnKeyListenerC4613B.r(this.f54214k);
            viewOnKeyListenerC4613B.m(this.f54208e);
            viewOnKeyListenerC4613B.j(this.f54211h);
            viewOnKeyListenerC4613B.o(this.f54210g);
            viewOnKeyListenerC4613B.p(this.f54209f);
            this.f54212i = viewOnKeyListenerC4613B;
        }
        return this.f54212i;
    }

    public final boolean b() {
        s sVar = this.f54212i;
        return sVar != null && sVar.a();
    }

    public void c() {
        this.f54212i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f54213j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i10, int i11, boolean z5, boolean z6) {
        s a2 = a();
        a2.s(z6);
        if (z5) {
            if ((Gravity.getAbsoluteGravity(this.f54209f, this.f54208e.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f54208e.getWidth();
            }
            a2.q(i10);
            a2.t(i11);
            int i12 = (int) ((this.f54204a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a2.f54202a = new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12);
        }
        a2.b();
    }
}
