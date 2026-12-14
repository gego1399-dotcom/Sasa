package T4;

import O4.z;
import U4.h;
import W4.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e extends b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15652b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15653c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h tracker, int i10) {
        super(tracker);
        this.f15652b = i10;
        switch (i10) {
            case 1:
                Intrinsics.d(tracker, "tracker");
                super(tracker);
                this.f15653c = 7;
                break;
            default:
                Intrinsics.d(tracker, "tracker");
                this.f15653c = 7;
                break;
        }
    }

    @Override // T4.d
    public final boolean a(o workSpec) {
        switch (this.f15652b) {
            case 0:
                Intrinsics.d(workSpec, "workSpec");
                if (workSpec.f17592j.f11116a == z.f11163b) {
                }
                break;
            default:
                Intrinsics.d(workSpec, "workSpec");
                if (workSpec.f17592j.f11116a == z.f11164c) {
                }
                break;
        }
        return false;
    }

    @Override // T4.b
    public final int c() {
        switch (this.f15652b) {
        }
        return this.f15653c;
    }

    @Override // T4.b
    public final boolean d(Object obj) {
        switch (this.f15652b) {
            case 0:
                S4.e value = (S4.e) obj;
                Intrinsics.d(value, "value");
                if (value.f15005e || !value.f15001a || !value.f15002b) {
                }
                break;
            default:
                S4.e value2 = (S4.e) obj;
                Intrinsics.d(value2, "value");
                if (!value2.f15001a || value2.f15003c || value2.f15005e) {
                }
                break;
        }
        return true;
    }
}
