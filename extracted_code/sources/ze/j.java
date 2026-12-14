package ze;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final long f59177b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f59178c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d, reason: collision with root package name */
    public static j f59179d;

    /* renamed from: a, reason: collision with root package name */
    public final W4.f f59180a;

    public j(W4.f fVar) {
        this.f59180a = fVar;
    }

    public final boolean a(Ae.b bVar) {
        if (TextUtils.isEmpty(bVar.f794c)) {
            return true;
        }
        long j10 = bVar.f797f + bVar.f796e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f59180a.getClass();
        return j10 < timeUnit.toSeconds(System.currentTimeMillis()) + f59177b;
    }
}
