package ck;

import Ok.s;
import ak.InterfaceC1186e;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: ck.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1662a implements InterfaceC1663b, InterfaceC1665d {

    /* renamed from: b, reason: collision with root package name */
    public static final C1662a f24106b = new C1662a(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C1662a f24107c = new C1662a(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C1662a f24108d = new C1662a(2);

    /* renamed from: e, reason: collision with root package name */
    public static final C1662a f24109e = new C1662a(3);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24110a;

    public /* synthetic */ C1662a(int i10) {
        this.f24110a = i10;
    }

    @Override // ck.InterfaceC1663b
    public Collection a(InterfaceC1186e classDescriptor) {
        Intrinsics.d(classDescriptor, "classDescriptor");
        return CollectionsKt.emptyList();
    }

    @Override // ck.InterfaceC1663b
    public Collection b(InterfaceC1186e interfaceC1186e) {
        return CollectionsKt.emptyList();
    }

    @Override // ck.InterfaceC1663b
    public Collection c(InterfaceC1186e interfaceC1186e) {
        return CollectionsKt.emptyList();
    }

    @Override // ck.InterfaceC1665d
    public boolean d(InterfaceC1186e classDescriptor, s sVar) {
        switch (this.f24110a) {
            case 1:
                Intrinsics.d(classDescriptor, "classDescriptor");
                return true;
            default:
                Intrinsics.d(classDescriptor, "classDescriptor");
                return !sVar.getAnnotations().y0(AbstractC1666e.f24111a);
        }
    }

    @Override // ck.InterfaceC1663b
    public Collection e(C5435f name, InterfaceC1186e classDescriptor) {
        Intrinsics.d(name, "name");
        Intrinsics.d(classDescriptor, "classDescriptor");
        return CollectionsKt.emptyList();
    }
}
