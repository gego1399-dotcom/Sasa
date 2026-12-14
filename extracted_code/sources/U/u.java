package U;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build;
import android.view.MenuItem;
import com.shakebugs.shake.internal.C2733e0;
import com.shakebugs.shake.internal.h3;
import com.shakebugs.shake.internal.t4;
import com.shakebugs.shake.internal.y2;
import com.shakebugs.shake.internal.y4;

/* loaded from: classes3.dex */
public final /* synthetic */ class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15966b;

    public /* synthetic */ u(int i10, Object obj) {
        this.f15965a = i10;
        this.f15966b = obj;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        boolean a2;
        boolean a10;
        boolean a11;
        boolean a12;
        boolean a13;
        switch (this.f15965a) {
            case 0:
                PendingIntent actionIntent = ((RemoteAction) this.f15966b).getActionIntent();
                if (Build.VERSION.SDK_INT >= 34) {
                    Qf.b.q(actionIntent);
                    return true;
                }
                actionIntent.send();
                return true;
            case 1:
                a2 = C2733e0.a((C2733e0) this.f15966b, menuItem);
                return a2;
            case 2:
                a10 = h3.a((h3) this.f15966b, menuItem);
                return a10;
            case 3:
                a11 = t4.a((t4) this.f15966b, menuItem);
                return a11;
            case 4:
                a12 = y2.a((y2) this.f15966b, menuItem);
                return a12;
            default:
                a13 = y4.a((y4) this.f15966b, menuItem);
                return a13;
        }
    }
}
