package Rh;

import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14545a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f14546b;

    /* renamed from: c, reason: collision with root package name */
    public final MethodChannel f14547c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.plugin.common.a f14548d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14549e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14550f;

    public x(Jh.b bVar, boolean z5) {
        MethodChannel methodChannel = new MethodChannel(bVar, "flutter/restoration", Sh.u.f15103b, null);
        this.f14549e = false;
        this.f14550f = false;
        w wVar = new w(this);
        this.f14547c = methodChannel;
        this.f14545a = z5;
        methodChannel.b(wVar);
    }

    public static HashMap a(byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.put("enabled", Boolean.TRUE);
        hashMap.put("data", bArr);
        return hashMap;
    }
}
