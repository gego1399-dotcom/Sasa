package E1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class f0 implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3692a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Context f3693b;

    public f0(Context context) {
        this.f3693b = context;
    }

    public final void f(ComponentName componentName) {
        Context context = this.f3693b;
        ArrayList arrayList = this.f3692a;
        int size = arrayList.size();
        try {
            for (Intent b7 = AbstractC0265e.b(context, componentName); b7 != null; b7 = AbstractC0265e.b(context, b7.getComponent())) {
                arrayList.add(size, b7);
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f3692a.iterator();
    }

    public final void n() {
        ArrayList arrayList = this.f3692a;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.f3693b.startActivities(intentArr, null);
    }
}
