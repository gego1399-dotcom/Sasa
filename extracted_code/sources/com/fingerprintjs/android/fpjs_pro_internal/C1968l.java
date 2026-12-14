package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.AbstractC1963k;
import com.fingerprintjs.android.fpjs_pro_internal.Y0;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1968l {

    /* renamed from: a, reason: collision with root package name */
    public final Z0 f28265a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28266b;

    /* renamed from: c, reason: collision with root package name */
    public final C1952h3 f28267c;

    public C1968l(Z0 z02, String str, C1952h3 c1952h3) {
        this.f28265a = z02;
        this.f28266b = str;
        this.f28267c = c1952h3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void a(List list) {
        N14263A23323 a2 = this.f28267c.a(list);
        if (!(a2 instanceof component8)) {
            if (!(a2 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            byte[] bArr = (byte[]) ((component8) a2).component9;
            ((az) this.f28265a).b(this.f28266b, bArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized N14263A23323 b() {
        N14263A23323 a2 = ((az) this.f28265a).a(this.f28266b);
        if (a2 instanceof component8) {
            N14263A23323 b7 = this.f28267c.b((byte[]) ((component8) a2).component9);
            if (b7 instanceof component8) {
                return b7;
            }
            if (!(b7 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            return new setTopP6481(AbstractC1963k.a.f28248a);
        }
        if (!(a2 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        Y0 y02 = (Y0) ((setTopP6481) a2).vD14832N6715;
        if (Intrinsics.areEqual(y02, Y0.b.f27856a)) {
            return new component8(CollectionsKt.emptyList());
        }
        if (!Intrinsics.areEqual(y02, Y0.a.f27855a)) {
            throw new NoWhenBranchMatchedException();
        }
        return new setTopP6481(AbstractC1963k.a.f28248a);
    }
}
