package Vl;

import java.util.RandomAccess;
import kotlin.collections.AbstractC4076f;

/* loaded from: classes.dex */
public final class z extends AbstractC4076f implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final C1022m[] f17197a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f17198b;

    public z(C1022m[] c1022mArr, int[] iArr) {
        this.f17197a = c1022mArr;
        this.f17198b = iArr;
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C1022m) {
            return super.contains((C1022m) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        return this.f17197a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return this.f17197a[i10];
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C1022m) {
            return super.indexOf((C1022m) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C1022m) {
            return super.lastIndexOf((C1022m) obj);
        }
        return -1;
    }
}
