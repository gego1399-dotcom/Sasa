package I6;

import android.net.Uri;
import com.adjust.sdk.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public final class D implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f7515b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", Constants.SCHEME)));

    /* renamed from: a, reason: collision with root package name */
    public final q f7516a;

    public D(q qVar) {
        this.f7516a = qVar;
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, C6.i iVar) {
        return this.f7516a.a(new g(((Uri) obj).toString()), i10, i11, iVar);
    }

    @Override // I6.q
    public final boolean b(Object obj) {
        return f7515b.contains(((Uri) obj).getScheme());
    }
}
