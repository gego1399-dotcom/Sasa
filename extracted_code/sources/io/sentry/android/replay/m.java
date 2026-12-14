package io.sentry.android.replay;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final File f48851a;

    /* renamed from: b, reason: collision with root package name */
    public final long f48852b;

    /* renamed from: c, reason: collision with root package name */
    public final String f48853c;

    public m(File screenshot, long j10, String str) {
        Intrinsics.d(screenshot, "screenshot");
        this.f48851a = screenshot;
        this.f48852b = j10;
        this.f48853c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f48851a, mVar.f48851a) && this.f48852b == mVar.f48852b && Intrinsics.areEqual(this.f48853c, mVar.f48853c);
    }

    public final int hashCode() {
        int f6 = A.B.f(this.f48851a.hashCode() * 31, 31, this.f48852b);
        String str = this.f48853c;
        return f6 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReplayFrame(screenshot=");
        sb2.append(this.f48851a);
        sb2.append(", timestamp=");
        sb2.append(this.f48852b);
        sb2.append(", screen=");
        return Rh.C.s(sb2, this.f48853c, ')');
    }
}
