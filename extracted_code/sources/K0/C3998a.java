package k0;

import Cm.l;
import java.util.List;
import kotlin.collections.AbstractC4076f;
import l0.AbstractC4122c;

/* renamed from: k0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3998a extends AbstractC4076f {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC4122c f50303a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50304b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50305c;

    public C3998a(AbstractC4122c abstractC4122c, int i10, int i11) {
        this.f50303a = abstractC4122c;
        this.f50304b = i10;
        l.q(i10, i11, abstractC4122c.f());
        this.f50305c = i11 - i10;
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        return this.f50305c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        l.o(i10, this.f50305c);
        return this.f50303a.get(this.f50304b + i10);
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final List subList(int i10, int i11) {
        l.q(i10, i11, this.f50305c);
        int i12 = this.f50304b;
        return new C3998a(this.f50303a, i10 + i12, i12 + i11);
    }
}
