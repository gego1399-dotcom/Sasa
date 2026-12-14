package androidx.compose.foundation.layout;

import B.F;
import I.C0459b;
import I.EnumC0480x;
import T0.G0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e0.AbstractC3120k0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.C4822c;
import t0.C4828i;
import t0.C4829j;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final FillElement f20740a = new FillElement(EnumC0480x.f6906b);

    /* renamed from: b, reason: collision with root package name */
    public static final FillElement f20741b;

    /* renamed from: c, reason: collision with root package name */
    public static final WrapContentElement f20742c;

    /* renamed from: d, reason: collision with root package name */
    public static final WrapContentElement f20743d;

    /* renamed from: e, reason: collision with root package name */
    public static final WrapContentElement f20744e;

    /* renamed from: f, reason: collision with root package name */
    public static final WrapContentElement f20745f;

    static {
        EnumC0480x enumC0480x = EnumC0480x.f6907c;
        f20741b = new FillElement(enumC0480x);
        C4828i c4828i = C4822c.f54981k;
        EnumC0480x enumC0480x2 = EnumC0480x.f6905a;
        int i10 = 1;
        f20742c = new WrapContentElement(enumC0480x2, new C0459b(c4828i, i10), c4828i);
        C4828i c4828i2 = C4822c.f54980j;
        f20743d = new WrapContentElement(enumC0480x2, new C0459b(c4828i2, i10), c4828i2);
        C4829j c4829j = C4822c.f54975e;
        int i11 = 5;
        f20744e = new WrapContentElement(enumC0480x, new F(i11, c4829j), c4829j);
        C4829j c4829j2 = C4822c.f54971a;
        f20745f = new WrapContentElement(enumC0480x, new F(i11, c4829j2), c4829j2);
    }

    public static final InterfaceC4837r a(InterfaceC4837r interfaceC4837r, float f6, float f10) {
        return interfaceC4837r.d(new UnspecifiedConstraintsElement(f6, f10));
    }

    public static final InterfaceC4837r b(InterfaceC4837r interfaceC4837r, float f6) {
        return interfaceC4837r.d(new SizeElement(BitmapDescriptorFactory.HUE_RED, f6, BitmapDescriptorFactory.HUE_RED, f6, G0.f15252a, 5));
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r, float f6, float f10) {
        return interfaceC4837r.d(new SizeElement(BitmapDescriptorFactory.HUE_RED, f6, BitmapDescriptorFactory.HUE_RED, f10, G0.f15252a, 5));
    }

    public static /* synthetic */ InterfaceC4837r d(InterfaceC4837r interfaceC4837r, float f6, float f10, int i10) {
        if ((i10 & 1) != 0) {
            f6 = Float.NaN;
        }
        if ((i10 & 2) != 0) {
            f10 = Float.NaN;
        }
        return c(interfaceC4837r, f6, f10);
    }

    public static final InterfaceC4837r e(InterfaceC4837r interfaceC4837r, float f6) {
        return interfaceC4837r.d(new SizeElement(f6, f6, f6, f6, false, (Function1) G0.f15252a));
    }

    public static InterfaceC4837r f(InterfaceC4837r interfaceC4837r, float f6, float f10, float f11, float f12, int i10) {
        return interfaceC4837r.d(new SizeElement(f6, (i10 & 2) != 0 ? Float.NaN : f10, (i10 & 4) != 0 ? Float.NaN : f11, (i10 & 8) != 0 ? Float.NaN : f12, false, (Function1) G0.f15252a));
    }

    public static final InterfaceC4837r g(InterfaceC4837r interfaceC4837r, float f6) {
        return interfaceC4837r.d(new SizeElement(f6, f6, f6, f6, true, (Function1) G0.f15252a));
    }

    public static final InterfaceC4837r h(InterfaceC4837r interfaceC4837r, float f6, float f10) {
        return interfaceC4837r.d(new SizeElement(f6, f10, f6, f10, true, (Function1) G0.f15252a));
    }

    public static final InterfaceC4837r i(InterfaceC4837r interfaceC4837r, float f6, float f10, float f11, float f12) {
        return interfaceC4837r.d(new SizeElement(f6, f10, f11, f12, true, (Function1) G0.f15252a));
    }

    public static /* synthetic */ InterfaceC4837r j(InterfaceC4837r interfaceC4837r, float f6, float f10, int i10) {
        float f11 = AbstractC3120k0.f43665f;
        if ((i10 & 1) != 0) {
            f6 = Float.NaN;
        }
        if ((i10 & 4) != 0) {
            f11 = Float.NaN;
        }
        return i(interfaceC4837r, f6, f10, f11, Float.NaN);
    }

    public static final InterfaceC4837r k(InterfaceC4837r interfaceC4837r, float f6) {
        return interfaceC4837r.d(new SizeElement(f6, BitmapDescriptorFactory.HUE_RED, f6, BitmapDescriptorFactory.HUE_RED, G0.f15252a, 10));
    }

    public static final InterfaceC4837r l(InterfaceC4837r interfaceC4837r, float f6, float f10) {
        return interfaceC4837r.d(new SizeElement(f6, BitmapDescriptorFactory.HUE_RED, f10, BitmapDescriptorFactory.HUE_RED, G0.f15252a, 10));
    }

    public static /* synthetic */ InterfaceC4837r m(InterfaceC4837r interfaceC4837r, float f6, float f10, int i10) {
        if ((i10 & 1) != 0) {
            f6 = Float.NaN;
        }
        if ((i10 & 2) != 0) {
            f10 = Float.NaN;
        }
        return l(interfaceC4837r, f6, f10);
    }

    public static InterfaceC4837r n(InterfaceC4837r interfaceC4837r) {
        C4828i c4828i = C4822c.f54981k;
        return interfaceC4837r.d(Intrinsics.areEqual(c4828i, c4828i) ? f20742c : Intrinsics.areEqual(c4828i, C4822c.f54980j) ? f20743d : new WrapContentElement(EnumC0480x.f6905a, new C0459b(c4828i, 1), c4828i));
    }

    public static InterfaceC4837r o(InterfaceC4837r interfaceC4837r, C4829j c4829j, int i10) {
        C4829j c4829j2 = C4822c.f54975e;
        if ((i10 & 1) != 0) {
            c4829j = c4829j2;
        }
        return interfaceC4837r.d(Intrinsics.areEqual(c4829j, c4829j2) ? f20744e : Intrinsics.areEqual(c4829j, C4822c.f54971a) ? f20745f : new WrapContentElement(EnumC0480x.f6907c, new F(5, c4829j), c4829j));
    }
}
