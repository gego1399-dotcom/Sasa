package Nc;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10825a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f10826b;

    public /* synthetic */ k(View view, int i10) {
        this.f10825a = i10;
        this.f10826b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10825a) {
            case 0:
                View view = this.f10826b;
                ((InputMethodManager) view.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view, 1);
                break;
            case 1:
                View view2 = this.f10826b;
                ((InputMethodManager) view2.getContext().getSystemService("input_method")).showSoftInput(view2, 0);
                break;
            default:
                this.f10826b.requestFocus();
                break;
        }
    }
}
