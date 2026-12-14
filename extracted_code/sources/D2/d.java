package D2;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class d extends f {

    /* renamed from: b, reason: collision with root package name */
    public final long f3164b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3165c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f3166d;

    public d(int i10, long j10) {
        super(i10);
        this.f3164b = j10;
        this.f3165c = new ArrayList();
        this.f3166d = new ArrayList();
    }

    public final d b(int i10) {
        ArrayList arrayList = this.f3166d;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            d dVar = (d) arrayList.get(i11);
            if (dVar.f3168a == i10) {
                return dVar;
            }
        }
        return null;
    }

    public final e c(int i10) {
        ArrayList arrayList = this.f3165c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            e eVar = (e) arrayList.get(i11);
            if (eVar.f3168a == i10) {
                return eVar;
            }
        }
        return null;
    }

    @Override // D2.f
    public final String toString() {
        return f.a(this.f3168a) + " leaves: " + Arrays.toString(this.f3165c.toArray()) + " containers: " + Arrays.toString(this.f3166d.toArray());
    }
}
