package org.mp4parser.boxes.microsoft;

import java.util.Date;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f53696a;

    /* renamed from: b, reason: collision with root package name */
    public String f53697b;

    /* renamed from: c, reason: collision with root package name */
    public long f53698c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f53699d;

    /* renamed from: e, reason: collision with root package name */
    public Date f53700e;

    public final int a() {
        int i10 = this.f53696a;
        if (i10 == 8) {
            return (this.f53697b.length() * 2) + 8;
        }
        if (i10 == 19 || i10 == 21) {
            return 14;
        }
        return this.f53699d.length + 6;
    }

    public final String toString() {
        int i10 = this.f53696a;
        if (i10 == 8) {
            return "[string]" + this.f53697b;
        }
        if (i10 == 19) {
            return "[long]" + this.f53698c;
        }
        if (i10 != 21) {
            return "[GUID](nonParsed)";
        }
        return "[filetime]" + this.f53700e.toString();
    }
}
