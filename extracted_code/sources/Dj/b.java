package Dj;

import j0.f;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.RandomAccess;
import kotlin.collections.AbstractC4076f;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b extends AbstractC4076f implements a, RandomAccess, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Enum[] f3569a;

    public b(Enum[] entries) {
        Intrinsics.d(entries, "entries");
        this.f3569a = entries;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new c(this.f3569a);
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r42 = (Enum) obj;
        return ((Enum) ArraysKt.N(r42.ordinal(), this.f3569a)) == r42;
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        return this.f3569a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Enum[] enumArr = this.f3569a;
        int length = enumArr.length;
        if (i10 < 0 || i10 >= length) {
            throw new IndexOutOfBoundsException(f.g(i10, "index: ", length, ", size: "));
        }
        return enumArr[i10];
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r42 = (Enum) obj;
        int ordinal = r42.ordinal();
        if (((Enum) ArraysKt.N(ordinal, this.f3569a)) == r42) {
            return ordinal;
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r42 = (Enum) obj;
        int ordinal = r42.ordinal();
        if (((Enum) ArraysKt.N(ordinal, this.f3569a)) == r42) {
            return ordinal;
        }
        return -1;
    }
}
