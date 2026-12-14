package A0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;

/* renamed from: A0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0059c implements InterfaceC0074s {

    /* renamed from: a, reason: collision with root package name */
    public Canvas f286a = AbstractC0060d.f289a;

    /* renamed from: b, reason: collision with root package name */
    public Rect f287b;

    /* renamed from: c, reason: collision with root package name */
    public Rect f288c;

    @Override // A0.InterfaceC0074s
    public final void a(float f6, float f10) {
        this.f286a.scale(f6, f10);
    }

    @Override // A0.InterfaceC0074s
    public final void b(C5365c c5365c, C0065i c0065i) {
        this.f286a.saveLayer(c5365c.f58660a, c5365c.f58661b, c5365c.f58662c, c5365c.f58663d, (Paint) c0065i.f304b, 31);
    }

    @Override // A0.InterfaceC0074s
    public final void c(C0064h c0064h, long j10, long j11, long j12, C0065i c0065i) {
        if (this.f287b == null) {
            this.f287b = new Rect();
            this.f288c = new Rect();
        }
        Canvas canvas = this.f286a;
        Bitmap j13 = M.j(c0064h);
        Rect rect = this.f287b;
        Intrinsics.checkNotNull(rect);
        int i10 = (int) (j10 >> 32);
        rect.left = i10;
        int i11 = (int) (j10 & 4294967295L);
        rect.top = i11;
        rect.right = i10 + ((int) (j11 >> 32));
        rect.bottom = i11 + ((int) (j11 & 4294967295L));
        Unit unit = Unit.INSTANCE;
        Rect rect2 = this.f288c;
        Intrinsics.checkNotNull(rect2);
        int i12 = (int) 0;
        rect2.left = i12;
        int i13 = (int) 0;
        rect2.top = i13;
        rect2.right = i12 + ((int) (j12 >> 32));
        rect2.bottom = i13 + ((int) (4294967295L & j12));
        canvas.drawBitmap(j13, rect, rect2, (Paint) c0065i.f304b);
    }

    @Override // A0.InterfaceC0074s
    public final void d(float f6, float f10, float f11, float f12, float f13, float f14, C0065i c0065i) {
        this.f286a.drawArc(f6, f10, f11, f12, f13, f14, false, (Paint) c0065i.f304b);
    }

    @Override // A0.InterfaceC0074s
    public final void e(C0067k c0067k, C0065i c0065i) {
        Canvas canvas = this.f286a;
        if (!(c0067k instanceof C0067k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(c0067k.f309a, (Paint) c0065i.f304b);
    }

    @Override // A0.InterfaceC0074s
    public final void g(float f6, float f10, float f11, float f12, int i10) {
        this.f286a.clipRect(f6, f10, f11, f12, i10 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // A0.InterfaceC0074s
    public final void h(float f6, float f10) {
        this.f286a.translate(f6, f10);
    }

    @Override // A0.InterfaceC0074s
    public final void i() {
        this.f286a.restore();
    }

    @Override // A0.InterfaceC0074s
    public final void j() {
        M.m(this.f286a, true);
    }

    @Override // A0.InterfaceC0074s
    public final void k() {
        this.f286a.save();
    }

    @Override // A0.InterfaceC0074s
    public final void l() {
        M.m(this.f286a, false);
    }

    @Override // A0.InterfaceC0074s
    public final void m(float[] fArr) {
        if (M.o(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        M.s(matrix, fArr);
        this.f286a.concat(matrix);
    }

    @Override // A0.InterfaceC0074s
    public final void n(C0067k c0067k) {
        Canvas canvas = this.f286a;
        if (!(c0067k instanceof C0067k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(c0067k.f309a, Region.Op.INTERSECT);
    }

    @Override // A0.InterfaceC0074s
    public final void o(float f6, float f10, float f11, float f12, C0065i c0065i) {
        this.f286a.drawRect(f6, f10, f11, f12, (Paint) c0065i.f304b);
    }

    @Override // A0.InterfaceC0074s
    public final void p(float f6, float f10, float f11, float f12, float f13, float f14, C0065i c0065i) {
        this.f286a.drawRoundRect(f6, f10, f11, f12, f13, f14, (Paint) c0065i.f304b);
    }

    @Override // A0.InterfaceC0074s
    public final void q(long j10, long j11, C0065i c0065i) {
        this.f286a.drawLine(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), (Paint) c0065i.f304b);
    }

    @Override // A0.InterfaceC0074s
    public final void r() {
        this.f286a.rotate(45.0f);
    }

    @Override // A0.InterfaceC0074s
    public final void s(C0064h c0064h, C0065i c0065i) {
        this.f286a.drawBitmap(M.j(c0064h), Float.intBitsToFloat((int) 0), Float.intBitsToFloat((int) 0), (Paint) c0065i.f304b);
    }

    @Override // A0.InterfaceC0074s
    public final void t(float f6, long j10, C0065i c0065i) {
        this.f286a.drawCircle(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f6, (Paint) c0065i.f304b);
    }
}
