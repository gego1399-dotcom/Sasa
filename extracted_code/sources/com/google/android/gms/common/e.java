package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public class e extends DialogInterfaceOnCancelListenerC1322v {

    /* renamed from: D, reason: collision with root package name */
    public Dialog f28965D;

    /* renamed from: E, reason: collision with root package name */
    public DialogInterface.OnCancelListener f28966E;

    /* renamed from: F, reason: collision with root package name */
    public AlertDialog f28967F;

    public static e f0(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        e eVar = new e();
        Dialog dialog2 = (Dialog) Preconditions.checkNotNull(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        eVar.f28965D = dialog2;
        if (onCancelListener != null) {
            eVar.f28966E = onCancelListener;
        }
        return eVar;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f28966E;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1322v
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f28965D;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f28967F == null) {
            this.f28967F = new AlertDialog.Builder((Context) Preconditions.checkNotNull(getContext())).create();
        }
        return this.f28967F;
    }
}
