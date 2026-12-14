package com.shakebugs.shake.internal;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g4 extends AbstractC2781q0 {

    /* renamed from: b, reason: collision with root package name */
    public f4 f40544b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
    }

    public final void a(f4 f4Var) {
        Intrinsics.d(f4Var, "<set-?>");
        this.f40544b = f4Var;
    }

    public final f4 c() {
        f4 f4Var = this.f40544b;
        if (f4Var != null) {
            return f4Var;
        }
        Intrinsics.k("component");
        throw null;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2781q0
    public void a() {
        View itemView = this.itemView;
        Intrinsics.c(itemView, "itemView");
        AbstractC2800v1.a(itemView, new D(3, this));
        ImageView imageView = (ImageView) this.itemView.findViewById(R.id.shake_sdk_image_logo);
        TextView textView = (TextView) this.itemView.findViewById(R.id.shake_sdk_text_logo);
        imageView.setImageResource(c().d());
        textView.setText(this.itemView.getContext().getText(c().f()));
    }
}
