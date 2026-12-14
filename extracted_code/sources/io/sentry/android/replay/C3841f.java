package io.sentry.android.replay;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.sentry.android.replay.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3841f {

    /* renamed from: a, reason: collision with root package name */
    public final File f48825a;

    /* renamed from: b, reason: collision with root package name */
    public final int f48826b;

    /* renamed from: c, reason: collision with root package name */
    public final long f48827c;

    public C3841f(File file, int i10, long j10) {
        this.f48825a = file;
        this.f48826b = i10;
        this.f48827c = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3841f)) {
            return false;
        }
        C3841f c3841f = (C3841f) obj;
        return Intrinsics.areEqual(this.f48825a, c3841f.f48825a) && this.f48826b == c3841f.f48826b && this.f48827c == c3841f.f48827c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f48827c) + A.B.e(this.f48826b, this.f48825a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GeneratedVideo(video=");
        sb2.append(this.f48825a);
        sb2.append(", frameCount=");
        sb2.append(this.f48826b);
        sb2.append(", duration=");
        return Rh.C.r(sb2, this.f48827c, ')');
    }
}
