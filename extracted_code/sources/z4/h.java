package z4;

import android.graphics.Paint;

/* loaded from: classes3.dex */
public final class h extends k {

    /* renamed from: d, reason: collision with root package name */
    public E6.m f59003d;

    /* renamed from: e, reason: collision with root package name */
    public float f59004e;

    /* renamed from: f, reason: collision with root package name */
    public E6.m f59005f;

    /* renamed from: g, reason: collision with root package name */
    public float f59006g;

    /* renamed from: h, reason: collision with root package name */
    public float f59007h;

    /* renamed from: i, reason: collision with root package name */
    public float f59008i;

    /* renamed from: j, reason: collision with root package name */
    public float f59009j;

    /* renamed from: k, reason: collision with root package name */
    public float f59010k;

    /* renamed from: l, reason: collision with root package name */
    public Paint.Cap f59011l;
    public Paint.Join m;
    public float n;

    @Override // z4.j
    public final boolean a() {
        return this.f59005f.k() || this.f59003d.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // z4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(int[] r7) {
        /*
            r6 = this;
            E6.m r0 = r6.f59005f
            boolean r1 = r0.k()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.f4072c
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r7, r4)
            int r4 = r0.f4070a
            if (r1 == r4) goto L1e
            r0.f4070a = r1
            r0 = r2
            goto L1f
        L1e:
            r0 = r3
        L1f:
            E6.m r1 = r6.f59003d
            boolean r4 = r1.k()
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r1.f4072c
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            int r5 = r4.getDefaultColor()
            int r7 = r4.getColorForState(r7, r5)
            int r4 = r1.f4070a
            if (r7 == r4) goto L3a
            r1.f4070a = r7
            goto L3b
        L3a:
            r2 = r3
        L3b:
            r7 = r0 | r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.h.b(int[]):boolean");
    }

    public float getFillAlpha() {
        return this.f59007h;
    }

    public int getFillColor() {
        return this.f59005f.f4070a;
    }

    public float getStrokeAlpha() {
        return this.f59006g;
    }

    public int getStrokeColor() {
        return this.f59003d.f4070a;
    }

    public float getStrokeWidth() {
        return this.f59004e;
    }

    public float getTrimPathEnd() {
        return this.f59009j;
    }

    public float getTrimPathOffset() {
        return this.f59010k;
    }

    public float getTrimPathStart() {
        return this.f59008i;
    }

    public void setFillAlpha(float f6) {
        this.f59007h = f6;
    }

    public void setFillColor(int i10) {
        this.f59005f.f4070a = i10;
    }

    public void setStrokeAlpha(float f6) {
        this.f59006g = f6;
    }

    public void setStrokeColor(int i10) {
        this.f59003d.f4070a = i10;
    }

    public void setStrokeWidth(float f6) {
        this.f59004e = f6;
    }

    public void setTrimPathEnd(float f6) {
        this.f59009j = f6;
    }

    public void setTrimPathOffset(float f6) {
        this.f59010k = f6;
    }

    public void setTrimPathStart(float f6) {
        this.f59008i = f6;
    }
}
