package ef;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* renamed from: ef.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3210b extends TextView {

    /* renamed from: a, reason: collision with root package name */
    public int f44081a;

    /* renamed from: b, reason: collision with root package name */
    public int f44082b;

    public C3210b(Context context) {
        super(context);
        this.f44081a = 0;
        this.f44082b = 0;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.translate(this.f44082b / 2, this.f44081a / 2);
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int max = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f44081a = measuredWidth - measuredHeight;
            this.f44082b = 0;
        } else {
            this.f44081a = 0;
            this.f44082b = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(max, max);
    }
}
