package Tc;

import Rj.J;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.BitSet;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final t[] f15777a = new t[4];

    /* renamed from: b, reason: collision with root package name */
    public final Matrix[] f15778b = new Matrix[4];

    /* renamed from: c, reason: collision with root package name */
    public final Matrix[] f15779c = new Matrix[4];

    /* renamed from: d, reason: collision with root package name */
    public final PointF f15780d = new PointF();

    /* renamed from: e, reason: collision with root package name */
    public final Path f15781e = new Path();

    /* renamed from: f, reason: collision with root package name */
    public final Path f15782f = new Path();

    /* renamed from: g, reason: collision with root package name */
    public final t f15783g = new t();

    /* renamed from: h, reason: collision with root package name */
    public final float[] f15784h = new float[2];

    /* renamed from: i, reason: collision with root package name */
    public final float[] f15785i = new float[2];

    /* renamed from: j, reason: collision with root package name */
    public final Path f15786j = new Path();

    /* renamed from: k, reason: collision with root package name */
    public final Path f15787k = new Path();

    /* renamed from: l, reason: collision with root package name */
    public final boolean f15788l = true;

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f15777a[i10] = new t();
            this.f15778b[i10] = new Matrix();
            this.f15779c[i10] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void a(j jVar, float f6, RectF rectF, P2.u uVar, Path path) {
        Matrix[] matrixArr;
        float[] fArr;
        int i10;
        t[] tVarArr;
        Matrix[] matrixArr2;
        boolean z5;
        float f10;
        boolean z6;
        int i11;
        path.rewind();
        Path path2 = this.f15781e;
        path2.rewind();
        Path path3 = this.f15782f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i12 = 0;
        while (true) {
            matrixArr = this.f15779c;
            fArr = this.f15784h;
            tVarArr = this.f15777a;
            matrixArr2 = this.f15778b;
            z5 = 0;
            if (i12 >= 4) {
                break;
            }
            c cVar = i12 != 1 ? i12 != 2 ? i12 != 3 ? jVar.f15769f : jVar.f15768e : jVar.f15771h : jVar.f15770g;
            J j10 = i12 != 1 ? i12 != 2 ? i12 != 3 ? jVar.f15765b : jVar.f15764a : jVar.f15767d : jVar.f15766c;
            t tVar = tVarArr[i12];
            j10.getClass();
            j10.v(tVar, f6, cVar.a(rectF));
            int i13 = i12 + 1;
            float f11 = (i13 % 4) * 90;
            matrixArr2[i12].reset();
            PointF pointF = this.f15780d;
            if (i12 == 1) {
                i11 = i12;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i12 == 2) {
                i11 = i12;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i12 != 3) {
                i11 = i12;
                pointF.set(rectF.right, rectF.top);
            } else {
                i11 = i12;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i11].setTranslate(pointF.x, pointF.y);
            matrixArr2[i11].preRotate(f11);
            t tVar2 = tVarArr[i11];
            fArr[0] = tVar2.f15808b;
            fArr[1] = tVar2.f15809c;
            matrixArr2[i11].mapPoints(fArr);
            matrixArr[i11].reset();
            matrixArr[i11].setTranslate(fArr[0], fArr[1]);
            matrixArr[i11].preRotate(f11);
            i12 = i13;
        }
        int i14 = 0;
        for (i10 = 4; i14 < i10; i10 = 4) {
            t tVar3 = tVarArr[i14];
            tVar3.getClass();
            fArr[z5] = 0.0f;
            fArr[1] = tVar3.f15807a;
            matrixArr2[i14].mapPoints(fArr);
            if (i14 == 0) {
                path.moveTo(fArr[z5], fArr[1]);
            } else {
                path.lineTo(fArr[z5], fArr[1]);
            }
            tVarArr[i14].b(matrixArr2[i14], path);
            if (uVar != null) {
                t tVar4 = tVarArr[i14];
                Matrix matrix = matrixArr2[i14];
                g gVar = (g) uVar.f12196b;
                f10 = 0.0f;
                BitSet bitSet = gVar.f15746d;
                tVar4.getClass();
                bitSet.set(i14, z5);
                s[] sVarArr = gVar.f15744b;
                tVar4.a(tVar4.f15811e);
                sVarArr[i14] = new m(new ArrayList(tVar4.f15813g), new Matrix(matrix));
            } else {
                f10 = 0.0f;
            }
            int i15 = i14 + 1;
            int i16 = i15 % 4;
            t tVar5 = tVarArr[i14];
            fArr[0] = tVar5.f15808b;
            fArr[1] = tVar5.f15809c;
            matrixArr2[i14].mapPoints(fArr);
            t tVar6 = tVarArr[i16];
            tVar6.getClass();
            float[] fArr2 = this.f15785i;
            fArr2[0] = f10;
            fArr2[1] = tVar6.f15807a;
            matrixArr2[i16].mapPoints(fArr2);
            Matrix[] matrixArr3 = matrixArr;
            t[] tVarArr2 = tVarArr;
            float max = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, f10);
            t tVar7 = tVarArr2[i14];
            fArr[0] = tVar7.f15808b;
            fArr[1] = tVar7.f15809c;
            matrixArr2[i14].mapPoints(fArr);
            if (i14 == 1 || i14 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            t tVar8 = this.f15783g;
            tVar8.d(BitmapDescriptorFactory.HUE_RED, 270.0f, BitmapDescriptorFactory.HUE_RED);
            (i14 != 1 ? i14 != 2 ? i14 != 3 ? jVar.f15773j : jVar.f15772i : jVar.f15775l : jVar.f15774k).getClass();
            tVar8.c(max, BitmapDescriptorFactory.HUE_RED);
            Path path4 = this.f15786j;
            path4.reset();
            tVar8.b(matrixArr3[i14], path4);
            if (this.f15788l && (b(path4, i14) || b(path4, i16))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = tVar8.f15807a;
                matrixArr3[i14].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                tVar8.b(matrixArr3[i14], path2);
            } else {
                tVar8.b(matrixArr3[i14], path);
            }
            if (uVar != null) {
                Matrix matrix2 = matrixArr3[i14];
                g gVar2 = (g) uVar.f12196b;
                z6 = false;
                gVar2.f15746d.set(i14 + 4, false);
                s[] sVarArr2 = gVar2.f15745c;
                tVar8.a(tVar8.f15811e);
                sVarArr2[i14] = new m(new ArrayList(tVar8.f15813g), new Matrix(matrix2));
            } else {
                z6 = false;
            }
            i14 = i15;
            z5 = z6;
            tVarArr = tVarArr2;
            matrixArr = matrixArr3;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i10) {
        Path path2 = this.f15787k;
        path2.reset();
        this.f15777a[i10].b(this.f15778b[i10], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
