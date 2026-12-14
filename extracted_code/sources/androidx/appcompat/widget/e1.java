package androidx.appcompat.widget;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p.InterfaceC4545c;
import q.SubMenuC4614C;

/* loaded from: classes3.dex */
public final class e1 implements q.w {

    /* renamed from: a, reason: collision with root package name */
    public q.k f20500a;

    /* renamed from: b, reason: collision with root package name */
    public q.m f20501b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f20502c;

    public e1(Toolbar toolbar) {
        this.f20502c = toolbar;
    }

    @Override // q.w
    public final void c(q.k kVar, boolean z5) {
    }

    @Override // q.w
    public final boolean d(SubMenuC4614C subMenuC4614C) {
        return false;
    }

    @Override // q.w
    public final void e() {
        if (this.f20501b != null) {
            q.k kVar = this.f20500a;
            if (kVar != null) {
                int size = kVar.f54147f.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (this.f20500a.getItem(i10) == this.f20501b) {
                        return;
                    }
                }
            }
            h(this.f20501b);
        }
    }

    @Override // q.w
    public final boolean f(q.m mVar) {
        Toolbar toolbar = this.f20502c;
        toolbar.ensureCollapseButtonView();
        ViewParent parent = toolbar.mCollapseButtonView.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.mCollapseButtonView);
            }
            toolbar.addView(toolbar.mCollapseButtonView);
        }
        View actionView = mVar.getActionView();
        toolbar.mExpandedActionView = actionView;
        this.f20501b = mVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.mExpandedActionView);
            }
            f1 generateDefaultLayoutParams = toolbar.generateDefaultLayoutParams();
            generateDefaultLayoutParams.f20503a = (toolbar.mButtonGravity & 112) | 8388611;
            generateDefaultLayoutParams.f20504b = 2;
            toolbar.mExpandedActionView.setLayoutParams(generateDefaultLayoutParams);
            toolbar.addView(toolbar.mExpandedActionView);
        }
        toolbar.removeChildrenForExpandedActionView();
        toolbar.requestLayout();
        mVar.f54169C = true;
        mVar.n.p(false);
        KeyEvent.Callback callback = toolbar.mExpandedActionView;
        if (callback instanceof InterfaceC4545c) {
            ((q.o) ((InterfaceC4545c) callback)).f54195a.onActionViewExpanded();
        }
        toolbar.updateBackInvokedCallbackState();
        return true;
    }

    @Override // q.w
    public final void g(Context context, q.k kVar) {
        q.m mVar;
        q.k kVar2 = this.f20500a;
        if (kVar2 != null && (mVar = this.f20501b) != null) {
            kVar2.d(mVar);
        }
        this.f20500a = kVar;
    }

    @Override // q.w
    public final boolean h(q.m mVar) {
        Toolbar toolbar = this.f20502c;
        KeyEvent.Callback callback = toolbar.mExpandedActionView;
        if (callback instanceof InterfaceC4545c) {
            ((q.o) ((InterfaceC4545c) callback)).f54195a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.mExpandedActionView);
        toolbar.removeView(toolbar.mCollapseButtonView);
        toolbar.mExpandedActionView = null;
        toolbar.addChildrenForExpandedActionView();
        this.f20501b = null;
        toolbar.requestLayout();
        mVar.f54169C = false;
        mVar.n.p(false);
        toolbar.updateBackInvokedCallbackState();
        return true;
    }

    @Override // q.w
    public final boolean i() {
        return false;
    }
}
