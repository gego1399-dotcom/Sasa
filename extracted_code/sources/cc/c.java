package cc;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f23668a;

    /* renamed from: b, reason: collision with root package name */
    public int f23669b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23670c;

    public final void a(Object obj) {
        int i10;
        obj.getClass();
        int length = this.f23668a.length;
        int i11 = this.f23669b;
        int i12 = i11 + 1;
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i12 <= length) {
            i10 = length;
        } else {
            i10 = (length >> 1) + length + 1;
            if (i10 < i12) {
                int highestOneBit = Integer.highestOneBit(i11);
                i10 = highestOneBit + highestOneBit;
            }
            if (i10 < 0) {
                i10 = Integer.MAX_VALUE;
            }
        }
        if (i10 > length || this.f23670c) {
            this.f23668a = Arrays.copyOf(this.f23668a, i10);
            this.f23670c = false;
        }
        Object[] objArr = this.f23668a;
        int i13 = this.f23669b;
        this.f23669b = i13 + 1;
        objArr[i13] = obj;
    }
}
