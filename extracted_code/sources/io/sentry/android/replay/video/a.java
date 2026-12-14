package io.sentry.android.replay.video;

import A.B;
import Rh.C;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final File f48951a;

    /* renamed from: b, reason: collision with root package name */
    public final int f48952b;

    /* renamed from: c, reason: collision with root package name */
    public final int f48953c;

    /* renamed from: d, reason: collision with root package name */
    public final int f48954d;

    /* renamed from: e, reason: collision with root package name */
    public final int f48955e;

    /* renamed from: f, reason: collision with root package name */
    public final String f48956f = "video/avc";

    public a(File file, int i10, int i11, int i12, int i13) {
        this.f48951a = file;
        this.f48952b = i10;
        this.f48953c = i11;
        this.f48954d = i12;
        this.f48955e = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f48951a, aVar.f48951a) && this.f48952b == aVar.f48952b && this.f48953c == aVar.f48953c && this.f48954d == aVar.f48954d && this.f48955e == aVar.f48955e && Intrinsics.areEqual(this.f48956f, aVar.f48956f);
    }

    public final int hashCode() {
        return this.f48956f.hashCode() + B.e(this.f48955e, B.e(this.f48954d, B.e(this.f48953c, B.e(this.f48952b, this.f48951a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MuxerConfig(file=");
        sb2.append(this.f48951a);
        sb2.append(", recordingWidth=");
        sb2.append(this.f48952b);
        sb2.append(", recordingHeight=");
        sb2.append(this.f48953c);
        sb2.append(", frameRate=");
        sb2.append(this.f48954d);
        sb2.append(", bitRate=");
        sb2.append(this.f48955e);
        sb2.append(", mimeType=");
        return C.s(sb2, this.f48956f, ')');
    }
}
