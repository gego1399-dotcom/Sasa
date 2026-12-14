package B;

/* loaded from: classes3.dex */
public interface B extends InterfaceC0148m {
    @Override // B.InterfaceC0148m
    default R0 a(Q0 q02) {
        return new V0(this);
    }

    default float b(float f6, float f10, float f11) {
        return d(e(f6, f10, f11), f6, f10, f11);
    }

    float c(long j10, float f6, float f10, float f11);

    float d(long j10, float f6, float f10, float f11);

    long e(float f6, float f10, float f11);
}
