package d0;

import S0.AbstractC0882q;
import androidx.compose.material.ripple.RippleNode;
import com.google.android.recaptcha.internal.I7;
import java.util.LinkedHashMap;

/* renamed from: d0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2817b extends RippleNode implements InterfaceC2823h {

    /* renamed from: x, reason: collision with root package name */
    public C2822g f41549x;

    /* renamed from: y, reason: collision with root package name */
    public C2824i f41550y;

    @Override // t0.AbstractC4836q
    public final void D0() {
        C2822g c2822g = this.f41549x;
        if (c2822g != null) {
            Y();
            I7 i72 = c2822g.f41563d;
            C2824i c2824i = (C2824i) ((LinkedHashMap) i72.f31782a).get(this);
            if (c2824i != null) {
                c2824i.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) i72.f31782a;
                C2824i c2824i2 = (C2824i) linkedHashMap.get(this);
                if (c2824i2 != null) {
                }
                linkedHashMap.remove(this);
                c2822g.f41562c.add(c2824i);
            }
        }
    }

    @Override // d0.InterfaceC2823h
    public final void Y() {
        this.f41550y = null;
        AbstractC0882q.i(this);
    }
}
