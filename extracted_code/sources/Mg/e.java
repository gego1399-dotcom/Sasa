package Mg;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import com.braze.enums.BrazeViewBounds;
import com.braze.images.IBrazeImageLoader;
import com.braze.models.cards.Card;
import com.braze.models.inappmessage.IInAppMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;

/* loaded from: classes.dex */
public final class e implements IBrazeImageLoader {

    /* renamed from: b, reason: collision with root package name */
    public static final String f10283b = w.f50902a.b(e.class).u();

    /* renamed from: a, reason: collision with root package name */
    public U6.f f10284a;

    public final Bitmap a(Context context, String str) {
        try {
            return (Bitmap) com.bumptech.glide.b.c(context).h().a(this.f10284a).x(str).z().get();
        } catch (Exception e10) {
            Log.e(f10283b, "Failed to retrieve bitmap at url: ".concat(str), e10);
            return null;
        }
    }

    @Override // com.braze.images.IBrazeImageLoader
    public final Bitmap getInAppMessageBitmapFromUrl(Context context, IInAppMessage inAppMessage, String imageUrl, BrazeViewBounds brazeViewBounds) {
        Intrinsics.d(context, "context");
        Intrinsics.d(inAppMessage, "inAppMessage");
        Intrinsics.d(imageUrl, "imageUrl");
        return a(context, imageUrl);
    }

    @Override // com.braze.images.IBrazeImageLoader
    public final Bitmap getPushBitmapFromUrl(Context context, Bundle bundle, String imageUrl, BrazeViewBounds brazeViewBounds) {
        Intrinsics.d(context, "context");
        Intrinsics.d(imageUrl, "imageUrl");
        return a(context, imageUrl);
    }

    @Override // com.braze.images.IBrazeImageLoader
    public final void renderUrlIntoCardView(Context context, Card card, String imageUrl, ImageView imageView, BrazeViewBounds brazeViewBounds) {
        Intrinsics.d(context, "context");
        Intrinsics.d(card, "card");
        Intrinsics.d(imageUrl, "imageUrl");
        Intrinsics.d(imageView, "imageView");
        imageView.post(new Ch.b(imageView, imageUrl, this, 5));
    }

    @Override // com.braze.images.IBrazeImageLoader
    public final void renderUrlIntoInAppMessageView(Context context, IInAppMessage inAppMessage, String imageUrl, ImageView imageView, BrazeViewBounds brazeViewBounds) {
        Intrinsics.d(context, "context");
        Intrinsics.d(inAppMessage, "inAppMessage");
        Intrinsics.d(imageUrl, "imageUrl");
        Intrinsics.d(imageView, "imageView");
        imageView.post(new Ch.b(imageView, imageUrl, this, 5));
    }

    @Override // com.braze.images.IBrazeImageLoader
    public final void setOffline(boolean z5) {
        U6.a g8 = this.f10284a.g(z5);
        Intrinsics.c(g8, "onlyRetrieveFromCache(...)");
        this.f10284a = (U6.f) g8;
    }
}
