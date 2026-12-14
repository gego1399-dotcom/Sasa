package com.shakebugs.shake.internal;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.l2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2763l2 extends androidx.recyclerview.widget.G0 {

    /* renamed from: a, reason: collision with root package name */
    private final Function1 f40788a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f40789b;

    /* renamed from: c, reason: collision with root package name */
    private final ShakeThemeLoader f40790c;

    /* renamed from: d, reason: collision with root package name */
    private final MaterialCardView f40791d;

    /* renamed from: e, reason: collision with root package name */
    private final RelativeLayout f40792e;

    /* renamed from: f, reason: collision with root package name */
    private final ImageView f40793f;

    /* renamed from: g, reason: collision with root package name */
    private final TextView f40794g;

    /* renamed from: h, reason: collision with root package name */
    private final TextView f40795h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2763l2(View itemView, Function1 function1, Function1 function12) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f40788a = function1;
        this.f40789b = function12;
        ShakeThemeLoader P5 = t7.P();
        this.f40790c = P5;
        MaterialCardView materialCardView = (MaterialCardView) itemView.findViewById(R.id.shake_sdk_other_attachment_root);
        this.f40791d = materialCardView;
        RelativeLayout removeButton = (RelativeLayout) itemView.findViewById(R.id.shake_sdk_remove_file);
        this.f40792e = removeButton;
        ImageView imageView = (ImageView) itemView.findViewById(R.id.shake_sdk_remove_button_bg);
        this.f40793f = imageView;
        this.f40794g = (TextView) itemView.findViewById(R.id.shake_sdk_attachment_file_name);
        this.f40795h = (TextView) itemView.findViewById(R.id.shake_sdk_attachment_file_ext);
        AbstractC2800v1.a(itemView, new X0(this, 0));
        materialCardView.setCardBackgroundColor(P5 != null ? P5.getSecondaryBackgroundColor() : 0);
        materialCardView.setRadius(P5 != null ? P5.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        materialCardView.setStrokeColor(P5 != null ? P5.getOutlineColor() : 0);
        ColorStateList valueOf = ColorStateList.valueOf(P5 != null ? P5.getBackgroundColor() : 0);
        Intrinsics.c(valueOf, "valueOf(themeLoader?.getBackgroundColor() ?: 0)");
        imageView.setImageTintList(valueOf);
        Intrinsics.c(removeButton, "removeButton");
        AbstractC2800v1.a(removeButton, new X0(this, 1));
    }

    public final void a(Attachment attachment) {
        Intrinsics.d(attachment, "attachment");
        this.f40794g.setText(attachment.getFileName());
        this.f40795h.setText(attachment.getFileExt());
    }
}
