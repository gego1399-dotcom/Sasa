package kotlin.collections;

import java.util.AbstractSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class j extends AbstractSet implements Set, Lj.e {
    public abstract int f();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return f();
    }
}
