package androidx.datastore.preferences.protobuf;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f21200a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f21201b;

    static {
        Charset.forName("US-ASCII");
        f21200a = Charset.forName(Constants.ENCODING);
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f21201b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new C1275i(bArr, 0, 0, false).e(0);
        } catch (C e10) {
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
}
