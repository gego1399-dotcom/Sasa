package Rd;

import android.os.Build;
import h1.AbstractC3533l;

/* renamed from: Rd.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0829u0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14298a;

    public C0829u0(boolean z5) {
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.CODENAME;
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f14298a = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0829u0)) {
            return false;
        }
        C0829u0 c0829u0 = (C0829u0) obj;
        String str = Build.VERSION.RELEASE;
        if (!str.equals(str)) {
            return false;
        }
        String str2 = Build.VERSION.CODENAME;
        return str2.equals(str2) && this.f14298a == c0829u0.f14298a;
    }

    public final int hashCode() {
        return ((((Build.VERSION.RELEASE.hashCode() ^ 1000003) * 1000003) ^ Build.VERSION.CODENAME.hashCode()) * 1000003) ^ (this.f14298a ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OsData{osRelease=");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append(", osCodeName=");
        sb2.append(Build.VERSION.CODENAME);
        sb2.append(", isRooted=");
        return AbstractC3533l.l(sb2, this.f14298a, "}");
    }
}
