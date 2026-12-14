package Wk;

import java.util.Iterator;

/* renamed from: Wk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1043d implements Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC1040a f18049a;

    public final boolean isEmpty() {
        return this.f18049a.f() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f18049a.iterator();
    }
}
