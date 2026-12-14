package ak;

import java.util.ArrayList;

/* renamed from: ak.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1207z extends AbstractC1177V {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f20057a;

    public C1207z(ArrayList arrayList) {
        this.f20057a = arrayList;
        if (kotlin.collections.y.x(arrayList).size() != arrayList.size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f20057a + ')';
    }
}
