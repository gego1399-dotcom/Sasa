package wk;

import com.huawei.hms.android.SystemUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.C4075e;
import kotlin.collections.CollectionsKt;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC5122a {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f57084a;

    /* renamed from: b, reason: collision with root package name */
    public final int f57085b;

    /* renamed from: c, reason: collision with root package name */
    public final int f57086c;

    /* renamed from: d, reason: collision with root package name */
    public final int f57087d;

    /* renamed from: e, reason: collision with root package name */
    public final List f57088e;

    public AbstractC5122a(int... numbers) {
        List emptyList;
        Intrinsics.d(numbers, "numbers");
        this.f57084a = numbers;
        Integer M8 = ArraysKt.M(0, numbers);
        this.f57085b = M8 != null ? M8.intValue() : -1;
        Integer M10 = ArraysKt.M(1, numbers);
        this.f57086c = M10 != null ? M10.intValue() : -1;
        Integer M11 = ArraysKt.M(2, numbers);
        this.f57087d = M11 != null ? M11.intValue() : -1;
        if (numbers.length <= 3) {
            emptyList = CollectionsKt.emptyList();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(j0.f.j(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, '.'));
            }
            emptyList = CollectionsKt.G0(new C4075e(new n(numbers), 3, numbers.length));
        }
        this.f57088e = emptyList;
    }

    public final boolean a(int i10, int i11, int i12) {
        int i13 = this.f57085b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f57086c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f57087d >= i12;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(getClass(), obj.getClass())) {
            return false;
        }
        AbstractC5122a abstractC5122a = (AbstractC5122a) obj;
        return this.f57085b == abstractC5122a.f57085b && this.f57086c == abstractC5122a.f57086c && this.f57087d == abstractC5122a.f57087d && Intrinsics.areEqual(this.f57088e, abstractC5122a.f57088e);
    }

    public final int hashCode() {
        int i10 = this.f57085b;
        int i11 = (i10 * 31) + this.f57086c + i10;
        int i12 = (i11 * 31) + this.f57087d + i11;
        return this.f57088e.hashCode() + (i12 * 31) + i12;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f57084a) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? SystemUtils.UNKNOWN : CollectionsKt.T(arrayList, ".", null, null, null, 62);
    }
}
