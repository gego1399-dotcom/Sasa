package androidx.compose.ui.graphics;

import A0.B;
import A0.M;
import A0.Q;
import A0.W;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class a {
    public static final InterfaceC4837r a(InterfaceC4837r interfaceC4837r, Function1 function1) {
        return interfaceC4837r.d(new BlockGraphicsLayerElement(function1));
    }

    public static InterfaceC4837r b(InterfaceC4837r interfaceC4837r, float f6, float f10, float f11, float f12, Q q5, int i10) {
        float f13 = (i10 & 1) != 0 ? 1.0f : f6;
        float f14 = (i10 & 2) != 0 ? 1.0f : f10;
        float f15 = (i10 & 4) != 0 ? 1.0f : f11;
        float f16 = (i10 & 32) != 0 ? 0.0f : f12;
        long j10 = W.f283b;
        Q q10 = (i10 & 2048) != 0 ? M.f243a : q5;
        long j11 = B.f225a;
        return interfaceC4837r.d(new GraphicsLayerElement(f13, f14, f15, f16, j10, q10, false, j11, j11));
    }

    public static InterfaceC4837r c(InterfaceC4837r interfaceC4837r, float f6, float f10, Q q5, int i10) {
        float f11 = (i10 & 1) != 0 ? 1.0f : f6;
        float f12 = (i10 & 4) != 0 ? 1.0f : f10;
        long j10 = W.f283b;
        Q q10 = (i10 & 2048) != 0 ? M.f243a : q5;
        boolean z5 = (i10 & 4096) == 0;
        long j11 = B.f225a;
        return interfaceC4837r.d(new GraphicsLayerElement(f11, 1.0f, f12, BitmapDescriptorFactory.HUE_RED, j10, q10, z5, j11, j11));
    }
}
