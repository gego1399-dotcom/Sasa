package Tc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class n extends s {

    /* renamed from: c, reason: collision with root package name */
    public final p f15791c;

    public n(p pVar) {
        this.f15791c = pVar;
    }

    @Override // Tc.s
    public final void a(Matrix matrix, Sc.a aVar, int i10, Canvas canvas) {
        float f6;
        p pVar = this.f15791c;
        float f10 = pVar.f15800f;
        float f11 = pVar.f15801g;
        RectF rectF = new RectF(pVar.f15796b, pVar.f15797c, pVar.f15798d, pVar.f15799e);
        Paint paint = aVar.f15079b;
        boolean z5 = f11 < BitmapDescriptorFactory.HUE_RED;
        Path path = aVar.f15084g;
        int[] iArr = Sc.a.f15076k;
        if (z5) {
            iArr[0] = 0;
            iArr[1] = aVar.f15083f;
            iArr[2] = aVar.f15082e;
            iArr[3] = aVar.f15081d;
            f6 = 0.0f;
        } else {
            path.rewind();
            f6 = 0.0f;
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f10, f11);
            path.close();
            float f12 = -i10;
            rectF.inset(f12, f12);
            iArr[0] = 0;
            iArr[1] = aVar.f15081d;
            iArr[2] = aVar.f15082e;
            iArr[3] = aVar.f15083f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= f6) {
            return;
        }
        float f13 = 1.0f - (i10 / width);
        float[] fArr = Sc.a.f15077l;
        fArr[1] = f13;
        fArr[2] = ((1.0f - f13) / 2.0f) + f13;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z5) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f15085h);
        }
        canvas.drawArc(rectF, f10, f11, true, paint);
        canvas.restore();
    }
}
