package T4;

import W4.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c extends b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15650b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15651c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(U4.e tracker, int i10) {
        super(tracker);
        this.f15650b = i10;
        switch (i10) {
            case 2:
                Intrinsics.d(tracker, "tracker");
                super(tracker);
                this.f15651c = 9;
                break;
            default:
                Intrinsics.d(tracker, "tracker");
                this.f15651c = 6;
                break;
        }
    }

    @Override // T4.d
    public final boolean a(o workSpec) {
        switch (this.f15650b) {
            case 0:
                Intrinsics.d(workSpec, "workSpec");
                return workSpec.f17592j.f11118c;
            case 1:
                Intrinsics.d(workSpec, "workSpec");
                return workSpec.f17592j.f11120e;
            default:
                Intrinsics.d(workSpec, "workSpec");
                return workSpec.f17592j.f11121f;
        }
    }

    @Override // T4.b
    public final int c() {
        switch (this.f15650b) {
        }
        return this.f15651c;
    }

    @Override // T4.b
    public final boolean d(Object obj) {
        boolean booleanValue;
        switch (this.f15650b) {
            case 0:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
            default:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !booleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(U4.a tracker) {
        super(tracker);
        this.f15650b = 1;
        Intrinsics.d(tracker, "tracker");
        this.f15651c = 5;
    }
}
