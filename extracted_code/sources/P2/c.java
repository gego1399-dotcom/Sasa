package P2;

import androidx.room.I;
import java.util.ArrayList;
import z2.C5387m;
import z2.E;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f12037c = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: a, reason: collision with root package name */
    public io.sentry.util.g f12038a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12039b;

    public static void a(int i10, ArrayList arrayList) {
        if (I.i1(i10, 0, 7, f12037c) == -1 || arrayList.contains(Integer.valueOf(i10))) {
            return;
        }
        arrayList.add(Integer.valueOf(i10));
    }

    public final androidx.media3.common.b b(androidx.media3.common.b bVar) {
        if (!this.f12039b || !this.f12038a.j(bVar)) {
            return bVar;
        }
        C5387m a2 = bVar.a();
        String str = bVar.f21807k;
        a2.m = E.p("application/x-media3-cues");
        a2.f58911K = this.f12038a.e(bVar);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bVar.n);
        sb2.append(str != null ? " ".concat(str) : "");
        a2.f58924j = sb2.toString();
        a2.f58930r = Long.MAX_VALUE;
        return new androidx.media3.common.b(a2);
    }
}
