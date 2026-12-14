package x5;

import Sh.p;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class e implements p {

    /* renamed from: b, reason: collision with root package name */
    public static e f57413b;

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f57414a = new CopyOnWriteArrayList();

    public static g a(Context context, boolean z5, i iVar) {
        if (z5) {
            return new h(context, iVar);
        }
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0) {
                return new C5188d(context, iVar);
            }
        } catch (NoClassDefFoundError unused) {
        }
        return new h(context, iVar);
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        Iterator it = this.f57414a.iterator();
        while (it.hasNext()) {
            if (((g) it.next()).e(i10, i11)) {
                return true;
            }
        }
        return false;
    }
}
