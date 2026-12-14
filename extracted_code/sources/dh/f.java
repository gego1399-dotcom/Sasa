package dh;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import dl.AbstractC3026C;
import dl.W;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f42628a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3026C f42629b;

    public f(Context context) {
        C4061e c4061e = W.f42970a;
        ExecutorC4060d dispatcher = ExecutorC4060d.f50774b;
        Intrinsics.d(dispatcher, "dispatcher");
        this.f42628a = context;
        this.f42629b = dispatcher;
    }

    public final String a() {
        String str;
        if (Build.VERSION.SDK_INT < 31) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        str = Build.SOC_MANUFACTURER;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String b() {
        String str;
        if (Build.VERSION.SDK_INT < 31) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        str = Build.SOC_MODEL;
        Intrinsics.checkNotNull(str);
        return str;
    }
}
