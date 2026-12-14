package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: androidx.fragment.app.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1318q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21593b;

    public /* synthetic */ RunnableC1318q(int i10, Object obj) {
        this.f21592a = i10;
        this.f21593b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DialogInterface.OnDismissListener onDismissListener;
        Dialog dialog;
        switch (this.f21592a) {
            case 0:
                DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v = (DialogInterfaceOnCancelListenerC1322v) this.f21593b;
                onDismissListener = dialogInterfaceOnCancelListenerC1322v.mOnDismissListener;
                dialog = dialogInterfaceOnCancelListenerC1322v.mDialog;
                onDismissListener.onDismiss(dialog);
                break;
            case 1:
                ((I) this.f21593b).callStartTransitionListener(false);
                break;
            default:
                C1317p c1317p = (C1317p) this.f21593b;
                if (!c1317p.f21587b.isEmpty()) {
                    c1317p.e();
                    break;
                }
                break;
        }
    }
}
