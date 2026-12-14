package com.braze.images;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.braze.enums.BrazeViewBounds;
import com.braze.support.BrazeImageUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeViewBounds f24564a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f24565b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f24566c;

    public f(BrazeViewBounds brazeViewBounds, ImageView imageView, Bitmap bitmap) {
        this.f24564a = brazeViewBounds;
        this.f24565b = imageView;
        this.f24566c = bitmap;
    }

    public static final void a(Bitmap bitmap, ImageView imageView) {
        BrazeImageUtils.resizeImageViewToBitmapDimensions(bitmap, imageView);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View v10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Intrinsics.d(v10, "v");
        if (this.f24564a == BrazeViewBounds.BASE_CARD_VIEW) {
            ImageView imageView = this.f24565b;
            imageView.post(new Aa.c(20, this.f24566c, imageView));
        }
        v10.removeOnLayoutChangeListener(this);
    }
}
