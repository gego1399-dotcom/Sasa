package v7;

import A2.k;
import Gl.A;
import Gl.C;
import Gl.D;
import Gl.F;
import Gl.I;
import Gl.L;
import Gl.w;
import Ig.M;
import Ig.r;
import com.checkout.components.card.operations.network.model.CardMetaDataRequest;
import com.checkout.components.card.operations.network.model.CardMetaDataResponse;
import com.checkout.components.card.operations.network.model.ErrorResponse;
import kotlin.jvm.internal.Intrinsics;
import q8.AbstractC4648a;
import x7.C5191a;
import x7.b;
import x7.e;
import x7.f;
import z7.AbstractC5402a;

/* renamed from: v7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5028a {

    /* renamed from: a, reason: collision with root package name */
    public final String f56663a;

    /* renamed from: b, reason: collision with root package name */
    public final String f56664b;

    /* renamed from: c, reason: collision with root package name */
    public final A f56665c;

    /* renamed from: d, reason: collision with root package name */
    public final M f56666d;

    public C5028a(String str, String str2, A a2, M m) {
        this.f56663a = str;
        this.f56664b = str2;
        this.f56665c = a2;
        this.f56666d = m;
    }

    public final f a(CardMetaDataRequest cardMetaDataRequest) {
        f c5191a;
        w wVar = AbstractC5402a.f59063b;
        M m = this.f56666d;
        String json = m.a(CardMetaDataRequest.class).toJson(cardMetaDataRequest);
        Intrinsics.c(json, "toJson(...)");
        F k10 = k.k(json, wVar);
        C c2 = new C(0);
        c2.o(this.f56664b);
        c2.j("POST", k10);
        D b7 = c2.b();
        A a2 = this.f56665c;
        r a10 = m.a(CardMetaDataResponse.class);
        r a11 = m.a(ErrorResponse.class);
        try {
            I e10 = a2.b(b7).e();
            try {
                int i10 = e10.f5855d;
                if (e10.b()) {
                    try {
                        L l10 = e10.f5858g;
                        if (l10 == null) {
                            throw new IllegalStateException(("Response body is null with httpStatus=" + i10).toString());
                        }
                        Object fromJson = a10.fromJson(l10.c());
                        if (fromJson == null) {
                            throw new IllegalStateException(("JSON deserialization returned null for CardMetaDataResponse with httpStatus=" + i10).toString());
                        }
                        Intrinsics.checkNotNull(fromJson);
                        c5191a = new e(fromJson, e10.f5857f);
                    } catch (Exception e11) {
                        c5191a = new C5191a(e11);
                    }
                } else {
                    c5191a = AbstractC4648a.b(e10, a11);
                }
                e10.close();
                return c5191a;
            } finally {
            }
        } catch (Throwable th2) {
            return new b(th2);
        }
    }
}
