package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class T0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f42009a;

    /* renamed from: b, reason: collision with root package name */
    public final String f42010b;

    /* renamed from: c, reason: collision with root package name */
    public final String f42011c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f42012d;

    /* renamed from: e, reason: collision with root package name */
    public final String f42013e;

    /* renamed from: f, reason: collision with root package name */
    public final String f42014f;

    public T0(String str, String str2, String str3, String str4, boolean z5) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull("");
        this.f42009a = str;
        this.f42010b = str2;
        this.f42011c = str3;
        this.f42012d = z5;
        this.f42013e = str4;
        this.f42014f = "";
    }

    public final String a() {
        String str = this.f42009a;
        String str2 = this.f42011c;
        return str2 != null ? AbstractC1704b.g(str2, Rh.C.f(Rh.C.f(1, str2), str), "_", str) : str;
    }
}
