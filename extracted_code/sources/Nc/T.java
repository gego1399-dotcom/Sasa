package nc;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzbh;

/* loaded from: classes3.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final String f52436a;

    /* renamed from: b, reason: collision with root package name */
    public final String f52437b;

    /* renamed from: c, reason: collision with root package name */
    public final long f52438c;

    /* renamed from: d, reason: collision with root package name */
    public final long f52439d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f52440e;

    public T(long j10, long j11, Bundle bundle, String str, String str2) {
        this.f52436a = str;
        this.f52437b = str2;
        this.f52440e = bundle;
        this.f52438c = j10;
        this.f52439d = j11;
    }

    public static T a(zzbh zzbhVar) {
        String str = zzbhVar.f30821a;
        String str2 = zzbhVar.f30823c;
        return new T(zzbhVar.f30824d, zzbhVar.f30825e, zzbhVar.f30822b.x0(), str, str2);
    }

    public final zzbh b() {
        zzbf zzbfVar = new zzbf(new Bundle(this.f52440e));
        return new zzbh(this.f52436a, zzbfVar, this.f52437b, this.f52438c, this.f52439d);
    }

    public final String toString() {
        String obj = this.f52440e.toString();
        String str = this.f52437b;
        int length = String.valueOf(str).length();
        String str2 = this.f52436a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + obj.length());
        A.B.z(sb2, "origin=", str, ",name=", str2);
        return A.B.q(sb2, ",params=", obj);
    }
}
