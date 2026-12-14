package q;

import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public final class t implements PopupWindow.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f54203a;

    public t(u uVar) {
        this.f54203a = uVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f54203a.c();
    }
}
