package kotlin.jvm.internal;

import Rj.InterfaceC0848d;
import Rj.InterfaceC0849e;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public final class C implements Rj.y {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0849e f50888a;

    /* renamed from: b, reason: collision with root package name */
    public final List f50889b;

    /* renamed from: c, reason: collision with root package name */
    public final Rj.y f50890c;

    /* renamed from: d, reason: collision with root package name */
    public final int f50891d;

    public C(InterfaceC0849e classifier, List arguments, Rj.y yVar, int i10) {
        Intrinsics.d(classifier, "classifier");
        Intrinsics.d(arguments, "arguments");
        this.f50888a = classifier;
        this.f50889b = arguments;
        this.f50890c = yVar;
        this.f50891d = i10;
    }

    @Override // Rj.y
    public final boolean a() {
        return (this.f50891d & 1) != 0;
    }

    @Override // Rj.y
    public final InterfaceC0849e b() {
        return this.f50888a;
    }

    public final String d(boolean z5) {
        InterfaceC0849e interfaceC0849e = this.f50888a;
        InterfaceC0848d interfaceC0848d = interfaceC0849e instanceof InterfaceC0848d ? (InterfaceC0848d) interfaceC0849e : null;
        Class A9 = interfaceC0848d != null ? A2.k.A(interfaceC0848d) : null;
        String obj = A9 == null ? interfaceC0849e.toString() : (this.f50891d & 4) != 0 ? "kotlin.Nothing" : A9.isArray() ? Intrinsics.areEqual(A9, boolean[].class) ? "kotlin.BooleanArray" : Intrinsics.areEqual(A9, char[].class) ? "kotlin.CharArray" : Intrinsics.areEqual(A9, byte[].class) ? "kotlin.ByteArray" : Intrinsics.areEqual(A9, short[].class) ? "kotlin.ShortArray" : Intrinsics.areEqual(A9, int[].class) ? "kotlin.IntArray" : Intrinsics.areEqual(A9, float[].class) ? "kotlin.FloatArray" : Intrinsics.areEqual(A9, long[].class) ? "kotlin.LongArray" : Intrinsics.areEqual(A9, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array" : (z5 && A9.isPrimitive()) ? A2.k.B((InterfaceC0848d) interfaceC0849e).getName() : A9.getName();
        List list = this.f50889b;
        String i10 = j0.f.i(obj, list.isEmpty() ? "" : CollectionsKt.T(list, ", ", "<", ">", new W7.p(25, this), 24), a() ? "?" : "");
        Rj.y yVar = this.f50890c;
        if (!(yVar instanceof C)) {
            return i10;
        }
        String d7 = ((C) yVar).d(true);
        if (Intrinsics.areEqual(d7, i10)) {
            return i10;
        }
        if (Intrinsics.areEqual(d7, i10 + '?')) {
            return i10 + '!';
        }
        return "(" + i10 + ".." + d7 + ')';
    }

    @Override // Rj.y
    public final List e() {
        return this.f50889b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C)) {
            return false;
        }
        C c2 = (C) obj;
        return Intrinsics.areEqual(this.f50888a, c2.f50888a) && Intrinsics.areEqual(this.f50889b, c2.f50889b) && Intrinsics.areEqual(this.f50890c, c2.f50890c) && this.f50891d == c2.f50891d;
    }

    @Override // Rj.InterfaceC0846b
    public final List getAnnotations() {
        return CollectionsKt.emptyList();
    }

    public final int hashCode() {
        return Integer.hashCode(this.f50891d) + A.B.g(this.f50888a.hashCode() * 31, 31, this.f50889b);
    }

    public final int i() {
        return this.f50891d;
    }

    public final Rj.y j() {
        return this.f50890c;
    }

    public final String toString() {
        return d(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C(InterfaceC0849e classifier, List arguments, boolean z5) {
        this(classifier, arguments, null, z5 ? 1 : 0);
        Intrinsics.d(classifier, "classifier");
        Intrinsics.d(arguments, "arguments");
    }
}
