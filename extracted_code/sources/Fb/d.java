package Fb;

import Rh.C;
import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import y.AbstractC5266i;
import y.C5259b;
import y.C5263f;

/* loaded from: classes3.dex */
public class d extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final C5263f f5105a;

    public d(C5263f c5263f) {
        this.f5105a = c5263f;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        ArrayList arrayList = new ArrayList();
        C5263f c5263f = this.f5105a;
        Iterator it = ((C5259b) c5263f.keySet()).iterator();
        boolean z5 = true;
        while (true) {
            AbstractC5266i abstractC5266i = (AbstractC5266i) it;
            if (!abstractC5266i.hasNext()) {
                break;
            }
            ApiKey apiKey = (ApiKey) abstractC5266i.next();
            ConnectionResult connectionResult = (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) c5263f.get(apiKey));
            z5 &= !connectionResult.f();
            String str = apiKey.f28761b.f28703c;
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb2 = new StringBuilder(C.f(2, str) + valueOf.length());
            sb2.append(str);
            sb2.append(": ");
            sb2.append(valueOf);
            arrayList.add(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder();
        if (z5) {
            sb3.append("None of the queried APIs are available. ");
        } else {
            sb3.append("Some of the queried APIs are unavailable. ");
        }
        sb3.append(TextUtils.join("; ", arrayList));
        return sb3.toString();
    }
}
