package Qj;

import Rd.A0;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a implements Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final char f12950a;

    /* renamed from: b, reason: collision with root package name */
    public final char f12951b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12952c = 1;

    public a(char c2, char c4) {
        this.f12950a = c2;
        this.f12951b = (char) A0.x(c2, c4, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f12950a, this.f12951b, this.f12952c);
    }
}
