package ml;

import Aj.k;
import Ol.d;
import dl.H0;
import ie.i;
import java.util.Map;

/* renamed from: ml.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4332a extends Aj.a implements H0 {

    /* renamed from: b, reason: collision with root package name */
    public static final i f52110b = new i(28);

    /* renamed from: a, reason: collision with root package name */
    public final Map f52111a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4332a() {
        super(f52110b);
        if (d.y() == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        Map c2 = d.y().c();
        this.f52111a = c2;
    }

    public static void o(Map map) {
        if (map == null) {
            if (d.y() == null) {
                throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
            }
            d.y().clear();
        } else {
            if (d.y() == null) {
                throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
            }
            d.y().k(map);
        }
    }

    @Override // dl.H0
    public final void m(Object obj) {
        o((Map) obj);
    }

    @Override // dl.H0
    public final Object v(k kVar) {
        if (d.y() == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        Map c2 = d.y().c();
        o(this.f52111a);
        return c2;
    }
}
