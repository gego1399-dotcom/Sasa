package W4;

import androidx.room.H;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final H f17545a;

    /* renamed from: b, reason: collision with root package name */
    public final b f17546b = new b(0);

    public c(H h6) {
        this.f17545a = h6;
    }

    public final List a(String id2) {
        Intrinsics.d(id2, "id");
        return (List) A2.k.O(this.f17545a, true, false, new C5.g(id2, 11));
    }
}
