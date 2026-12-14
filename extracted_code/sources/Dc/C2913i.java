package dc;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: dc.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2913i extends AbstractC2903d {

    /* renamed from: c, reason: collision with root package name */
    public final ServiceConnectionC2915j f42125c;

    /* renamed from: d, reason: collision with root package name */
    public C2940w f42126d;

    /* renamed from: e, reason: collision with root package name */
    public final C2923n f42127e;

    /* renamed from: f, reason: collision with root package name */
    public final F.S0 f42128f;

    public C2913i(C2907f c2907f) {
        super(c2907f);
        this.f42128f = new F.S0((Clock) c2907f.f42078c);
        this.f42125c = new ServiceConnectionC2915j(this);
        this.f42127e = new C2923n(this, c2907f, 2);
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
    }

    public final void e3() {
        wb.i.b();
        d3();
        try {
            ConnectionTracker.getInstance().unbindService((Context) ((C2907f) this.f1059a).f42076a, this.f42125c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        if (this.f42126d != null) {
            this.f42126d = null;
            C2899b U22 = U2();
            U22.d3();
            wb.i.b();
            C2921m c2921m = (C2921m) U22.f42053d;
            wb.i.b();
            c2921m.d3();
            c2921m.Y2("Service disconnected");
        }
    }

    public final boolean f3(C2938v c2938v) {
        Preconditions.checkNotNull(c2938v);
        wb.i.b();
        d3();
        C2940w c2940w = this.f42126d;
        if (c2940w == null) {
            return false;
        }
        String str = c2938v.f42279f ? (String) AbstractC2932s.f42244k.f17009a : (String) AbstractC2932s.f42243j.f17009a;
        List list = Collections.EMPTY_LIST;
        try {
            Map map = c2938v.f42274a;
            long j10 = c2938v.f42277d;
            Parcel E02 = c2940w.E0();
            E02.writeMap(map);
            E02.writeLong(j10);
            E02.writeString(str);
            E02.writeTypedList(list);
            c2940w.J0(1, E02);
            g3();
            return true;
        } catch (RemoteException unused) {
            Y2("Failed to send hits to AnalyticsService");
            return false;
        }
    }

    public final void g3() {
        this.f42128f.Q();
        this.f42127e.b(((Long) AbstractC2932s.f42256z.f17009a).longValue());
    }

    public final boolean isConnected() {
        wb.i.b();
        d3();
        return this.f42126d != null;
    }
}
