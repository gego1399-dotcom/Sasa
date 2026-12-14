package T0;

/* loaded from: classes3.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static final C0919o f15266a = C0919o.f15427j;

    public static final float a(int i10, int i11, float[] fArr, float[] fArr2) {
        int i12 = i10 * 4;
        return (fArr[i12 + 3] * fArr2[12 + i11]) + (fArr[i12 + 2] * fArr2[8 + i11]) + (fArr[i12 + 1] * fArr2[4 + i11]) + (fArr[i12] * fArr2[i11]);
    }

    public static final void b(float[] fArr, float[] fArr2) {
        float a2 = a(0, 0, fArr2, fArr);
        float a10 = a(0, 1, fArr2, fArr);
        float a11 = a(0, 2, fArr2, fArr);
        float a12 = a(0, 3, fArr2, fArr);
        float a13 = a(1, 0, fArr2, fArr);
        float a14 = a(1, 1, fArr2, fArr);
        float a15 = a(1, 2, fArr2, fArr);
        float a16 = a(1, 3, fArr2, fArr);
        float a17 = a(2, 0, fArr2, fArr);
        float a18 = a(2, 1, fArr2, fArr);
        float a19 = a(2, 2, fArr2, fArr);
        float a20 = a(2, 3, fArr2, fArr);
        float a21 = a(3, 0, fArr2, fArr);
        float a22 = a(3, 1, fArr2, fArr);
        float a23 = a(3, 2, fArr2, fArr);
        float a24 = a(3, 3, fArr2, fArr);
        fArr[0] = a2;
        fArr[1] = a10;
        fArr[2] = a11;
        fArr[3] = a12;
        fArr[4] = a13;
        fArr[5] = a14;
        fArr[6] = a15;
        fArr[7] = a16;
        fArr[8] = a17;
        fArr[9] = a18;
        fArr[10] = a19;
        fArr[11] = a20;
        fArr[12] = a21;
        fArr[13] = a22;
        fArr[14] = a23;
        fArr[15] = a24;
    }
}
