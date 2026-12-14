package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* loaded from: classes3.dex */
public final class I7 {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f29746a;

    /* renamed from: b, reason: collision with root package name */
    public final C2261o6 f29747b;

    /* renamed from: c, reason: collision with root package name */
    public final gd.o f29748c;

    /* renamed from: d, reason: collision with root package name */
    public final hd.J f29749d;

    public I7(Uri uri, C2261o6 c2261o6, gd.o oVar, hd.J j10) {
        this.f29746a = uri;
        this.f29747b = c2261o6;
        this.f29748c = oVar;
        this.f29749d = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof I7)) {
            return false;
        }
        I7 i72 = (I7) obj;
        if (!this.f29746a.equals(i72.f29746a) || !this.f29747b.equals(i72.f29747b) || !this.f29748c.equals(i72.f29748c) || !this.f29749d.equals(i72.f29749d)) {
            return false;
        }
        Object obj2 = L7.f29813a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((((((((((((this.f29746a.hashCode() ^ 1000003) * 1000003) ^ this.f29747b.hashCode()) * 1000003) ^ this.f29748c.hashCode()) * 1000003) ^ this.f29749d.hashCode()) * 1000003) ^ L7.f29813a.hashCode()) * 1000003) ^ 1231) * 1000003) ^ 1237;
    }

    public final String toString() {
        String obj = this.f29746a.toString();
        int length = obj.length();
        String abstractC2245n0 = this.f29747b.toString();
        int length2 = abstractC2245n0.length();
        L7 l72 = L7.f29813a;
        String valueOf = String.valueOf(this.f29748c);
        String valueOf2 = String.valueOf(this.f29749d);
        String obj2 = l72.toString();
        int length3 = valueOf.length();
        int length4 = valueOf2.length();
        StringBuilder sb2 = new StringBuilder(length + 34 + length2 + 10 + length3 + 13 + length4 + 16 + obj2.length() + 32 + String.valueOf(true).length() + 22);
        A.B.z(sb2, "ProtoDataStoreConfig{uri=", obj, ", schema=", abstractC2245n0);
        A.B.z(sb2, ", handler=", valueOf, ", migrations=", valueOf2);
        return Rh.C.u(sb2, ", variantConfig=", obj2, ", useGeneratedExtensionRegistry=true, enableTracing=false}");
    }
}
