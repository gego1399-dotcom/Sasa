package wl;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wl.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5171u extends AbstractC5170t {
    @Override // wl.AbstractC5138a
    public final Iterator c(Object obj) {
        Collection collection = (Collection) obj;
        Intrinsics.d(collection, "<this>");
        return collection.iterator();
    }

    @Override // wl.AbstractC5138a
    public final int d(Object obj) {
        Collection collection = (Collection) obj;
        Intrinsics.d(collection, "<this>");
        return collection.size();
    }
}
