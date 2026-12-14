package Q;

import Kj.p;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import d1.L;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements p {
    @Override // Kj.p
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean booleanValue = ((Boolean) obj3).booleanValue();
        long j10 = ((L) obj5).f41647a;
        String obj6 = ((CharSequence) obj4).subSequence(L.f(j10), L.e(j10)).toString();
        Intent putExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", booleanValue);
        ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
        Intent className = putExtra.setClassName(activityInfo.packageName, activityInfo.name);
        className.putExtra("android.intent.extra.PROCESS_TEXT", obj6);
        ((Context) obj).startActivity(className);
        return Unit.INSTANCE;
    }
}
