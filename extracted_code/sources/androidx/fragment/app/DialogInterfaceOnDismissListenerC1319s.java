package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: androidx.fragment.app.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnDismissListenerC1319s implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1322v f21601a;

    public DialogInterfaceOnDismissListenerC1319s(DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v) {
        this.f21601a = dialogInterfaceOnCancelListenerC1322v;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v = this.f21601a;
        dialog = dialogInterfaceOnCancelListenerC1322v.mDialog;
        if (dialog != null) {
            dialog2 = dialogInterfaceOnCancelListenerC1322v.mDialog;
            dialogInterfaceOnCancelListenerC1322v.onDismiss(dialog2);
        }
    }
}
