package androidx.appcompat.widget;

import android.widget.AbsListView;

/* loaded from: classes3.dex */
public final class H0 implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0 f20363a;

    public H0(J0 j02) {
        this.f20363a = j02;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i10) {
        J0 j02 = this.f20363a;
        F0 f02 = j02.f20390r;
        C c2 = j02.f20397z;
        if (i10 != 1 || c2.getInputMethodMode() == 2 || c2.getContentView() == null) {
            return;
        }
        j02.f20393v.removeCallbacks(f02);
        f02.run();
    }
}
