package b2;

import java.io.Serializable;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: b2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1449l extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public Object f22763j;

    /* renamed from: k, reason: collision with root package name */
    public Serializable f22764k;

    /* renamed from: l, reason: collision with root package name */
    public Object f22765l;
    public Object m;
    public Iterator n;

    /* renamed from: o, reason: collision with root package name */
    public int f22766o;

    /* renamed from: p, reason: collision with root package name */
    public int f22767p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1432E f22768q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Em.X f22769r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1449l(C1432E c1432e, Em.X x10, Continuation continuation) {
        super(1, continuation);
        this.f22768q = c1432e;
        this.f22769r = x10;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C1449l(this.f22768q, this.f22769r, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C1449l) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1449l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
