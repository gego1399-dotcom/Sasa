package yl;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xl.AbstractC5236d;
import xl.C5238f;

/* loaded from: classes4.dex */
public final class w extends AbstractC5356b {

    /* renamed from: f, reason: collision with root package name */
    public final C5238f f58638f;

    /* renamed from: g, reason: collision with root package name */
    public final int f58639g;

    /* renamed from: h, reason: collision with root package name */
    public int f58640h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AbstractC5236d json, C5238f c5238f) {
        super(json, null);
        Intrinsics.d(json, "json");
        this.f58638f = c5238f;
        this.f58639g = c5238f.f57789a.size();
        this.f58640h = -1;
    }

    @Override // yl.AbstractC5356b
    public final String R(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // yl.AbstractC5356b
    public final xl.n T() {
        return this.f58638f;
    }

    @Override // vl.InterfaceC5072a
    public final int l(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        int i10 = this.f58640h;
        if (i10 >= this.f58639g - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f58640h = i11;
        return i11;
    }

    @Override // yl.AbstractC5356b
    public final xl.n o(String tag) {
        Intrinsics.d(tag, "tag");
        return (xl.n) this.f58638f.f57789a.get(Integer.parseInt(tag));
    }
}
