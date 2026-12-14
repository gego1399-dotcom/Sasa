package f0;

import B.AbstractC0130d;
import B.AbstractC0173z;
import B.C0;
import B.P0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class I extends Lambda implements Kj.n {

    /* renamed from: d, reason: collision with root package name */
    public static final I f44305d;

    /* renamed from: e, reason: collision with root package name */
    public static final I f44306e;

    /* renamed from: f, reason: collision with root package name */
    public static final I f44307f;

    /* renamed from: g, reason: collision with root package name */
    public static final I f44308g;

    /* renamed from: h, reason: collision with root package name */
    public static final I f44309h;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44310c;

    static {
        int i10 = 3;
        f44305d = new I(i10, 0);
        f44306e = new I(i10, 1);
        f44307f = new I(i10, 2);
        f44308g = new I(i10, 3);
        f44309h = new I(i10, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(int i10, int i11) {
        super(i10);
        this.f44310c = i11;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f44310c) {
            case 0:
                ((Number) obj3).intValue();
                C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
                c3507s.W(-543659263);
                P0 j10 = AbstractC0130d.j(150, 0, null, 6);
                c3507s.p(false);
                return j10;
            case 1:
                ((Number) obj3).intValue();
                C3507s c3507s2 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s2.W(1276209157);
                P0 j11 = AbstractC0130d.j(150, 0, null, 6);
                c3507s2.p(false);
                return j11;
            case 2:
                ((Number) obj3).intValue();
                C3507s c3507s3 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s3.W(1528582156);
                P0 j12 = AbstractC0130d.j(150, 0, null, 6);
                c3507s3.p(false);
                return j12;
            case 3:
                C0 c0 = (C0) obj;
                ((Number) obj3).intValue();
                C3507s c3507s4 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s4.W(-1154662212);
                s sVar = s.f44391a;
                s sVar2 = s.f44392b;
                Object j13 = c0.c(sVar, sVar2) ? AbstractC0130d.j(67, 0, AbstractC0173z.f1322d, 2) : (c0.c(sVar2, sVar) || c0.c(s.f44393c, sVar2)) ? new P0(83, 67, AbstractC0173z.f1322d) : AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, null, 7);
                c3507s4.p(false);
                return j13;
            default:
                ((Number) obj3).intValue();
                C3507s c3507s5 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s5.W(-1868044898);
                P0 j14 = AbstractC0130d.j(150, 0, null, 6);
                c3507s5.p(false);
                return j14;
        }
    }
}
