package pc;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;

/* loaded from: classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final b f53955a;

    /* renamed from: b, reason: collision with root package name */
    public static final Api f53956b;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        Api.ClientKey clientKey2 = new Api.ClientKey();
        b bVar = new b();
        f53955a = bVar;
        c cVar = new c();
        new Scope(1, "profile");
        new Scope(1, "email");
        f53956b = new Api("SignIn.API", bVar, clientKey);
        new Api("SignIn.INTERNAL_API", cVar, clientKey2);
    }
}
