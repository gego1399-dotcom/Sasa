package Ib;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f7770a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7771b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseGmsClient f7772c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7773d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f7774e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseGmsClient f7775f;

    public m(BaseGmsClient baseGmsClient, int i10, Bundle bundle) {
        this.f7775f = baseGmsClient;
        Boolean bool = Boolean.TRUE;
        this.f7772c = baseGmsClient;
        this.f7770a = bool;
        this.f7771b = false;
        this.f7773d = i10;
        this.f7774e = bundle;
    }

    public abstract boolean a();

    public abstract void b(ConnectionResult connectionResult);
}
