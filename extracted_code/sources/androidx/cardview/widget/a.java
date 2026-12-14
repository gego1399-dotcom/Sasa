package androidx.cardview.widget;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public Drawable f20634a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardView f20635b;

    public a(CardView cardView) {
        this.f20635b = cardView;
    }

    public final void a(int i10, int i11, int i12, int i13) {
        CardView cardView = this.f20635b;
        cardView.mShadowBounds.set(i10, i11, i12, i13);
        Rect rect = cardView.mContentPadding;
        super/*android.view.View*/.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
    }
}
