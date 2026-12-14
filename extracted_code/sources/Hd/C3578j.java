package hd;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: hd.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C3578j extends C3573e implements SortedSet {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f46293c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3578j(h0 h0Var, SortedMap sortedMap) {
        super(h0Var, sortedMap);
        this.f46293c = h0Var;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return f().comparator();
    }

    public SortedMap f() {
        return (SortedMap) this.f46281a;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return f().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C3578j(this.f46293c, f().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return f().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C3578j(this.f46293c, f().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C3578j(this.f46293c, f().tailMap(obj));
    }
}
