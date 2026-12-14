package oj;

import Qd.i;
import com.google.android.recaptcha.internal.I7;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.io.UnsupportedEncodingException;
import java.util.logging.Logger;
import nj.n;

/* renamed from: oj.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4531b extends n {

    /* renamed from: p, reason: collision with root package name */
    public static final Logger f53565p = Logger.getLogger(AbstractC4531b.class.getName());

    /* renamed from: o, reason: collision with root package name */
    public boolean f53566o;

    @Override // nj.n
    public final void g() {
        nj.g gVar = new nj.g(1, this);
        int i10 = this.f53189k;
        Logger logger = f53565p;
        if (i10 == 2) {
            logger.fine("transport open - closing");
            gVar.call(new Object[0]);
        } else {
            logger.fine("transport not open - deferring close");
            d("open", gVar);
        }
    }

    @Override // nj.n
    public final void h() {
        j();
    }

    @Override // nj.n
    public final void i(pj.d[] dVarArr) {
        this.f53180b = false;
        I7 i72 = new I7(this, new g3.n(29, this));
        Dl.e eVar = pj.f.f54029a;
        if (dVarArr.length == 0) {
            i72.c("0:");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = dVarArr.length;
        int i10 = 0;
        while (i10 < length) {
            boolean z5 = i10 == length + (-1);
            pj.d dVar = dVarArr[i10];
            i iVar = new i(sb2, z5);
            Object obj = dVar.f54028b;
            if (obj instanceof byte[]) {
                try {
                    iVar.c("b".concat(new String(pj.c.d((byte[]) obj), "US-ASCII")));
                } catch (UnsupportedEncodingException e10) {
                    throw new AssertionError(e10);
                }
            } else {
                pj.f.b(dVar, iVar);
            }
            i10++;
        }
        i72.c(sb2.toString());
    }

    public final void j() {
        f53565p.fine("polling");
        this.f53566o = true;
        g gVar = (g) this;
        g.f53581q.fine("xhr poll");
        C4535f k10 = gVar.k(null);
        k10.c("data", new C4533d(gVar, 3));
        k10.c(UiComponentContainer.RESULT_ERROR, new C4533d(gVar, 4));
        k10.g();
        a("poll", new Object[0]);
    }
}
