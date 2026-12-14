package e1;

import java.text.CharacterIterator;

/* renamed from: e1.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3159h implements CharacterIterator {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f43869a;

    /* renamed from: b, reason: collision with root package name */
    public final int f43870b;

    /* renamed from: c, reason: collision with root package name */
    public int f43871c = 0;

    public C3159h(CharSequence charSequence, int i10) {
        this.f43869a = charSequence;
        this.f43870b = i10;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i10 = this.f43871c;
        if (i10 == this.f43870b) {
            return (char) 65535;
        }
        return this.f43869a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f43871c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f43870b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f43871c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i10 = this.f43870b;
        if (i10 == 0) {
            this.f43871c = i10;
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.f43871c = i11;
        return this.f43869a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i10 = this.f43871c + 1;
        this.f43871c = i10;
        int i11 = this.f43870b;
        if (i10 < i11) {
            return this.f43869a.charAt(i10);
        }
        this.f43871c = i11;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i10 = this.f43871c;
        if (i10 <= 0) {
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.f43871c = i11;
        return this.f43869a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i10) {
        if (i10 > this.f43870b || i10 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f43871c = i10;
        return current();
    }
}
