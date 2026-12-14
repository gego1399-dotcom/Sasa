package r9;

import androidx.activity.result.ActivityResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: r9.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4705c implements InterfaceC4706d {

    /* renamed from: a, reason: collision with root package name */
    public final ActivityResult f54536a;

    public C4705c(ActivityResult activityResult) {
        Intrinsics.d(activityResult, "activityResult");
        this.f54536a = activityResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4705c) && Intrinsics.areEqual(this.f54536a, ((C4705c) obj).f54536a);
    }

    public final int hashCode() {
        return this.f54536a.hashCode();
    }

    public final String toString() {
        return "Result(activityResult=" + this.f54536a + ")";
    }
}
