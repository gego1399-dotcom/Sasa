package nc;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.firebase.messaging.ServiceStarter;
import io.sentry.protocol.User;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Y0 extends AbstractC4354B {

    /* renamed from: d, reason: collision with root package name */
    public volatile V0 f52526d;

    /* renamed from: e, reason: collision with root package name */
    public volatile V0 f52527e;

    /* renamed from: f, reason: collision with root package name */
    public V0 f52528f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f52529g;

    /* renamed from: h, reason: collision with root package name */
    public zzdd f52530h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f52531i;

    /* renamed from: j, reason: collision with root package name */
    public volatile V0 f52532j;

    /* renamed from: k, reason: collision with root package name */
    public V0 f52533k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f52534l;
    public final Object m;

    public Y0(C4390i0 c4390i0) {
        super(c4390i0);
        this.m = new Object();
        this.f52529g = new ConcurrentHashMap();
    }

    @Override // nc.AbstractC4354B
    public final boolean E() {
        return false;
    }

    public final V0 F(boolean z5) {
        C();
        B();
        if (!z5) {
            return this.f52528f;
        }
        V0 v02 = this.f52528f;
        return v02 != null ? v02 : this.f52533k;
    }

    public final String G(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] split = str.split("\\.");
        int length = split.length;
        String str2 = length > 0 ? split[length - 1] : "";
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        int length2 = str2.length();
        c4390i0.f52671e.getClass();
        if (length2 <= 500) {
            return str2;
        }
        c4390i0.f52671e.getClass();
        return str2.substring(0, ServiceStarter.ERROR_UNKNOWN);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(nc.V0 r20, nc.V0 r21, long r22, boolean r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.Y0.H(nc.V0, nc.V0, long, boolean, android.os.Bundle):void");
    }

    public final void I(zzdd zzddVar, Bundle bundle) {
        Bundle bundle2;
        if (!((C4390i0) this.f50144b).f52671e.Q() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f52529g.put(Integer.valueOf(zzddVar.f30540a), new V0(bundle2.getString("name"), bundle2.getLong(User.JsonKeys.ID), bundle2.getString("referrer_name")));
    }

    public final void J(String str, V0 v02, boolean z5) {
        V0 v03;
        V0 v04 = this.f52526d == null ? this.f52527e : this.f52526d;
        if (v02.f52463b == null) {
            String G5 = str != null ? G(str) : null;
            v03 = new V0(v02.f52464c, v02.f52467f, v02.f52468g, v02.f52462a, G5, v02.f52466e);
        } else {
            v03 = v02;
        }
        this.f52527e = this.f52526d;
        this.f52526d = v03;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        long elapsedRealtime = c4390i0.f52678l.elapsedRealtime();
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new W0(this, v03, v04, elapsedRealtime, z5));
    }

    public final void K(V0 v02, boolean z5, long j10) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        r rVar = c4390i0.f52679o;
        C4390i0.j(rVar);
        rVar.E(c4390i0.f52678l.elapsedRealtime());
        boolean z6 = v02 != null && v02.f52465d;
        q1 q1Var = c4390i0.f52675i;
        C4390i0.l(q1Var);
        if (!q1Var.f52794g.a(j10, z6, z5) || v02 == null) {
            return;
        }
        v02.f52465d = false;
    }

    public final V0 L(zzdd zzddVar) {
        Preconditions.checkNotNull(zzddVar);
        Integer valueOf = Integer.valueOf(zzddVar.f30540a);
        ConcurrentHashMap concurrentHashMap = this.f52529g;
        V0 v02 = (V0) concurrentHashMap.get(valueOf);
        if (v02 == null) {
            String G5 = G(zzddVar.f30541b);
            K1 k12 = ((C4390i0) this.f50144b).f52676j;
            C4390i0.k(k12);
            V0 v03 = new V0(null, k12.y0(), G5);
            concurrentHashMap.put(valueOf, v03);
            v02 = v03;
        }
        return this.f52532j != null ? this.f52532j : v02;
    }
}
