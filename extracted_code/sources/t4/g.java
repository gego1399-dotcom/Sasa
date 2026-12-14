package T4;

import O4.y;
import O4.z;
import U4.h;
import W4.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g extends b {

    /* renamed from: b, reason: collision with root package name */
    public final int f15655b;

    static {
        Intrinsics.c(y.d("NetworkNotRoamingCtrlr"), "tagWithPrefix(...)");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h tracker) {
        super(tracker);
        Intrinsics.d(tracker, "tracker");
        this.f15655b = 7;
    }

    @Override // T4.d
    public final boolean a(o workSpec) {
        Intrinsics.d(workSpec, "workSpec");
        return workSpec.f17592j.f11116a == z.f11165d;
    }

    @Override // T4.b
    public final int c() {
        return this.f15655b;
    }

    @Override // T4.b
    public final boolean d(Object obj) {
        S4.e value = (S4.e) obj;
        Intrinsics.d(value, "value");
        return (value.f15001a && value.f15004d && !value.f15005e) ? false : true;
    }
}
