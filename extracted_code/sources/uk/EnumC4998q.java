package uk;

/* renamed from: uk.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC4998q implements Ak.r {
    AT_MOST_ONCE(0),
    EXACTLY_ONCE(1),
    AT_LEAST_ONCE(2);


    /* renamed from: a, reason: collision with root package name */
    public final int f56364a;

    EnumC4998q(int i10) {
        this.f56364a = i10;
    }

    @Override // Ak.r
    public final int getNumber() {
        return this.f56364a;
    }
}
