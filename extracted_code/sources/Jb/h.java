package jb;

import C2.G;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f49987a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f49988b;

    /* renamed from: c, reason: collision with root package name */
    public final l f49989c;

    /* renamed from: d, reason: collision with root package name */
    public final long f49990d;

    /* renamed from: e, reason: collision with root package name */
    public final long f49991e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f49992f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f49993g;

    /* renamed from: h, reason: collision with root package name */
    public final String f49994h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f49995i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f49996j;

    public h(String str, Integer num, l lVar, long j10, long j11, HashMap hashMap, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f49987a = str;
        this.f49988b = num;
        this.f49989c = lVar;
        this.f49990d = j10;
        this.f49991e = j11;
        this.f49992f = hashMap;
        this.f49993g = num2;
        this.f49994h = str2;
        this.f49995i = bArr;
        this.f49996j = bArr2;
    }

    public final String a(String str) {
        String str2 = (String) this.f49992f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f49992f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final G c() {
        G g8 = new G();
        String str = this.f49987a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        g8.f2266a = str;
        g8.f2267b = this.f49988b;
        g8.f2272g = this.f49993g;
        g8.f2273h = this.f49994h;
        g8.f2274i = this.f49995i;
        g8.f2275j = this.f49996j;
        l lVar = this.f49989c;
        if (lVar == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        g8.f2268c = lVar;
        g8.f2269d = Long.valueOf(this.f49990d);
        g8.f2270e = Long.valueOf(this.f49991e);
        g8.f2271f = new HashMap(this.f49992f);
        return g8;
    }

    public final boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String str2 = hVar.f49994h;
            Integer num3 = hVar.f49993g;
            Integer num4 = hVar.f49988b;
            if (this.f49987a.equals(hVar.f49987a) && ((num = this.f49988b) != null ? num.equals(num4) : num4 == null) && this.f49989c.equals(hVar.f49989c) && this.f49990d == hVar.f49990d && this.f49991e == hVar.f49991e && this.f49992f.equals(hVar.f49992f) && ((num2 = this.f49993g) != null ? num2.equals(num3) : num3 == null) && ((str = this.f49994h) != null ? str.equals(str2) : str2 == null)) {
                boolean z5 = hVar instanceof h;
                if (Arrays.equals(this.f49995i, z5 ? hVar.f49995i : hVar.f49995i)) {
                    if (Arrays.equals(this.f49996j, z5 ? hVar.f49996j : hVar.f49996j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f49987a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f49988b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f49989c.hashCode()) * 1000003;
        long j10 = this.f49990d;
        int i10 = (hashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f49991e;
        int hashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f49992f.hashCode()) * 1000003;
        Integer num2 = this.f49993g;
        int hashCode4 = (hashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f49994h;
        return ((((hashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f49995i)) * 1000003) ^ Arrays.hashCode(this.f49996j);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f49987a + ", code=" + this.f49988b + ", encodedPayload=" + this.f49989c + ", eventMillis=" + this.f49990d + ", uptimeMillis=" + this.f49991e + ", autoMetadata=" + this.f49992f + ", productId=" + this.f49993g + ", pseudonymousId=" + this.f49994h + ", experimentIdsClear=" + Arrays.toString(this.f49995i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f49996j) + "}";
    }
}
