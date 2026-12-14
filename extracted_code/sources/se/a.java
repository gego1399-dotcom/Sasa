package Se;

import C3.h;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class a extends LinkedHashMap {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f15088a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h hVar, int i10) {
        super(i10, 0.75f, true);
        this.f15088a = hVar;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        return size() > this.f15088a.f2540b;
    }
}
