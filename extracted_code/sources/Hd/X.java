package hd;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class X implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public static final X f46255a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ X[] f46256b;

    static {
        X x10 = new X("INSTANCE", 0);
        f46255a = x10;
        f46256b = new X[]{x10};
    }

    public static X valueOf(String str) {
        return (X) Enum.valueOf(X.class, str);
    }

    public static X[] values() {
        return (X[]) f46256b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        P4.y.w("no calls to next() since the last call to remove()", false);
    }
}
