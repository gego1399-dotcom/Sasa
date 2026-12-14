package v3;

import androidx.media3.common.b;
import java.util.Arrays;
import java.util.Objects;
import z2.C5387m;
import z2.E;
import z2.InterfaceC5374C;

/* renamed from: v3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5018a implements InterfaceC5374C {

    /* renamed from: g, reason: collision with root package name */
    public static final b f56614g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f56615h;

    /* renamed from: a, reason: collision with root package name */
    public final String f56616a;

    /* renamed from: b, reason: collision with root package name */
    public final String f56617b;

    /* renamed from: c, reason: collision with root package name */
    public final long f56618c;

    /* renamed from: d, reason: collision with root package name */
    public final long f56619d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f56620e;

    /* renamed from: f, reason: collision with root package name */
    public int f56621f;

    static {
        C5387m c5387m = new C5387m();
        c5387m.m = E.p("application/id3");
        f56614g = new b(c5387m);
        C5387m c5387m2 = new C5387m();
        c5387m2.m = E.p("application/x-scte35");
        f56615h = new b(c5387m2);
    }

    public C5018a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f56616a = str;
        this.f56617b = str2;
        this.f56618c = j10;
        this.f56619d = j11;
        this.f56620e = bArr;
    }

    @Override // z2.InterfaceC5374C
    public final b a() {
        String str = this.f56616a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f56615h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f56614g;
            default:
                return null;
        }
    }

    @Override // z2.InterfaceC5374C
    public final byte[] c() {
        if (a() != null) {
            return this.f56620e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5018a.class == obj.getClass()) {
            C5018a c5018a = (C5018a) obj;
            if (this.f56618c == c5018a.f56618c && this.f56619d == c5018a.f56619d && Objects.equals(this.f56616a, c5018a.f56616a) && Objects.equals(this.f56617b, c5018a.f56617b) && Arrays.equals(this.f56620e, c5018a.f56620e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f56621f == 0) {
            String str = this.f56616a;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f56617b;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j10 = this.f56618c;
            int i10 = (hashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f56619d;
            this.f56621f = Arrays.hashCode(this.f56620e) + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
        }
        return this.f56621f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f56616a + ", id=" + this.f56619d + ", durationMs=" + this.f56618c + ", value=" + this.f56617b;
    }
}
