package P4;

import B5.Y;
import O4.EnumC0646m;
import O4.N;
import Rd.A0;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class p extends A0 {

    /* renamed from: j, reason: collision with root package name */
    public static final String f12310j = O4.y.d("WorkContinuationImpl");

    /* renamed from: b, reason: collision with root package name */
    public final w f12311b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12312c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumC0646m f12313d;

    /* renamed from: e, reason: collision with root package name */
    public final List f12314e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f12315f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f12316g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public boolean f12317h;

    /* renamed from: i, reason: collision with root package name */
    public O4.A f12318i;

    public p(w wVar, String str, EnumC0646m enumC0646m, List list, int i10) {
        this.f12311b = wVar;
        this.f12312c = str;
        this.f12313d = enumC0646m;
        this.f12314e = list;
        this.f12315f = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (enumC0646m == EnumC0646m.f11135a && ((N) list.get(i11)).f11091b.u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String uuid = ((N) list.get(i11)).f11090a.toString();
            Intrinsics.c(uuid, "toString(...)");
            this.f12315f.add(uuid);
            this.f12316g.add(uuid);
        }
    }

    public static HashSet a0(p pVar) {
        HashSet hashSet = new HashSet();
        pVar.getClass();
        return hashSet;
    }

    public final O4.A Z() {
        if (this.f12317h) {
            O4.y.c().e(f12310j, "Already enqueued work ids (" + TextUtils.join(", ", this.f12315f) + ")");
        } else {
            w wVar = this.f12311b;
            this.f12318i = y.q0(wVar.f12331b.m, "EnqueueRunnable_" + this.f12313d.name(), ((Y4.b) wVar.f12333d).f18632a, new Y(9, this));
        }
        return this.f12318i;
    }
}
