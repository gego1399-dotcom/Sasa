package Sk;

import ak.InterfaceC1165I;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import ak.InterfaceC1206y;
import bk.C1535g;
import bk.InterfaceC1536h;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class c implements InterfaceC1206y {

    /* renamed from: a, reason: collision with root package name */
    public static final c f15108a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final C5435f f15109b = C5435f.g("<Error module>");

    /* renamed from: c, reason: collision with root package name */
    public static final List f15110c;

    /* renamed from: d, reason: collision with root package name */
    public static final Xj.e f15111d;

    static {
        CollectionsKt.emptyList();
        f15110c = CollectionsKt.emptyList();
        Xj.e eVar = Xj.e.f18394f;
        f15111d = Xj.e.f18394f;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return null;
    }

    @Override // ak.InterfaceC1206y
    public final InterfaceC1165I Q1(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // ak.InterfaceC1206y
    public final List X1() {
        return f15110c;
    }

    @Override // ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1191j c3() {
        return this;
    }

    @Override // ak.InterfaceC1206y
    public final Collection e(C5432c fqName, Function1 nameFilter) {
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(nameFilter, "nameFilter");
        return CollectionsKt.emptyList();
    }

    @Override // ak.InterfaceC1206y
    public final Object e2(D2.a capability) {
        Intrinsics.d(capability, "capability");
        return null;
    }

    @Override // bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        return C1535g.f23178a;
    }

    @Override // ak.InterfaceC1191j
    public final C5435f getName() {
        return f15109b;
    }

    @Override // ak.InterfaceC1206y
    public final Xj.h i() {
        return f15111d;
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        return null;
    }

    @Override // ak.InterfaceC1206y
    public final boolean s1(InterfaceC1206y targetModule) {
        Intrinsics.d(targetModule, "targetModule");
        return false;
    }
}
