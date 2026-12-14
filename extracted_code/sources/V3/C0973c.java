package V3;

import android.app.Activity;
import android.content.Context;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@X("activity")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"LV3/c;", "LV3/Y;", "LV3/a;", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: V3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0973c extends Y {

    /* renamed from: c, reason: collision with root package name */
    public final Activity f16654c;

    public C0973c(Context context) {
        Object obj;
        Intrinsics.d(context, "context");
        Iterator it = al.m.k2(C0972b.f16644d, context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.f16654c = (Activity) obj;
    }

    @Override // V3.Y
    public final E a() {
        return new C0971a(this);
    }

    @Override // V3.Y
    public final E c(E e10) {
        throw new IllegalStateException(Rh.C.k(((C0971a) e10).f16579f, " does not have an Intent set.", new StringBuilder("Destination ")).toString());
    }

    @Override // V3.Y
    public final boolean f() {
        Activity activity = this.f16654c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
