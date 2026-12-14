package Qk;

import bk.InterfaceC1536h;
import com.huawei.hms.flutter.map.constants.Param;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0737s extends X {

    /* renamed from: b, reason: collision with root package name */
    public final X f13052b;

    /* renamed from: c, reason: collision with root package name */
    public final X f13053c;

    public C0737s(X x10, X x11) {
        this.f13052b = x10;
        this.f13053c = x11;
    }

    @Override // Qk.X
    public final boolean a() {
        return this.f13052b.a() || this.f13053c.a();
    }

    @Override // Qk.X
    public final boolean b() {
        return this.f13052b.b() || this.f13053c.b();
    }

    @Override // Qk.X
    public final InterfaceC1536h c(InterfaceC1536h annotations) {
        Intrinsics.d(annotations, "annotations");
        return this.f13053c.c(this.f13052b.c(annotations));
    }

    @Override // Qk.X
    public final U d(AbstractC0744z abstractC0744z) {
        U d7 = this.f13052b.d(abstractC0744z);
        return d7 == null ? this.f13053c.d(abstractC0744z) : d7;
    }

    @Override // Qk.X
    public final AbstractC0744z f(int i10, AbstractC0744z topLevelType) {
        Intrinsics.d(topLevelType, "topLevelType");
        AbstractC3533l.p(i10, Param.POSITION);
        return this.f13053c.f(i10, this.f13052b.f(i10, topLevelType));
    }
}
