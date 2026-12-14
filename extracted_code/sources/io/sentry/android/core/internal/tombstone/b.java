package io.sentry.android.core.internal.tombstone;

import Rj.J;
import io.sentry.protocol.DebugImage;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f48472a;

    /* renamed from: b, reason: collision with root package name */
    public String f48473b;

    /* renamed from: c, reason: collision with root package name */
    public long f48474c;

    /* renamed from: d, reason: collision with root package name */
    public long f48475d;

    /* renamed from: e, reason: collision with root package name */
    public long f48476e;

    /* renamed from: f, reason: collision with root package name */
    public long f48477f;

    /* renamed from: g, reason: collision with root package name */
    public long f48478g;

    public final DebugImage a() {
        long j10 = this.f48474c;
        String str = this.f48473b;
        if (str.isEmpty()) {
            return null;
        }
        DebugImage debugImage = new DebugImage();
        debugImage.setCodeId(str);
        debugImage.setCodeFile(this.f48472a);
        String g8 = J.g(str);
        if (g8 != null) {
            str = g8;
        }
        debugImage.setDebugId(str);
        debugImage.setImageAddr(String.format("0x%x", Long.valueOf(j10)));
        debugImage.setImageSize(this.f48475d - j10);
        debugImage.setType("elf");
        return debugImage;
    }
}
