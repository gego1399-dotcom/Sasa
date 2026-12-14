package d5;

import android.net.Uri;
import com.adjust.sdk.Constants;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class j implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f41829a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f41830b;

    public j(Lazy lazy, Lazy lazy2) {
        this.f41829a = lazy;
        this.f41830b = lazy2;
    }

    @Override // d5.g
    public final h a(Object obj, j5.n nVar) {
        Uri uri = (Uri) obj;
        if (Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), Constants.SCHEME)) {
            return new m(uri.toString(), nVar, this.f41829a, this.f41830b);
        }
        return null;
    }
}
