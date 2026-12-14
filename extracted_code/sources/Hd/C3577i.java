package hd;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: hd.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C3577i extends C3572d implements SortedMap {

    /* renamed from: e, reason: collision with root package name */
    public SortedSet f46291e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f46292f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3577i(h0 h0Var, SortedMap sortedMap) {
        super(h0Var, sortedMap);
        this.f46292f = h0Var;
    }

    public SortedSet b() {
        return new C3578j(this.f46292f, d());
    }

    @Override // hd.C3572d, java.util.AbstractMap, java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f46291e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet b7 = b();
        this.f46291e = b7;
        return b7;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.f46277c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C3577i(this.f46292f, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C3577i(this.f46292f, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C3577i(this.f46292f, d().tailMap(obj));
    }
}
