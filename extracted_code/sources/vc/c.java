package Vc;

import P6.g;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.config.GservicesValue;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static c f17008b;

    /* renamed from: a, reason: collision with root package name */
    public Object f17009a;

    public c(GservicesValue gservicesValue, Object obj) {
        Preconditions.checkNotNull(gservicesValue);
        this.f17009a = obj;
    }

    public static c a(int i10, int i11, String str) {
        return new c(GservicesValue.value(str, Integer.valueOf(i11)), Integer.valueOf(i10));
    }

    public static c b(String str, long j10, long j11) {
        return new c(GservicesValue.value(str, Long.valueOf(j11)), Long.valueOf(j10));
    }

    public static c c(String str, String str2, String str3) {
        return new c(GservicesValue.value(str, str3), str2);
    }

    public c(Object obj) {
        this.f17009a = obj;
    }

    public c() {
        this.f17009a = new Object();
        new Handler(Looper.getMainLooper(), new g(1, this));
    }
}
