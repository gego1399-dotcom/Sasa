package androidx.appcompat.widget;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* renamed from: androidx.appcompat.widget.w0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1260w0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20612a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f20613b;

    public /* synthetic */ RunnableC1260w0(View view, int i10) {
        this.f20612a = i10;
        this.f20613b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20612a) {
            case 0:
                C1262x0 c1262x0 = (C1262x0) this.f20613b;
                c1262x0.f20627l = null;
                c1262x0.drawableStateChanged();
                break;
            case 1:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f20613b;
                if (searchView$SearchAutoComplete.f20448f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f20448f = false;
                    break;
                }
                break;
            default:
                ((Toolbar) this.f20613b).showOverflowMenu();
                break;
        }
    }
}
