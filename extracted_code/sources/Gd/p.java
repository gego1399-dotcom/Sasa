package gd;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class p implements Iterator {

    /* renamed from: b, reason: collision with root package name */
    public String f45297b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f45298c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC3369b f45299d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f45300e;

    /* renamed from: g, reason: collision with root package name */
    public int f45302g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f45303h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q f45304i;

    /* renamed from: a, reason: collision with root package name */
    public int f45296a = 2;

    /* renamed from: f, reason: collision with root package name */
    public int f45301f = 0;

    public p(q qVar, r rVar, CharSequence charSequence, int i10) {
        this.f45303h = i10;
        this.f45304i = qVar;
        this.f45299d = rVar.f45305a;
        this.f45300e = rVar.f45306b;
        this.f45302g = rVar.f45308d;
        this.f45298c = charSequence;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        r3 = r3 + 1;
     */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean hasNext() {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gd.p.hasNext():boolean");
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f45296a = 2;
        String str = this.f45297b;
        this.f45297b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
