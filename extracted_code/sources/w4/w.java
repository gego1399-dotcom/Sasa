package W4;

import androidx.room.H;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final H f17619a;

    /* renamed from: b, reason: collision with root package name */
    public final b f17620b = new b(6);

    public w(H h6) {
        this.f17619a = h6;
    }

    public void a(String id2, Set tags) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(tags, "tags");
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            A2.k.O(this.f17619a, false, true, new C5.q(9, this, new v((String) it.next(), id2)));
        }
    }
}
