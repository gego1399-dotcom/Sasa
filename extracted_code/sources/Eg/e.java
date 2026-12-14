package eg;

import com.google.android.gms.tasks.OnFailureListener;
import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes4.dex */
public final class e implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f44088a;

    public e(g gVar) {
        this.f44088a = gVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        exc.printStackTrace();
        this.f44088a.f44091b.error(Param.ERROR, exc.getMessage(), exc);
    }
}
