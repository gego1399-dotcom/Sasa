package a0;

/* renamed from: a0.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1050D {

    /* renamed from: a, reason: collision with root package name */
    public static final float f19429a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f19430b;

    /* renamed from: c, reason: collision with root package name */
    public static final a1.z f19431c = new a1.z("SelectionHandleInfo");

    static {
        float f6 = 25;
        f19429a = f6;
        f19430b = f6;
    }

    public static final long a(long j10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - 1.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }
}
