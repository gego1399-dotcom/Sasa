package Rh;

import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f14511a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14512b;

    /* renamed from: c, reason: collision with root package name */
    public final double f14513c;

    /* renamed from: d, reason: collision with root package name */
    public final double f14514d;

    /* renamed from: e, reason: collision with root package name */
    public final double f14515e;

    /* renamed from: f, reason: collision with root package name */
    public final double f14516f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14517g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14518h;

    /* renamed from: i, reason: collision with root package name */
    public final ByteBuffer f14519i;

    public n(int i10, String str, double d7, double d8, double d10, double d11, int i11, int i12, ByteBuffer byteBuffer) {
        this.f14511a = i10;
        this.f14512b = str;
        this.f14515e = d7;
        this.f14516f = d8;
        this.f14513c = d10;
        this.f14514d = d11;
        this.f14517g = i11;
        this.f14518h = i12;
        this.f14519i = byteBuffer;
    }

    public static n a(String str, ByteBuffer byteBuffer, int i10, int i11) {
        return new n(i10, str, 0.0d, 0.0d, 0.0d, 0.0d, i11, 0, byteBuffer);
    }

    public static n b(String str, ByteBuffer byteBuffer, int i10, int i11) {
        return new n(i10, str, 0.0d, 0.0d, 0.0d, 0.0d, i11, 3, byteBuffer);
    }

    public static n c(int i10, String str, double d7, double d8, double d10, double d11, int i11, boolean z5, ByteBuffer byteBuffer) {
        return new n(i10, str, d7, d8, d10, d11, i11, z5 ? 2 : 1, byteBuffer);
    }
}
