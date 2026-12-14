package io.sentry.android.replay.util;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b extends Drawable {

    /* renamed from: d, reason: collision with root package name */
    public static final int f48940d = Color.argb(32, 255, 20, 20);

    /* renamed from: e, reason: collision with root package name */
    public static final int f48941e = Color.argb(128, 255, 20, 20);

    /* renamed from: a, reason: collision with root package name */
    public final Paint f48942a = new Paint(1);

    /* renamed from: b, reason: collision with root package name */
    public final Rect f48943b = new Rect();

    /* renamed from: c, reason: collision with root package name */
    public List f48944c = CollectionsKt.emptyList();

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.d(canvas, "canvas");
        Paint paint = this.f48942a;
        paint.setTextSize(32.0f);
        paint.setColor(-16777216);
        paint.setStrokeWidth(6.0f);
        for (Rect rect : this.f48944c) {
            paint.setColor(f48940d);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            canvas.drawRect(rect, paint);
            paint.setColor(f48941e);
            Paint.Style style2 = Paint.Style.STROKE;
            paint.setStyle(style2);
            canvas.drawRect(rect, paint);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(rect.left);
            sb2.append('/');
            sb2.append(rect.top);
            String sb3 = sb2.toString();
            int length = sb3.length();
            Rect rect2 = this.f48943b;
            paint.getTextBounds(sb3, 0, length, rect2);
            float f6 = rect.left;
            float f10 = rect.top;
            paint.setColor(-1);
            paint.setStyle(style2);
            canvas.drawText(sb3, f6, f10, paint);
            paint.setColor(-16777216);
            paint.setStyle(style);
            canvas.drawText(sb3, f6, f10, paint);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(rect.right);
            sb4.append('/');
            sb4.append(rect.bottom);
            String sb5 = sb4.toString();
            paint.getTextBounds(sb5, 0, sb5.length(), rect2);
            float width = rect.right - rect2.width();
            float height = rect.bottom + rect2.height();
            paint.setColor(-1);
            paint.setStyle(style2);
            canvas.drawText(sb5, width, height, paint);
            paint.setColor(-16777216);
            paint.setStyle(style);
            canvas.drawText(sb5, width, height, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
