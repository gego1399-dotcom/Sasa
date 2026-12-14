package Sk;

import Qk.Q;
import ak.InterfaceC1191j;
import h1.AbstractC3533l;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f15153a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final c f15154b = c.f15108a;

    /* renamed from: c, reason: collision with root package name */
    public static final a f15155c = new a(C5435f.g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{"unknown class"}, 1))));

    /* renamed from: d, reason: collision with root package name */
    public static final f f15156d = c(h.CYCLIC_SUPERTYPES, new String[0]);

    /* renamed from: e, reason: collision with root package name */
    public static final f f15157e = c(h.ERROR_PROPERTY_TYPE, new String[0]);

    /* renamed from: f, reason: collision with root package name */
    public static final Set f15158f = o.i(new d());

    public static final e a(int i10, String... strArr) {
        AbstractC3533l.p(i10, "kind");
        return b(i10, (String[]) Arrays.copyOf(strArr, strArr.length), false);
    }

    public static final e b(int i10, String[] formatParams, boolean z5) {
        AbstractC3533l.p(i10, "kind");
        Intrinsics.d(formatParams, "formatParams");
        if (!z5) {
            return new e(i10, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        }
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        Intrinsics.d(formatParams2, "formatParams");
        return new j(i10, (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    public static final f c(h kind, String... strArr) {
        Intrinsics.d(kind, "kind");
        List arguments = CollectionsKt.emptyList();
        String[] formatParams = (String[]) Arrays.copyOf(strArr, strArr.length);
        Intrinsics.d(arguments, "arguments");
        Intrinsics.d(formatParams, "formatParams");
        return e(kind, arguments, d(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static g d(h kind, String... formatParams) {
        Intrinsics.d(kind, "kind");
        Intrinsics.d(formatParams, "formatParams");
        return new g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static f e(h kind, List arguments, Q q5, String... formatParams) {
        Intrinsics.d(kind, "kind");
        Intrinsics.d(arguments, "arguments");
        Intrinsics.d(formatParams, "formatParams");
        return new f(q5, a(7, q5.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final boolean f(InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j != null) {
            return (interfaceC1191j instanceof a) || (interfaceC1191j.j() instanceof a) || interfaceC1191j == f15154b;
        }
        return false;
    }
}
