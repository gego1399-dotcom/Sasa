package com.shakebugs.shake.internal;

import A.C0038g;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x3 extends androidx.recyclerview.widget.G0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
    }

    public final void a(w3 listDialogItem, Function1 function1) {
        Intrinsics.d(listDialogItem, "listDialogItem");
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new C0038g(21, function1, listDialogItem));
        ImageView imageView = (ImageView) this.itemView.findViewById(R.id.shake_sdk_list_dialog_icon);
        TextView textView = (TextView) this.itemView.findViewById(R.id.shake_sdk_list_dialog_text);
        Drawable a2 = listDialogItem.a();
        if (a2 != null) {
            imageView.setImageDrawable(a2);
        }
        textView.setText(listDialogItem.c());
    }
}
