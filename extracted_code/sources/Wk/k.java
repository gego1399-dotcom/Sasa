package Wk;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final C5435f f18056a;

    /* renamed from: b, reason: collision with root package name */
    public final Regex f18057b;

    /* renamed from: c, reason: collision with root package name */
    public final Collection f18058c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f18059d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1044e[] f18060e;

    public k(C5435f c5435f, Regex regex, Collection collection, Function1 function1, InterfaceC1044e... interfaceC1044eArr) {
        this.f18056a = c5435f;
        this.f18057b = regex;
        this.f18058c = collection;
        this.f18059d = function1;
        this.f18060e = interfaceC1044eArr;
    }

    public /* synthetic */ k(C5435f c5435f, InterfaceC1044e[] interfaceC1044eArr) {
        this(c5435f, interfaceC1044eArr, h.f18053c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(C5435f name, InterfaceC1044e[] interfaceC1044eArr, Function1 additionalChecks) {
        this(name, null, null, additionalChecks, (InterfaceC1044e[]) Arrays.copyOf(interfaceC1044eArr, interfaceC1044eArr.length));
        Intrinsics.d(name, "name");
        Intrinsics.d(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ k(Collection collection, InterfaceC1044e[] interfaceC1044eArr) {
        this(collection, interfaceC1044eArr, j.f18055c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(Collection nameList, InterfaceC1044e[] interfaceC1044eArr, Function1 additionalChecks) {
        this(null, null, nameList, additionalChecks, (InterfaceC1044e[]) Arrays.copyOf(interfaceC1044eArr, interfaceC1044eArr.length));
        Intrinsics.d(nameList, "nameList");
        Intrinsics.d(additionalChecks, "additionalChecks");
    }
}
