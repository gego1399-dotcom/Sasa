package dc;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Random;

/* renamed from: dc.K, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2892K {

    /* renamed from: a, reason: collision with root package name */
    public final Context f41948a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f41949b;

    /* renamed from: c, reason: collision with root package name */
    public final String f41950c;

    public C2892K(Context context, String str) {
        Random random = new Random();
        this.f41948a = (Context) Preconditions.checkNotNull(context);
        this.f41950c = (String) Preconditions.checkNotNull(str);
        this.f41949b = random;
    }

    public final long a(long j10, long j11) {
        long max = Math.max(0L, b().getLong("FORBIDDEN_COUNT", 0L));
        return (long) (this.f41949b.nextFloat() * (j10 + ((long) ((max / ((max + Math.max(0L, r0.getLong("SUCCESSFUL_COUNT", 0L))) + 1)) * (j11 - j10)))));
    }

    public final SharedPreferences b() {
        String valueOf = String.valueOf(this.f41950c);
        return this.f41948a.getSharedPreferences(valueOf.length() != 0 ? "v5_gtmContainerRefreshPolicy_".concat(valueOf) : new String("v5_gtmContainerRefreshPolicy_"), 0);
    }
}
