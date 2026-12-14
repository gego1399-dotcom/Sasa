package com.google.crypto.tink.shaded.protobuf;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f32869a = Charset.forName("US-ASCII");

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f32870b = Charset.forName(Constants.ENCODING);

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f32871c;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f32871c = bArr;
        ByteBuffer.wrap(bArr);
        int i10 = (0 - 0) + 0;
        try {
            if (i10 < 0) {
                throw F.e();
            }
            if (i10 > Integer.MAX_VALUE) {
                throw F.f();
            }
        } catch (F e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static A c(Object obj, Object obj2) {
        A a2 = (A) ((AbstractC2606a) obj);
        AbstractC2629y abstractC2629y = (AbstractC2629y) a2.f(5);
        abstractC2629y.c();
        AbstractC2629y.d(abstractC2629y.f32986b, a2);
        AbstractC2606a abstractC2606a = (AbstractC2606a) obj2;
        if (!abstractC2629y.f32985a.getClass().isInstance(abstractC2606a)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        abstractC2629y.c();
        AbstractC2629y.d(abstractC2629y.f32986b, (A) abstractC2606a);
        return abstractC2629y.b();
    }
}
