package com.huawei.hms.maps;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes4.dex */
public class mae {
    public Drawable a(final View view) {
        return new Drawable() { // from class: com.huawei.hms.maps.mae.1

            /* renamed from: c, reason: collision with root package name */
            private final Paint f34562c;

            {
                Paint paint = new Paint();
                this.f34562c = paint;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeJoin(Paint.Join.MITER);
                paint.setStrokeCap(Paint.Cap.BUTT);
                paint.setColor(-4342596);
                paint.setAntiAlias(true);
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                int width = view.getWidth();
                int height = view.getHeight();
                LogM.d("MapBackground", "drawBackground: h = " + height + "; w = " + width);
                double d7 = (double) 96;
                float f6 = (float) (0.23d * d7);
                float f10 = (float) (d7 * 0.89d);
                float f11 = (float) height;
                float f12 = 96;
                int i10 = (int) ((f11 - f6) / f12);
                for (int i11 = 0; i11 <= i10; i11++) {
                    float f13 = (i11 * 96) + f6;
                    canvas.drawLine(BitmapDescriptorFactory.HUE_RED, f13, width, f13, this.f34562c);
                }
                int i12 = (int) ((width - f10) / f12);
                for (int i13 = 0; i13 <= i12; i13++) {
                    float f14 = (i13 * 96) + f10;
                    canvas.drawLine(f14, BitmapDescriptorFactory.HUE_RED, f14, f11, this.f34562c);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i10) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }
        };
    }
}
