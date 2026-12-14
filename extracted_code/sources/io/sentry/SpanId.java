package io.sentry;

import java.util.Objects;

/* loaded from: classes.dex */
public final class SpanId implements P {

    /* renamed from: b, reason: collision with root package name */
    public static final SpanId f47996b = new SpanId("00000000-0000-0000-0000-000000000000".replace("-", "").substring(0, 16));

    /* renamed from: a, reason: collision with root package name */
    public volatile String f47997a;

    public SpanId(String str) {
        Objects.requireNonNull(str, "value is required");
        this.f47997a = str;
    }

    public final String a() {
        String str;
        String str2 = this.f47997a;
        if (str2 != null) {
            return str2;
        }
        synchronized (this) {
            try {
                str = this.f47997a;
                if (str == null) {
                    byte[] bArr = new byte[8];
                    io.sentry.util.n.a().b(bArr);
                    byte b7 = (byte) (bArr[6] & 15);
                    bArr[6] = b7;
                    bArr[6] = (byte) (b7 | 64);
                    long j10 = 0;
                    for (int i10 = 0; i10 < 8; i10++) {
                        j10 = (j10 << 8) | (bArr[i10] & 255);
                    }
                    char[] cArr = new char[16];
                    io.sentry.util.r.a(cArr, j10);
                    String str3 = new String(cArr);
                    this.f47997a = str3;
                    str = str3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SpanId.class != obj.getClass()) {
            return false;
        }
        return a().equals(((SpanId) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.u(a());
    }

    public final String toString() {
        return a();
    }
}
