package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f50935a;

    /* renamed from: b, reason: collision with root package name */
    public int f50936b;

    /* renamed from: c, reason: collision with root package name */
    public int f50937c;

    /* renamed from: d, reason: collision with root package name */
    public int f50938d;

    /* renamed from: e, reason: collision with root package name */
    public int f50939e;

    public e(CharSequence string) {
        Intrinsics.d(string, "string");
        this.f50935a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f50936b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f50939e < 0) {
            this.f50936b = 2;
            return false;
        }
        CharSequence charSequence = this.f50935a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i13 = this.f50937c; i13 < length2; i13++) {
            char charAt = charSequence.charAt(i13);
            if (charAt == '\n' || charAt == '\r') {
                i10 = (charAt == '\r' && (i11 = i13 + 1) < charSequence.length() && charSequence.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f50936b = 1;
                this.f50939e = i10;
                this.f50938d = length;
                return true;
            }
        }
        i10 = -1;
        this.f50936b = 1;
        this.f50939e = i10;
        this.f50938d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f50936b = 0;
        int i10 = this.f50938d;
        int i11 = this.f50937c;
        this.f50937c = this.f50939e + i10;
        return this.f50935a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
