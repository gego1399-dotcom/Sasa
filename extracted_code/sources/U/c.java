package U;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.view.textclassifier.TextClassification;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15907a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15908b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15909c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f15907a = i10;
        this.f15908b = obj;
        this.f15909c = obj2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        switch (this.f15907a) {
            case 0:
                ((S.d) this.f15908b).f14622d.invoke(((d) this.f15909c).f15910a);
                break;
            default:
                Context context = (Context) this.f15908b;
                TextClassification textClassification = (TextClassification) this.f15909c;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                if (Build.VERSION.SDK_INT < 34) {
                    activity.send();
                    break;
                } else {
                    Qf.b.q(activity);
                    break;
                }
        }
        return true;
    }
}
