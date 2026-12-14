package i4;

import h5.C3550e;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import nl.AbstractC4453d;
import nl.C4452c;
import nl.InterfaceC4450a;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* renamed from: i4.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3689h implements InterfaceC4643a, InterfaceC4450a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4643a f46883a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4450a f46884b;

    /* renamed from: c, reason: collision with root package name */
    public Aj.k f46885c;

    /* renamed from: d, reason: collision with root package name */
    public Throwable f46886d;

    /* renamed from: e, reason: collision with root package name */
    public final C3550e f46887e;

    public C3689h(InterfaceC4643a delegate) {
        C4452c a2 = AbstractC4453d.a();
        Intrinsics.d(delegate, "delegate");
        this.f46883a = delegate;
        this.f46884b = a2;
        this.f46887e = new C3550e(this);
    }

    @Override // q4.InterfaceC4643a
    public final boolean G() {
        return this.f46883a.G();
    }

    @Override // nl.InterfaceC4450a
    public final Object a(Continuation continuation) {
        return this.f46884b.a(continuation);
    }

    @Override // nl.InterfaceC4450a
    public final boolean b() {
        return this.f46884b.b();
    }

    @Override // nl.InterfaceC4450a
    public final void c(Object obj) {
        this.f46884b.c(null);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        C3550e c3550e = this.f46887e;
        if (c3550e != null) {
            c3550e.h(-1);
        }
        this.f46883a.close();
    }

    public final void d(StringBuilder sb2) {
        List lines;
        int i10;
        C3550e c3550e = this.f46887e;
        if (this.f46885c == null && this.f46886d == null) {
            sb2.append("\t\tStatus: Free connection");
            sb2.append('\n');
        } else {
            sb2.append("\t\tStatus: Acquired connection");
            sb2.append('\n');
            Aj.k kVar = this.f46885c;
            if (kVar != null) {
                sb2.append("\t\tCoroutine: " + kVar);
                sb2.append('\n');
            }
            Throwable th2 = this.f46886d;
            if (th2 != null) {
                sb2.append("\t\tAcquired:");
                sb2.append('\n');
                lines = StringsKt__StringsKt.lines(kotlin.jvm.internal.k.X(th2));
                Iterator it = CollectionsKt.E(lines, 1).iterator();
                while (it.hasNext()) {
                    sb2.append("\t\t" + ((String) it.next()));
                    sb2.append('\n');
                }
            }
        }
        if (c3550e != null) {
            StringBuilder sb3 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            synchronized (c3550e.f57954c) {
                i10 = c3550e.f57955d;
            }
            sb3.append(i10);
            sb2.append(sb3.toString());
            sb2.append('\n');
        }
    }

    @Override // q4.InterfaceC4643a
    public final InterfaceC4645c p2(String sql) {
        Intrinsics.d(sql, "sql");
        C3550e c3550e = this.f46887e;
        if (c3550e == null) {
            return this.f46883a.p2(sql);
        }
        Object c2 = c3550e.c(sql);
        Intrinsics.checkNotNull(c2);
        return new C3688g((InterfaceC4645c) c2);
    }

    public final String toString() {
        return this.f46883a.toString();
    }

    @Override // nl.InterfaceC4450a
    public final boolean tryLock() {
        return this.f46884b.tryLock();
    }
}
