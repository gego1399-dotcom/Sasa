package kb;

import com.google.android.recaptcha.internal.I7;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: kb.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4026a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterable f50635a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f50636b;

    public C4026a(ArrayList arrayList, byte[] bArr) {
        this.f50635a = arrayList;
        this.f50636b = bArr;
    }

    public static I7 a() {
        return new I7();
    }

    public final Iterable b() {
        return this.f50635a;
    }

    public final byte[] c() {
        return this.f50636b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4026a) {
            C4026a c4026a = (C4026a) obj;
            if (this.f50635a.equals(c4026a.f50635a) && Arrays.equals(this.f50636b, c4026a.f50636b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f50635a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f50636b);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.f50635a + ", extras=" + Arrays.toString(this.f50636b) + "}";
    }
}
