package com.google.android.gms.internal.auth;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.auth.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2049b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f29397a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f29398b;

    static {
        Charset.forName("US-ASCII");
        f29397a = Charset.forName(Constants.ENCODING);
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f29398b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
