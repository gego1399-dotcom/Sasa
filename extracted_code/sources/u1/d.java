package U1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.talabat.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class d extends FrameLayout {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f15991c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f15992a;

    /* renamed from: b, reason: collision with root package name */
    public c f15993b;

    public d(Context context, List list) {
        super(context);
        this.f15992a = new ArrayList();
        setProtections(list);
    }

    private g getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof g) {
            return (g) tag;
        }
        g gVar = new g(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, gVar);
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3 A[LOOP:0: B:7:0x0028->B:21:0x00b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r13 = this;
            java.util.ArrayList r0 = r13.f15992a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lc
            r13.b()
            return
        Lc:
            U1.g r1 = r13.getOrInstallSystemBarStateMonitor()
            r13.b()
            U1.c r2 = new U1.c
            r2.<init>(r1, r0)
            r13.f15993b = r2
            int r0 = r13.getChildCount()
            U1.c r1 = r13.f15993b
            java.util.ArrayList r1 = r1.f15985a
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L28:
            if (r3 >= r1) goto Lc4
            U1.c r4 = r13.f15993b
            java.util.ArrayList r4 = r4.f15985a
            java.lang.Object r4 = r4.get(r3)
            U1.a r4 = (U1.a) r4
            android.content.Context r5 = r13.getContext()
            int r6 = r3 + r0
            U1.b r7 = r4.f15969b
            int r4 = r4.f15968a
            r8 = 1
            r9 = 8
            r10 = -1
            if (r4 == r8) goto L69
            r8 = 2
            if (r4 == r8) goto L64
            r8 = 4
            if (r4 == r8) goto L5d
            if (r4 != r9) goto L51
            int r4 = r7.f15977b
            r8 = 80
            goto L6d
        L51:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unexpected side: "
            java.lang.String r1 = j0.f.f(r4, r1)
            r0.<init>(r1)
            throw r0
        L5d:
            int r4 = r7.f15976a
            r8 = 5
        L60:
            r12 = r10
            r10 = r4
            r4 = r12
            goto L6d
        L64:
            int r4 = r7.f15977b
            r8 = 48
            goto L6d
        L69:
            int r4 = r7.f15976a
            r8 = 3
            goto L60
        L6d:
            android.widget.FrameLayout$LayoutParams r11 = new android.widget.FrameLayout$LayoutParams
            r11.<init>(r10, r4, r8)
            I1.b r4 = r7.f15978c
            int r8 = r4.f6917a
            r11.leftMargin = r8
            int r8 = r4.f6918b
            r11.topMargin = r8
            int r8 = r4.f6919c
            r11.rightMargin = r8
            int r4 = r4.f6920d
            r11.bottomMargin = r4
            android.view.View r4 = new android.view.View
            r4.<init>(r5)
            java.lang.Object r5 = U1.d.f15991c
            r4.setTag(r5)
            float r5 = r7.f15981f
            r4.setTranslationX(r5)
            float r5 = r7.f15982g
            r4.setTranslationY(r5)
            float r5 = r7.f15983h
            r4.setAlpha(r5)
            boolean r5 = r7.f15979d
            if (r5 == 0) goto La2
            r9 = r2
        La2:
            r4.setVisibility(r9)
            android.graphics.drawable.ColorDrawable r5 = r7.f15980e
            r4.setBackground(r5)
            yb.e r5 = new yb.e
            r5.<init>(r11, r4)
            yb.e r8 = r7.f15984i
            if (r8 != 0) goto Lbc
            r7.f15984i = r5
            r13.addView(r4, r6, r11)
            int r3 = r3 + 1
            goto L28
        Lbc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?"
            r0.<init>(r1)
            throw r0
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: U1.d.a():void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f15991c) {
            c cVar = this.f15993b;
            int childCount = getChildCount() - (cVar != null ? cVar.f15985a.size() : 0);
            if (i10 > childCount || i10 < 0) {
                i10 = childCount;
            }
        }
        super.addView(view, i10, layoutParams);
    }

    public final void b() {
        if (this.f15993b != null) {
            removeViews(getChildCount() - this.f15993b.f15985a.size(), this.f15993b.f15985a.size());
            int size = this.f15993b.f15985a.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((a) this.f15993b.f15985a.get(i10)).f15969b.f15984i = null;
            }
            c cVar = this.f15993b;
            ArrayList arrayList = cVar.f15985a;
            if (!cVar.f15990f) {
                cVar.f15990f = true;
                cVar.f15986b.f15999b.remove(cVar);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((a) arrayList.get(size2)).f15972e = null;
                }
                arrayList.clear();
            }
            this.f15993b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof g) {
            g gVar = (g) tag;
            if (gVar.f15999b.isEmpty()) {
                gVar.f15998a.post(new A2.b(20, gVar));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<a> list) {
        ArrayList arrayList = this.f15992a;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            a();
            requestApplyInsets();
        }
    }
}
