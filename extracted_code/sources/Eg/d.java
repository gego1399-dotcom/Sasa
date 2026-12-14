package eg;

import com.google.android.gms.tasks.OnFailureListener;

/* loaded from: classes4.dex */
public final class d implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f44087a;

    public d(io.flutter.plugin.common.a aVar) {
        this.f44087a = aVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.f44087a.error("ERROR_START_SMS_RETRIEVER", "Can't start sms retriever", exc);
    }
}
