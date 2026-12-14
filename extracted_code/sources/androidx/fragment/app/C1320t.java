package androidx.fragment.app;

import android.app.Dialog;
import android.view.View;
import androidx.lifecycle.InterfaceC1349x;
import java.util.Objects;

/* renamed from: androidx.fragment.app.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1320t implements androidx.lifecycle.K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1322v f21606a;

    public C1320t(DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v) {
        this.f21606a = dialogInterfaceOnCancelListenerC1322v;
    }

    @Override // androidx.lifecycle.K
    public final void a(Object obj) {
        boolean z5;
        Dialog dialog;
        Dialog dialog2;
        Dialog dialog3;
        if (((InterfaceC1349x) obj) != null) {
            DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v = this.f21606a;
            z5 = dialogInterfaceOnCancelListenerC1322v.mShowsDialog;
            if (z5) {
                View requireView = dialogInterfaceOnCancelListenerC1322v.requireView();
                if (requireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                dialog = dialogInterfaceOnCancelListenerC1322v.mDialog;
                if (dialog != null) {
                    if (k0.L(3)) {
                        dialog3 = dialogInterfaceOnCancelListenerC1322v.mDialog;
                        Objects.toString(dialog3);
                    }
                    dialog2 = dialogInterfaceOnCancelListenerC1322v.mDialog;
                    dialog2.setContentView(requireView);
                }
            }
        }
    }
}
