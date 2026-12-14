package ej;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f44187a;

    /* renamed from: b, reason: collision with root package name */
    public final c[] f44188b;

    /* renamed from: c, reason: collision with root package name */
    public long f44189c;

    public b(int i10, ThreadFactory threadFactory) {
        this.f44187a = i10;
        this.f44188b = new c[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f44188b[i11] = new c(threadFactory);
        }
    }
}
