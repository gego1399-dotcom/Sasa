package Ia;

import E6.v;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int[] f7726a;

    /* renamed from: b, reason: collision with root package name */
    public int f7727b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f7728c;

    public a(int[] iArr) {
        this.f7726a = iArr;
        int q5 = v.q(iArr);
        this.f7727b = q5;
        this.f7728c = new float[q5];
    }

    public final float[] a() {
        return this.f7728c;
    }

    public final int b(int i10) {
        return this.f7726a[i10];
    }
}
