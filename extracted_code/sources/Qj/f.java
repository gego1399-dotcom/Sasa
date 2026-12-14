package Qj;

import java.util.NoSuchElementException;
import kotlin.collections.x;

/* loaded from: classes.dex */
public final class f extends x {

    /* renamed from: a, reason: collision with root package name */
    public final int f12960a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12961b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12962c;

    /* renamed from: d, reason: collision with root package name */
    public int f12963d;

    public f(int i10, int i11, int i12) {
        this.f12960a = i12;
        this.f12961b = i11;
        boolean z5 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z5 = true;
        }
        this.f12962c = z5;
        this.f12963d = z5 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12962c;
    }

    @Override // kotlin.collections.x
    public final int nextInt() {
        int i10 = this.f12963d;
        if (i10 != this.f12961b) {
            this.f12963d = this.f12960a + i10;
            return i10;
        }
        if (!this.f12962c) {
            throw new NoSuchElementException();
        }
        this.f12962c = false;
        return i10;
    }
}
