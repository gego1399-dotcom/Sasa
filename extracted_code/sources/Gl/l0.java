package gl;

import dl.C3056n;
import fl.EnumC3320a;
import hl.AbstractC3612b;
import hl.AbstractC3613c;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l0 extends AbstractC3612b implements InterfaceC3432T, InterfaceC3447i, hl.t {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f45632f = AtomicReferenceFieldUpdater.newUpdater(l0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: e, reason: collision with root package name */
    public int f45633e;

    public l0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // hl.t
    public final InterfaceC3447i a(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || enumC3320a != EnumC3320a.f44790b) ? a0.q(this, kVar, i10, enumC3320a) : this;
    }

    @Override // gl.InterfaceC3431S
    public final boolean b(Object obj) {
        i(obj);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11, r12) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ce, code lost:
    
        if (r6.c(r0) == r1) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:15:0x0077, B:17:0x007f, B:20:0x0086, B:21:0x008a, B:25:0x008d, B:27:0x00ae, B:30:0x00be, B:33:0x0093, B:36:0x009a, B:44:0x004f, B:46:0x0059, B:47:0x0068), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0036, B:15:0x0077, B:17:0x007f, B:20:0x0086, B:21:0x008a, B:25:0x008d, B:27:0x00ae, B:30:0x00be, B:33:0x0093, B:36:0x009a, B:44:0x004f, B:46:0x0059, B:47:0x0068), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00bd -> B:15:0x0077). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ce -> B:15:0x0077). Please report as a decompilation issue!!! */
    @Override // gl.InterfaceC3447i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(gl.InterfaceC3448j r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.l0.collect(gl.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // hl.AbstractC3612b
    public final hl.d d() {
        return new m0();
    }

    @Override // hl.AbstractC3612b
    public final hl.d[] e() {
        return new m0[2];
    }

    @Override // gl.InterfaceC3431S, gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        i(obj);
        return Unit.INSTANCE;
    }

    @Override // gl.j0
    public final Object getValue() {
        Od.w wVar = AbstractC3613c.f46441b;
        Object obj = f45632f.get(this);
        if (obj == wVar) {
            return null;
        }
        return obj;
    }

    public final boolean h(Object obj, Object obj2) {
        Od.w wVar = AbstractC3613c.f46441b;
        if (obj == null) {
            obj = wVar;
        }
        if (obj2 == null) {
            obj2 = wVar;
        }
        return j(obj, obj2);
    }

    public final void i(Object obj) {
        if (obj == null) {
            obj = AbstractC3613c.f46441b;
        }
        j(null, obj);
    }

    public final boolean j(Object obj, Object obj2) {
        int i10;
        hl.d[] dVarArr;
        Od.w wVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45632f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !Intrinsics.areEqual(obj3, obj)) {
                return false;
            }
            if (Intrinsics.areEqual(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.f45633e;
            if ((i11 & 1) != 0) {
                this.f45633e = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f45633e = i12;
            hl.d[] dVarArr2 = this.f46436a;
            Unit unit = Unit.INSTANCE;
            while (true) {
                m0[] m0VarArr = (m0[]) dVarArr2;
                if (m0VarArr != null) {
                    for (m0 m0Var : m0VarArr) {
                        if (m0Var != null) {
                            AtomicReference atomicReference = m0Var.f45637a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (wVar = a0.f45589c)) {
                                    Od.w wVar2 = a0.f45588b;
                                    if (obj4 != wVar2) {
                                        while (!atomicReference.compareAndSet(obj4, wVar2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        Result.Companion companion = Result.INSTANCE;
                                        ((C3056n) obj4).resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, wVar)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f45633e;
                    if (i10 == i12) {
                        this.f45633e = i12 + 1;
                        return true;
                    }
                    dVarArr = this.f46436a;
                    Unit unit2 = Unit.INSTANCE;
                }
                dVarArr2 = dVarArr;
                i12 = i10;
            }
        }
    }
}
