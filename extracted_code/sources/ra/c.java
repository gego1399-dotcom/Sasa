package ra;

import Gl.w;
import androidx.room.I;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final w f54581c;

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f54582a;

    /* renamed from: b, reason: collision with root package name */
    public final String f54583b;

    static {
        Pattern pattern = w.f5991d;
        f54581c = I.f1("application/cloudevents+json; charset=utf-8");
    }

    public c(String url) {
        Intrinsics.d(url, "url");
        this.f54583b = url;
        this.f54582a = LazyKt.lazy(C4717a.f54579c);
    }
}
