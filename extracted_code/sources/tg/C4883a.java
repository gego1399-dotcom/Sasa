package tg;

import android.net.Uri;
import java.util.HashMap;

/* renamed from: tg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4883a {

    /* renamed from: a, reason: collision with root package name */
    public final String f55185a;

    /* renamed from: b, reason: collision with root package name */
    public final String f55186b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f55187c;

    /* renamed from: d, reason: collision with root package name */
    public final long f55188d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f55189e;

    public C4883a(String str, String str2, Uri uri, long j10, byte[] bArr) {
        this.f55185a = str;
        this.f55186b = str2;
        this.f55188d = j10;
        this.f55189e = bArr;
        this.f55187c = uri;
    }

    public final HashMap a() {
        HashMap hashMap = new HashMap();
        hashMap.put("path", this.f55185a);
        hashMap.put("name", this.f55186b);
        hashMap.put("size", Long.valueOf(this.f55188d));
        hashMap.put("bytes", this.f55189e);
        hashMap.put("identifier", this.f55187c.toString());
        return hashMap;
    }
}
