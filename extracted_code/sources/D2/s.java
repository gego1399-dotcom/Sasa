package D2;

import C2.y;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public long f3231b = -9223372036854775807L;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3230a = new ArrayList();

    public final void a(long j10, y yVar) {
        P4.y.k(j10 != -9223372036854775807L);
        ArrayList arrayList = this.f3230a;
        P4.y.x(arrayList.isEmpty());
        this.f3231b = j10;
        arrayList.add(yVar);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f3231b, ((s) obj).f3231b);
    }
}
