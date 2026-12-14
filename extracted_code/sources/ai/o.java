package ai;

import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lai/o;", "", "firebase_database_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class o extends Throwable {

    /* renamed from: a, reason: collision with root package name */
    public final String f19977a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19978b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f19979c;

    public o(String str, String str2, Serializable serializable) {
        this.f19977a = str;
        this.f19978b = str2;
        this.f19979c = serializable;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f19978b;
    }
}
