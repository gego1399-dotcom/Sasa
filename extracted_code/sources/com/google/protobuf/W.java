package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes.dex */
public class W extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public boolean f33415a;

    public static class a extends W {
    }

    public static W a() {
        return new W("Protocol message contained an invalid tag (zero).");
    }

    public static W b() {
        return new W("Protocol message had invalid UTF-8.");
    }

    public static a c() {
        return new a("Protocol message tag had invalid wire type.");
    }

    public static W d() {
        return new W("CodedInputStream encountered a malformed varint.");
    }

    public static W e() {
        return new W("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static W f() {
        return new W("Failed to parse the message.");
    }

    public static W g() {
        return new W("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
