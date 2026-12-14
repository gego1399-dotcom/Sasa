package Oj;

import java.util.Random;

/* loaded from: classes.dex */
public abstract class a extends e {
    @Override // Oj.e
    public final int a(int i10) {
        return ((-i10) >> 31) & (g().nextInt() >>> (32 - i10));
    }

    @Override // Oj.e
    public final int b() {
        return g().nextInt();
    }

    @Override // Oj.e
    public final int c(int i10) {
        return g().nextInt(i10);
    }

    @Override // Oj.e
    public final long e() {
        return g().nextLong();
    }

    public abstract Random g();
}
