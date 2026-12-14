package O;

import A0.M;
import A0.Q;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.InterfaceC4633e;
import q1.t;
import z0.C5367e;

/* loaded from: classes3.dex */
public abstract class a implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final b f10994a;

    /* renamed from: b, reason: collision with root package name */
    public final b f10995b;

    /* renamed from: c, reason: collision with root package name */
    public final b f10996c;

    /* renamed from: d, reason: collision with root package name */
    public final b f10997d;

    public a(b bVar, b bVar2, b bVar3, b bVar4) {
        this.f10994a = bVar;
        this.f10995b = bVar2;
        this.f10996c = bVar3;
        this.f10997d = bVar4;
    }

    public static /* synthetic */ a c(a aVar, d dVar, d dVar2, d dVar3, int i10) {
        b bVar = dVar;
        if ((i10 & 1) != 0) {
            bVar = aVar.f10994a;
        }
        b bVar2 = aVar.f10995b;
        b bVar3 = dVar2;
        if ((i10 & 4) != 0) {
            bVar3 = aVar.f10996c;
        }
        return aVar.b(bVar, bVar2, bVar3, dVar3);
    }

    @Override // A0.Q
    public final M a(long j10, t tVar, InterfaceC4633e interfaceC4633e) {
        float a2 = this.f10994a.a(j10, interfaceC4633e);
        float a10 = this.f10995b.a(j10, interfaceC4633e);
        float a11 = this.f10996c.a(j10, interfaceC4633e);
        float a12 = this.f10997d.a(j10, interfaceC4633e);
        float c2 = C5367e.c(j10);
        float f6 = a2 + a12;
        if (f6 > c2) {
            float f10 = c2 / f6;
            a2 *= f10;
            a12 *= f10;
        }
        float f11 = a10 + a11;
        if (f11 > c2) {
            float f12 = c2 / f11;
            a10 *= f12;
            a11 *= f12;
        }
        if (a2 < BitmapDescriptorFactory.HUE_RED || a10 < BitmapDescriptorFactory.HUE_RED || a11 < BitmapDescriptorFactory.HUE_RED || a12 < BitmapDescriptorFactory.HUE_RED) {
            H.b.a("Corner size in Px can't be negative(topStart = " + a2 + ", topEnd = " + a10 + ", bottomEnd = " + a11 + ", bottomStart = " + a12 + ")!");
        }
        return d(j10, a2, a10, a11, a12, tVar);
    }

    public abstract a b(b bVar, b bVar2, b bVar3, b bVar4);

    public abstract M d(long j10, float f6, float f10, float f11, float f12, t tVar);
}
