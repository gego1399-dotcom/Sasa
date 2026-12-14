package kotlin.collections;

import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n extends AbstractC4076f implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f50850a;

    public n(int[] iArr) {
        this.f50850a = iArr;
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return ArraysKt.r(this.f50850a, ((Number) obj).intValue());
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        return this.f50850a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(this.f50850a[i10]);
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            return ArraysKt.O(((Number) obj).intValue(), this.f50850a);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection
    public final boolean isEmpty() {
        return this.f50850a.length == 0;
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.f50850a;
        Intrinsics.d(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (intValue == iArr[length]) {
                    return length;
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
        }
        return -1;
    }
}
