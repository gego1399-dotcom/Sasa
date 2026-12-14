package bk;

import Qk.AbstractC0744z;
import Uj.o0;
import ak.InterfaceC1170N;
import java.util.Map;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* renamed from: bk.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1538j implements InterfaceC1530b {

    /* renamed from: a, reason: collision with root package name */
    public final Xj.h f23181a;

    /* renamed from: b, reason: collision with root package name */
    public final C5432c f23182b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f23183c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f23184d;

    public C1538j(Xj.h hVar, C5432c fqName, Map map) {
        Intrinsics.d(fqName, "fqName");
        this.f23181a = hVar;
        this.f23182b = fqName;
        this.f23183c = map;
        this.f23184d = LazyKt.a(kotlin.j.f50883a, new o0(9, this));
    }

    @Override // bk.InterfaceC1530b
    public final Map a() {
        return this.f23183c;
    }

    @Override // bk.InterfaceC1530b
    public final InterfaceC1170N b() {
        return InterfaceC1170N.f20014i0;
    }

    @Override // bk.InterfaceC1530b
    public final C5432c c() {
        return this.f23182b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // bk.InterfaceC1530b
    public final AbstractC0744z getType() {
        Object value = this.f23184d.getValue();
        Intrinsics.c(value, "<get-type>(...)");
        return (AbstractC0744z) value;
    }
}
