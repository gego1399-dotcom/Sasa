package androidx.compose.runtime;

import Aj.k;
import K2.D;
import com.google.android.gms.internal.identity.C2111q;
import h0.AbstractC3473a0;
import h0.AbstractC3510v;
import h0.C3497m0;
import h0.C3507s;
import h0.C3513y;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.InterfaceC3509u;
import h0.W;
import h0.Z;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import p0.f;
import y.C5253K;

/* loaded from: classes3.dex */
public final class a extends AbstractC3510v {

    /* renamed from: a, reason: collision with root package name */
    public final long f20859a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f20860b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f20861c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f20862d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f20863e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3475b0 f20864f = new ParcelableSnapshotMutableState(f.f53791d, W.f45774d);

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3507s f20865g;

    public a(C3507s c3507s, long j10, boolean z5, boolean z6, C2111q c2111q) {
        this.f20865g = c3507s;
        this.f20859a = j10;
        this.f20860b = z5;
        this.f20861c = z6;
    }

    @Override // h0.AbstractC3510v
    public final void a(C3513y c3513y, Function2 function2) {
        this.f20865g.f45929b.a(c3513y, function2);
    }

    @Override // h0.AbstractC3510v
    public final C5253K b(C3513y c3513y, D d7, Function2 function2) {
        return this.f20865g.f45929b.b(c3513y, d7, function2);
    }

    @Override // h0.AbstractC3510v
    public final void c() {
        C3507s c3507s = this.f20865g;
        c3507s.f45907A--;
    }

    @Override // h0.AbstractC3510v
    public final boolean d() {
        return this.f20865g.f45929b.d();
    }

    @Override // h0.AbstractC3510v
    public final boolean e() {
        return this.f20860b;
    }

    @Override // h0.AbstractC3510v
    public final boolean f() {
        return this.f20861c;
    }

    @Override // h0.AbstractC3510v
    public final long g() {
        return this.f20859a;
    }

    @Override // h0.AbstractC3510v
    public final InterfaceC3509u h() {
        return this.f20865g.f45935h;
    }

    @Override // h0.AbstractC3510v
    public final InterfaceC3489i0 i() {
        return (InterfaceC3489i0) ((H0) this.f20864f).getValue();
    }

    @Override // h0.AbstractC3510v
    public final k j() {
        return this.f20865g.f45929b.j();
    }

    @Override // h0.AbstractC3510v
    public final void k(C3513y c3513y) {
        C3507s c3507s = this.f20865g;
        c3507s.f45929b.k(c3507s.f45935h);
        c3507s.f45929b.k(c3513y);
    }

    @Override // h0.AbstractC3510v
    public final Z l(AbstractC3473a0 abstractC3473a0) {
        return this.f20865g.f45929b.l(abstractC3473a0);
    }

    @Override // h0.AbstractC3510v
    public final C5253K m(C3513y c3513y, D d7, C5253K c5253k) {
        return this.f20865g.f45929b.m(c3513y, d7, c5253k);
    }

    @Override // h0.AbstractC3510v
    public final void n(Set set) {
        HashSet hashSet = this.f20862d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f20862d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // h0.AbstractC3510v
    public final void o(C3507s c3507s) {
        this.f20863e.add(c3507s);
    }

    @Override // h0.AbstractC3510v
    public final void p(C3497m0 c3497m0) {
        this.f20865g.f45929b.p(c3497m0);
    }

    @Override // h0.AbstractC3510v
    public final void q(C3513y c3513y) {
        this.f20865g.f45929b.q(c3513y);
    }

    @Override // h0.AbstractC3510v
    public final void r() {
        this.f20865g.f45907A++;
    }

    @Override // h0.AbstractC3510v
    public final void s(InterfaceC3500o interfaceC3500o) {
        HashSet hashSet = this.f20862d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                Intrinsics.b(interfaceC3500o, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(((C3507s) interfaceC3500o).f45930c);
            }
        }
        A.a(this.f20863e).remove(interfaceC3500o);
    }

    @Override // h0.AbstractC3510v
    public final void t(C3513y c3513y) {
        this.f20865g.f45929b.t(c3513y);
    }

    public final void u() {
        LinkedHashSet<C3507s> linkedHashSet = this.f20863e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f20862d;
        if (hashSet != null) {
            for (C3507s c3507s : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(c3507s.f45930c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
