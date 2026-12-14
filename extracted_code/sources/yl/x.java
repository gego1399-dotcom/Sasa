package yl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import wl.C5137J;
import xl.AbstractC5236d;
import xl.C5227A;

/* loaded from: classes4.dex */
public final class x extends v {

    /* renamed from: j, reason: collision with root package name */
    public final C5227A f58641j;

    /* renamed from: k, reason: collision with root package name */
    public final List f58642k;

    /* renamed from: l, reason: collision with root package name */
    public final int f58643l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AbstractC5236d json, C5227A c5227a) {
        super(json, c5227a, (String) null, 12);
        Intrinsics.d(json, "json");
        this.f58641j = c5227a;
        List G02 = CollectionsKt.G0(c5227a.f57771a.keySet());
        this.f58642k = G02;
        this.f58643l = G02.size() * 2;
        this.m = -1;
    }

    @Override // yl.v, yl.AbstractC5356b
    public final String R(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return (String) this.f58642k.get(i10 / 2);
    }

    @Override // yl.v, yl.AbstractC5356b
    public final xl.n T() {
        return this.f58641j;
    }

    @Override // yl.v
    /* renamed from: Y */
    public final C5227A T() {
        return this.f58641j;
    }

    @Override // yl.v, yl.AbstractC5356b, vl.InterfaceC5072a
    public final void c(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
    }

    @Override // yl.v, vl.InterfaceC5072a
    public final int l(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        int i10 = this.m;
        if (i10 >= this.f58643l - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.m = i11;
        return i11;
    }

    @Override // yl.v, yl.AbstractC5356b
    public final xl.n o(String tag) {
        Intrinsics.d(tag, "tag");
        if (this.m % 2 != 0) {
            return (xl.n) kotlin.collections.y.o(tag, this.f58641j);
        }
        C5137J c5137j = xl.o.f57813a;
        return new xl.t(tag, true);
    }
}
