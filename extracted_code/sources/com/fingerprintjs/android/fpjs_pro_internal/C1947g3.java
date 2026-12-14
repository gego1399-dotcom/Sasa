package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.V2;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.g3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1947g3 {

    /* renamed from: a, reason: collision with root package name */
    public final cj f28095a;

    public C1947g3(cj cjVar) {
        this.f28095a = cjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final N14263A23323 a(byte[] bArr, C1932d3 c1932d3) {
        N14263A23323 settopp6481;
        Boolean bool;
        Boolean bool2;
        try {
            settopp6481 = new component8(this.f28095a.component9(bArr));
        } catch (Throwable th2) {
            settopp6481 = new setTopP6481(th2);
        }
        if (!(settopp6481 instanceof component8)) {
            if (settopp6481 instanceof setTopP6481) {
                return settopp6481;
            }
            throw new NoWhenBranchMatchedException();
        }
        try {
            JSONObject jSONObject = new JSONObject(new String((byte[]) ((component8) settopp6481).component9, kotlin.text.a.f50919a));
            String j10 = AbstractC1940f1.j(P28427.C1846r2.f27679e.vD14832N6715(), jSONObject);
            V2.Companion companion = V2.INSTANCE;
            V2 u22 = Intrinsics.areEqual(j10 != null ? j10.toLowerCase(Locale.ROOT) : null, P28427.C1837q1.f27670e.vD14832N6715()) ? V2.a.f27821b : new U2(null);
            JSONObject optJSONObject = jSONObject.optJSONObject(P28427.C1774i2.f27607e.vD14832N6715());
            Boolean m = optJSONObject != null ? AbstractC1940f1.m(P28427.E6.f27373e.vD14832N6715(), optJSONObject) : null;
            Long b7 = optJSONObject != null ? AbstractC1940f1.b(P28427.C1714a6.f27547e.vD14832N6715(), optJSONObject) : null;
            Integer d7 = optJSONObject != null ? AbstractC1940f1.d(P28427.C1898x6.f27731e.vD14832N6715(), optJSONObject) : null;
            Integer d8 = optJSONObject != null ? AbstractC1940f1.d(P28427.C1866t6.f27699e.vD14832N6715(), optJSONObject) : null;
            Boolean m6 = optJSONObject != null ? AbstractC1940f1.m(P28427.I0.f27399e.vD14832N6715(), optJSONObject) : null;
            Long b8 = optJSONObject != null ? AbstractC1940f1.b(P28427.H0.f27391e.vD14832N6715(), optJSONObject) : null;
            Integer d10 = optJSONObject != null ? AbstractC1940f1.d(P28427.M0.f27431e.vD14832N6715(), optJSONObject) : null;
            Integer d11 = optJSONObject != null ? AbstractC1940f1.d(P28427.K0.f27415e.vD14832N6715(), optJSONObject) : null;
            Boolean m8 = optJSONObject != null ? AbstractC1940f1.m(P28427.G1.f27384e.vD14832N6715(), optJSONObject) : null;
            Boolean m10 = optJSONObject != null ? AbstractC1940f1.m(P28427.B1.f27344e.vD14832N6715(), optJSONObject) : null;
            Long b10 = optJSONObject != null ? AbstractC1940f1.b(P28427.F1.f27376e.vD14832N6715(), optJSONObject) : null;
            Integer d12 = optJSONObject != null ? AbstractC1940f1.d(P28427.D1.f27360e.vD14832N6715(), optJSONObject) : null;
            Boolean m11 = optJSONObject != null ? AbstractC1940f1.m(P28427.X1.f27520e.vD14832N6715(), optJSONObject) : null;
            if (optJSONObject != null) {
                bool = m11;
                bool2 = AbstractC1940f1.m(P28427.T1.f27488e.vD14832N6715(), optJSONObject);
            } else {
                bool = m11;
                bool2 = null;
            }
            return new component8(new A1(new C1932d3(m != null ? m.booleanValue() : c1932d3.f28025a, b7 != null ? b7.longValue() : c1932d3.f28026b, d7 != null ? d7.intValue() : c1932d3.f28027c, d8 != null ? d8.intValue() : c1932d3.f28028d, m6 != null ? m6.booleanValue() : c1932d3.f28029e, b8 != null ? b8.longValue() : c1932d3.f28030f, d10 != null ? d10.intValue() : c1932d3.f28031g, d11 != null ? d11.intValue() : c1932d3.f28032h, m8 != null ? m8.booleanValue() : c1932d3.f28033i, m10 != null ? m10.booleanValue() : c1932d3.f28034j, b10 != null ? b10.longValue() : c1932d3.f28035k, d12 != null ? d12.intValue() : c1932d3.f28036l, bool != null ? bool.booleanValue() : c1932d3.m, bool2 != null ? bool2.booleanValue() : c1932d3.n), u22));
        } catch (Throwable th3) {
            return new setTopP6481(th3);
        }
    }
}
