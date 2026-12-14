package G0;

import java.util.ArrayList;
import java.util.List;

/* renamed from: G0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0395d {

    /* renamed from: a, reason: collision with root package name */
    public final String f5351a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5352b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5353c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5354d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5355e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5356f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5357g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5358h;

    /* renamed from: i, reason: collision with root package name */
    public final List f5359i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f5360j;

    public C0395d(String str, float f6, float f10, float f11, float f12, float f13, float f14, float f15, List list, int i10) {
        str = (i10 & 1) != 0 ? "" : str;
        f6 = (i10 & 2) != 0 ? 0.0f : f6;
        f10 = (i10 & 4) != 0 ? 0.0f : f10;
        f11 = (i10 & 8) != 0 ? 0.0f : f11;
        f12 = (i10 & 16) != 0 ? 1.0f : f12;
        f13 = (i10 & 32) != 0 ? 1.0f : f13;
        f14 = (i10 & 64) != 0 ? 0.0f : f14;
        f15 = (i10 & 128) != 0 ? 0.0f : f15;
        list = (i10 & 256) != 0 ? J.f5315a : list;
        ArrayList arrayList = new ArrayList();
        this.f5351a = str;
        this.f5352b = f6;
        this.f5353c = f10;
        this.f5354d = f11;
        this.f5355e = f12;
        this.f5356f = f13;
        this.f5357g = f14;
        this.f5358h = f15;
        this.f5359i = list;
        this.f5360j = arrayList;
    }
}
