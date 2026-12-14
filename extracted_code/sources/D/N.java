package D;

import A0.AbstractC0060d;
import S0.AbstractC0881p;
import S0.InterfaceC0883s;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.H0;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class N extends AbstractC0881p implements InterfaceC0883s {

    /* renamed from: q, reason: collision with root package name */
    public final C0240m f2845q;

    /* renamed from: r, reason: collision with root package name */
    public final H f2846r;

    /* renamed from: s, reason: collision with root package name */
    public final I.b0 f2847s;

    public N(M0.O o3, C0240m c0240m, H h6, I.b0 b0Var) {
        this.f2845q = c0240m;
        this.f2846r = h6;
        this.f2847s = b0Var;
        K0(o3);
    }

    public static boolean N0(float f6, long j10, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f6);
        canvas.translate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    @Override // S0.InterfaceC0883s
    public final void I(S0.M m) {
        boolean z5;
        char c2;
        long j10;
        C0.b bVar = m.f14674a;
        long d7 = bVar.d();
        C0240m c0240m = this.f2845q;
        c0240m.i(d7);
        if (C5367e.e(bVar.d())) {
            m.a();
            return;
        }
        m.a();
        ((H0) c0240m.f2960d).getValue();
        Canvas a2 = AbstractC0060d.a(bVar.f2201b.v());
        H h6 = this.f2846r;
        boolean f6 = H.f(h6.f2827f);
        I.b0 b0Var = this.f2847s;
        if (f6) {
            EdgeEffect c4 = h6.c();
            float f10 = -Float.intBitsToFloat((int) (bVar.d() & 4294967295L));
            z5 = N0(270.0f, (Float.floatToRawIntBits(m.i0(b0Var.c(m.getLayoutDirection()))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), c4, a2);
        } else {
            z5 = false;
        }
        if (H.f(h6.f2825d)) {
            c2 = ' ';
            j10 = 4294967295L;
            z5 = N0(BitmapDescriptorFactory.HUE_RED, (((long) Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED)) << 32) | (((long) Float.floatToRawIntBits(m.i0(b0Var.d()))) & 4294967295L), h6.e(), a2) || z5;
        } else {
            c2 = ' ';
            j10 = 4294967295L;
        }
        if (H.f(h6.f2828g)) {
            z5 = N0(90.0f, (((long) Float.floatToRawIntBits(m.i0(b0Var.b(m.getLayoutDirection())) + (-((float) Mj.a.R(Float.intBitsToFloat((int) (bVar.d() >> c2))))))) & j10) | (((long) Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED)) << c2), h6.d(), a2) || z5;
        }
        if (H.f(h6.f2826e)) {
            EdgeEffect b7 = h6.b();
            z5 = N0(180.0f, (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (bVar.d() & j10))) + m.i0(b0Var.a()))) & j10) | (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (bVar.d() >> c2)))) << c2), b7, a2) || z5;
        }
        if (z5) {
            c0240m.d();
        }
    }
}
