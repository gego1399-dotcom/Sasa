package mk;

import He.C0436q;
import Km.f;
import Pk.j;
import Pk.l;
import al.k;
import al.m;
import al.s;
import al.x;
import bk.InterfaceC1530b;
import bk.InterfaceC1536h;
import com.shakebugs.shake.internal.D;
import gk.C3411f;
import java.util.Iterator;
import kk.AbstractC4055d;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4669b;
import zk.C5432c;
import zk.C5435f;

/* renamed from: mk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4329c implements InterfaceC1536h {

    /* renamed from: a, reason: collision with root package name */
    public final f f52104a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4669b f52105b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f52106c;

    /* renamed from: d, reason: collision with root package name */
    public final j f52107d;

    public C4329c(f c2, InterfaceC4669b annotationOwner, boolean z5) {
        Intrinsics.d(c2, "c");
        Intrinsics.d(annotationOwner, "annotationOwner");
        this.f52104a = c2;
        this.f52105b = annotationOwner;
        this.f52106c = z5;
        this.f52107d = ((l) ((C4327a) c2.f9360b).f52081a).d(new D(27, this));
    }

    @Override // bk.InterfaceC1536h
    public final InterfaceC1530b E0(C5432c fqName) {
        InterfaceC1530b interfaceC1530b;
        Intrinsics.d(fqName, "fqName");
        InterfaceC4669b interfaceC4669b = this.f52105b;
        C3411f a2 = interfaceC4669b.a(fqName);
        if (a2 != null && (interfaceC1530b = (InterfaceC1530b) this.f52107d.invoke(a2)) != null) {
            return interfaceC1530b;
        }
        C5435f c5435f = AbstractC4055d.f50731a;
        return AbstractC4055d.a(fqName, interfaceC4669b, this.f52104a);
    }

    @Override // bk.InterfaceC1536h
    public final boolean isEmpty() {
        return this.f52105b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC4669b interfaceC4669b = this.f52105b;
        x n22 = m.n2(CollectionsKt.A(interfaceC4669b.getAnnotations()), this.f52107d);
        C5435f c5435f = AbstractC4055d.f50731a;
        return new al.e(m.f2(m.i2(ArraysKt.p(new k[]{n22, new s(0, AbstractC4055d.a(Xj.m.m, interfaceC4669b, this.f52104a))})), new C0436q(8)));
    }

    @Override // bk.InterfaceC1536h
    public final boolean y0(C5432c c5432c) {
        return Cm.l.C(this, c5432c);
    }
}
