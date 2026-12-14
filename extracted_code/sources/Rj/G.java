package Rj;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class G implements TypeVariable, Type {

    /* renamed from: a, reason: collision with root package name */
    public final z f14571a;

    public G(z zVar) {
        this.f14571a = zVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !Intrinsics.areEqual(this.f14571a.getName(), ((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        int collectionSizeOrDefault;
        List upperBounds = this.f14571a.getUpperBounds();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(upperBounds, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(J.k((y) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        throw new NotImplementedError(Rh.C.p("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f14571a));
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return this.f14571a.getName();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return this.f14571a.getName();
    }

    public final int hashCode() {
        this.f14571a.getName().getClass();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return this.f14571a.getName();
    }
}
