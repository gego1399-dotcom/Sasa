package W4;

import androidx.room.H;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final H f17568a;

    /* renamed from: b, reason: collision with root package name */
    public final b f17569b = new b(2);

    public h(H h6) {
        this.f17568a = h6;
    }

    public g a(i iVar) {
        String workSpecId = iVar.f17570a;
        int i10 = iVar.f17571b;
        Intrinsics.d(workSpecId, "workSpecId");
        return (g) A2.k.O(this.f17568a, true, false, new C5.d(workSpecId, i10, 2));
    }
}
