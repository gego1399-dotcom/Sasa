package Tc;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class o extends s {

    /* renamed from: c, reason: collision with root package name */
    public final q f15792c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15793d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15794e;

    public o(q qVar, float f6, float f10) {
        this.f15792c = qVar;
        this.f15793d = f6;
        this.f15794e = f10;
    }

    @Override // Tc.s
    public final void a(Matrix matrix, Sc.a aVar, int i10, Canvas canvas) {
        q qVar = this.f15792c;
        float f6 = qVar.f15803c;
        float f10 = this.f15794e;
        float f11 = qVar.f15802b;
        float f12 = this.f15793d;
        RectF rectF = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (float) Math.hypot(f6 - f10, f11 - f12), BitmapDescriptorFactory.HUE_RED);
        Matrix matrix2 = this.f15806a;
        matrix2.set(matrix);
        matrix2.preTranslate(f12, f10);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i10;
        rectF.offset(BitmapDescriptorFactory.HUE_RED, -i10);
        int i11 = aVar.f15083f;
        int[] iArr = Sc.a.f15074i;
        iArr[0] = i11;
        iArr[1] = aVar.f15082e;
        iArr[2] = aVar.f15081d;
        Paint paint = aVar.f15080c;
        float f13 = rectF.left;
        paint.setShader(new LinearGradient(f13, rectF.top, f13, rectF.bottom, iArr, Sc.a.f15075j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        q qVar = this.f15792c;
        return (float) Math.toDegrees(Math.atan((qVar.f15803c - this.f15794e) / (qVar.f15802b - this.f15793d)));
    }
}
