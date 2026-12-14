package v;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f56537a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f56538b;

    public j(Intent intent, Bundle bundle) {
        this.f56537a = intent;
        this.f56538b = bundle;
    }

    public final void a(Context context, Uri uri) {
        Intent intent = this.f56537a;
        intent.setData(uri);
        context.startActivity(intent, this.f56538b);
    }
}
