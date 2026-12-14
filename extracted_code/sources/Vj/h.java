package Vj;

import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h extends k implements d {

    /* renamed from: e, reason: collision with root package name */
    public final Object f17074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Field field, Object obj) {
        super(field, false);
        Intrinsics.d(field, "field");
        this.f17074e = obj;
    }

    @Override // Vj.k, Vj.e
    public final Object call(Object[] args) {
        Intrinsics.d(args, "args");
        jc.g.i(this, args);
        return ((Field) this.f17083a).get(this.f17074e);
    }
}
