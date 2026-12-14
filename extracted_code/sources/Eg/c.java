package eg;

import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.z;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class c implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f44084a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f44085b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f44086c;

    public c(g gVar, String str, io.flutter.plugin.common.a aVar) {
        this.f44086c = gVar;
        this.f44084a = str;
        this.f44085b = aVar;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        g gVar = this.f44086c;
        gVar.a();
        z zVar = new z(new WeakReference(gVar), this.f44084a);
        gVar.f44093d = zVar;
        if (Build.VERSION.SDK_INT >= 33) {
            gVar.f44090a.registerReceiver(zVar, new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"), 2);
        } else {
            gVar.f44090a.registerReceiver(zVar, new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"));
        }
        this.f44085b.success(null);
    }
}
