package zj;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: zj.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5428a implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final C5428a f59198a = new C5428a();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable a2 = (Comparable) obj;
        Comparable b7 = (Comparable) obj2;
        Intrinsics.d(a2, "a");
        Intrinsics.d(b7, "b");
        return a2.compareTo(b7);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return C5429b.f59199a;
    }
}
