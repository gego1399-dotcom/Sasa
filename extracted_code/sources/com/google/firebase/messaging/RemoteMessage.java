package com.google.firebase.messaging;

import V3.C0984n;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import y.C5263f;

/* loaded from: classes3.dex */
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new C0984n(28);

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f33088a;

    /* renamed from: b, reason: collision with root package name */
    public C5263f f33089b;

    public RemoteMessage(Bundle bundle) {
        this.f33088a = bundle;
    }

    public final String R() {
        return this.f33088a.getString("google.to");
    }

    public final void c0(Intent intent) {
        intent.putExtras(this.f33088a);
    }

    public final Map f() {
        if (this.f33089b == null) {
            C5263f c5263f = new C5263f(0);
            Bundle bundle = this.f33088a;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals(RemoteMessageConst.FROM) && !str.equals(RemoteMessageConst.MSGTYPE) && !str.equals("collapse_key")) {
                        c5263f.put(str, str2);
                    }
                }
            }
            this.f33089b = c5263f;
        }
        return this.f33089b;
    }

    public Intent toIntent() {
        Intent intent = new Intent();
        intent.putExtras(this.f33088a);
        return intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.F0(parcel, 2, this.f33088a, false);
        za.f.W0(V0, parcel);
    }
}
