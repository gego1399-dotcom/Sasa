package hd;

import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class Y extends cc.i {

    /* renamed from: b, reason: collision with root package name */
    public final Object f46257b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f46258c;

    public Y(Object obj) {
        super(1);
        this.f46257b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f46258c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f46258c) {
            throw new NoSuchElementException();
        }
        this.f46258c = true;
        return this.f46257b;
    }
}
