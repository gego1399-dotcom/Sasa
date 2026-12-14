package n0;

import java.util.Iterator;
import k0.InterfaceC3999b;
import kotlin.collections.k;
import m0.C4181b;
import o0.C4463b;

/* renamed from: n0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4334b extends k implements InterfaceC3999b {

    /* renamed from: d, reason: collision with root package name */
    public static final C4334b f52127d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f52128a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f52129b;

    /* renamed from: c, reason: collision with root package name */
    public final C4181b f52130c;

    static {
        C4463b c4463b = C4463b.f53318a;
        f52127d = new C4334b(c4463b, c4463b, C4181b.f51569c);
    }

    public C4334b(Object obj, Object obj2, C4181b c4181b) {
        this.f52128a = obj;
        this.f52129b = obj2;
        this.f52130c = c4181b;
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f52130c.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        C4181b c4181b = this.f52130c;
        c4181b.getClass();
        return c4181b.f51571b;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C4335c(this.f52128a, this.f52130c);
    }
}
