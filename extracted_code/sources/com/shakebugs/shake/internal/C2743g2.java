package com.shakebugs.shake.internal;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.g2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2743g2 extends androidx.recyclerview.widget.G0 {

    /* renamed from: a, reason: collision with root package name */
    private final Function1 f40537a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f40538b;

    /* renamed from: c, reason: collision with root package name */
    private final ShakeThemeLoader f40539c;

    /* renamed from: d, reason: collision with root package name */
    private final MaterialCardView f40540d;

    /* renamed from: e, reason: collision with root package name */
    private final RelativeLayout f40541e;

    /* renamed from: f, reason: collision with root package name */
    private final ImageView f40542f;

    /* renamed from: g, reason: collision with root package name */
    private final ImageView f40543g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2743g2(View itemView, Function1 function1, Function1 function12) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f40537a = function1;
        this.f40538b = function12;
        ShakeThemeLoader P5 = t7.P();
        this.f40539c = P5;
        MaterialCardView materialCardView = (MaterialCardView) itemView.findViewById(R.id.shake_sdk_image_attachment_root);
        this.f40540d = materialCardView;
        RelativeLayout removeButton = (RelativeLayout) itemView.findViewById(R.id.shake_sdk_remove_file);
        this.f40541e = removeButton;
        ImageView imageView = (ImageView) itemView.findViewById(R.id.shake_sdk_remove_button_bg);
        this.f40542f = imageView;
        ImageView imageView2 = (ImageView) itemView.findViewById(R.id.shake_sdk_image_preview);
        this.f40543g = imageView2;
        AbstractC2800v1.a(itemView, new S(this, 0));
        materialCardView.setRadius(P5 != null ? P5.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        ColorStateList valueOf = ColorStateList.valueOf(P5 != null ? P5.getBackgroundColor() : 0);
        Intrinsics.c(valueOf, "valueOf(themeLoader?.getBackgroundColor() ?: 0)");
        imageView.setImageTintList(valueOf);
        Intrinsics.c(removeButton, "removeButton");
        AbstractC2800v1.a(removeButton, new S(this, 1));
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setAdjustViewBounds(true);
    }

    public final void a(Attachment attachment) {
        Intrinsics.d(attachment, "attachment");
        this.f40543g.setImageBitmap(C2723b2.a(attachment.getEditingFile()));
    }
}
