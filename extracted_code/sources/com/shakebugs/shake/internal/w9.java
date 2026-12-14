package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.shakebugs.shake.R;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w9 extends androidx.recyclerview.widget.G0 {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f41381a;

    /* renamed from: b, reason: collision with root package name */
    private final SwitchCompat f41382b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.shake_sdk_activity_dialog_text);
        Intrinsics.c(findViewById, "itemView.findViewById(R.…sdk_activity_dialog_text)");
        this.f41381a = (TextView) findViewById;
        View findViewById2 = itemView.findViewById(R.id.shake_sdk_activity_dialog_switch);
        Intrinsics.c(findViewById2, "itemView.findViewById(R.…k_activity_dialog_switch)");
        this.f41382b = (SwitchCompat) findViewById2;
    }

    public final void a(final v9 toggleListDialogItem, final Function2 function2) {
        Intrinsics.d(toggleListDialogItem, "toggleListDialogItem");
        this.f41382b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.shakebugs.shake.internal.H2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
                w9.a(function2, toggleListDialogItem, compoundButton, z5);
            }
        });
        this.f41381a.setText(this.itemView.getContext().getText(toggleListDialogItem.c()));
        this.f41382b.setChecked(toggleListDialogItem.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function2 function2, v9 toggleListDialogItem, CompoundButton compoundButton, boolean z5) {
        Intrinsics.d(toggleListDialogItem, "$toggleListDialogItem");
        if (function2 != null) {
            function2.invoke(toggleListDialogItem, Boolean.valueOf(z5));
        }
    }
}
