package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class r implements DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1322v f21595a;

    public r(DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v) {
        this.f21595a = dialogInterfaceOnCancelListenerC1322v;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v = this.f21595a;
        dialog = dialogInterfaceOnCancelListenerC1322v.mDialog;
        if (dialog != null) {
            dialog2 = dialogInterfaceOnCancelListenerC1322v.mDialog;
            dialogInterfaceOnCancelListenerC1322v.onCancel(dialog2);
        }
    }
}
