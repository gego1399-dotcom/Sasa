package com.shakebugs.shake.internal.view;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public float f41337a;

    /* renamed from: b, reason: collision with root package name */
    public float f41338b;

    /* renamed from: c, reason: collision with root package name */
    public float f41339c;

    /* renamed from: d, reason: collision with root package name */
    public float f41340d;

    /* renamed from: e, reason: collision with root package name */
    public float f41341e;

    /* renamed from: f, reason: collision with root package name */
    public float f41342f;

    /* renamed from: g, reason: collision with root package name */
    public float f41343g = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: h, reason: collision with root package name */
    public long f41344h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InkView f41345i;

    public c(InkView inkView, float f6, float f10, long j10) {
        this.f41345i = inkView;
        this.f41337a = f6;
        this.f41338b = f10;
        this.f41344h = j10;
        this.f41339c = f6;
        this.f41340d = f10;
        this.f41341e = f6;
        this.f41342f = f10;
    }

    public final float a(c cVar) {
        float f6 = cVar.f41337a - this.f41337a;
        float f10 = cVar.f41338b - this.f41338b;
        return (float) Math.sqrt((f10 * f10) + (f6 * f6));
    }

    public final void b(c cVar, c cVar2) {
        if (cVar == null && cVar2 == null) {
            return;
        }
        float smoothingRatio = this.f41345i.getSmoothingRatio();
        if (cVar == null) {
            float f6 = this.f41337a;
            this.f41341e = (((cVar2.f41337a - f6) * smoothingRatio) / 2.0f) + f6;
            float f10 = this.f41338b;
            this.f41342f = (((cVar2.f41338b - f10) * smoothingRatio) / 2.0f) + f10;
            return;
        }
        if (cVar2 == null) {
            float f11 = this.f41337a;
            this.f41339c = (((cVar.f41337a - f11) * smoothingRatio) / 2.0f) + f11;
            float f12 = this.f41338b;
            this.f41340d = (((cVar.f41338b - f12) * smoothingRatio) / 2.0f) + f12;
            return;
        }
        float f13 = this.f41337a;
        this.f41339c = (cVar.f41337a + f13) / 2.0f;
        float f14 = this.f41338b;
        this.f41340d = (cVar.f41338b + f14) / 2.0f;
        this.f41341e = (f13 + cVar2.f41337a) / 2.0f;
        this.f41342f = (f14 + cVar2.f41338b) / 2.0f;
        float a2 = a(cVar);
        float a10 = a2 / (a(cVar2) + a2);
        float f15 = this.f41339c;
        float f16 = this.f41341e;
        float a11 = AbstractC0032a.a(f16, f15, a10, f15);
        float f17 = this.f41340d;
        float f18 = this.f41342f;
        float a12 = AbstractC0032a.a(f18, f17, a10, f17);
        float f19 = this.f41337a - a11;
        float f20 = this.f41338b - a12;
        float f21 = 1.0f - smoothingRatio;
        this.f41339c = ((a11 - f15) * f21) + f19 + f15;
        this.f41340d = ((a12 - f17) * f21) + f20 + f17;
        this.f41341e = ((a11 - f16) * f21) + f19 + f16;
        this.f41342f = ((a12 - f18) * f21) + f20 + f18;
    }

    public final float c(c cVar) {
        return (a(cVar) * 1000.0f) / (this.f41345i.getDensity() * Math.abs(cVar.f41344h - this.f41344h));
    }
}
