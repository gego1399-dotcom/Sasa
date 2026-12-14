package eg;

import Sh.p;
import android.content.Intent;
import android.util.Log;

/* renamed from: eg.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3212b implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f44083a;

    public C3212b(g gVar) {
        this.f44083a = gVar;
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        g gVar = this.f44083a;
        if (i10 != 11012) {
            return false;
        }
        try {
            io.flutter.plugin.common.a aVar = gVar.f44091b;
            if (aVar == null) {
                return false;
            }
            if (i11 != -1 || intent == null) {
                aVar.success(null);
                return true;
            }
            gVar.f44091b.success(Mj.a.E(gVar.f44090a).c(intent));
            return true;
        } catch (Exception e10) {
            Log.e("Exception", e10.toString());
            return false;
        }
    }
}
