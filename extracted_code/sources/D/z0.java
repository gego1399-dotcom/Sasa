package D;

import A0.AbstractC0071o;
import S0.AbstractC0881p;
import S0.InterfaceC0883s;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class z0 extends AbstractC0881p implements InterfaceC0883s {

    /* renamed from: q, reason: collision with root package name */
    public final C0240m f3047q;

    /* renamed from: r, reason: collision with root package name */
    public final H f3048r;

    /* renamed from: s, reason: collision with root package name */
    public RenderNode f3049s;

    public z0(M0.O o3, C0240m c0240m, H h6) {
        this.f3047q = c0240m;
        this.f3048r = h6;
        K0(o3);
    }

    public static boolean N0(float f6, EdgeEffect edgeEffect, Canvas canvas) {
        if (f6 == BitmapDescriptorFactory.HUE_RED) {
            return edgeEffect.draw(canvas);
        }
        int save = canvas.save();
        canvas.rotate(f6);
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f7  */
    @Override // S0.InterfaceC0883s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(S0.M r25) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.z0.I(S0.M):void");
    }

    public final RenderNode O0() {
        RenderNode renderNode = this.f3049s;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode b7 = AbstractC0071o.b();
        this.f3049s = b7;
        return b7;
    }
}
