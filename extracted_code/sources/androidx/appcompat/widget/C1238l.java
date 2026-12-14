package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.talabat.R;

/* renamed from: androidx.appcompat.widget.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1238l extends AppCompatImageView implements InterfaceC1242n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1240m f20545a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1238l(C1240m c1240m, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f20545a = c1240m;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        l1.a(this, getContentDescription());
        setOnTouchListener(new C1236k(this, this));
    }

    @Override // androidx.appcompat.widget.InterfaceC1242n
    public final boolean b() {
        return false;
    }

    @Override // androidx.appcompat.widget.InterfaceC1242n
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f20545a.l();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
