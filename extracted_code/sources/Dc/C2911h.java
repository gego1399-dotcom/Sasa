package dc;

import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* renamed from: dc.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2911h {

    /* renamed from: a, reason: collision with root package name */
    public final String f42113a;

    /* renamed from: b, reason: collision with root package name */
    public final String f42114b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f42115c;

    /* renamed from: d, reason: collision with root package name */
    public long f42116d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f42117e;

    public C2911h(String str, String str2, boolean z5, HashMap hashMap) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        this.f42113a = str;
        this.f42114b = str2;
        this.f42115c = z5;
        this.f42116d = 0L;
        this.f42117e = new HashMap(hashMap);
    }
}
