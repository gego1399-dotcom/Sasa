package zj;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: zj.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5429b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final C5429b f59199a = new C5429b();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable a2 = (Comparable) obj;
        Comparable b7 = (Comparable) obj2;
        Intrinsics.d(a2, "a");
        Intrinsics.d(b7, "b");
        return b7.compareTo(a2);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return C5428a.f59198a;
    }
}
