package com.google.android.gms.internal.auth;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.auth.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2051c0 extends IOException {
    public static C2051c0 a() {
        return new C2051c0("Protocol message had invalid UTF-8.");
    }

    public static C2051c0 b() {
        return new C2051c0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C2051c0 c() {
        return new C2051c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
