package Vj;

import G0.C0398g;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g extends t {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17073e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Member member, Type type, Class cls, Type[] typeArr, int i10) {
        super(member, type, cls, typeArr);
        this.f17073e = i10;
    }

    @Override // Vj.e
    public final Object call(Object[] args) {
        switch (this.f17073e) {
            case 0:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                Constructor constructor = (Constructor) this.f17083a;
                C0398g c0398g = new C0398g(2);
                c0398g.j(args);
                c0398g.i(null);
                ArrayList arrayList = c0398g.f5385b;
                return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                return ((Constructor) this.f17083a).newInstance(Arrays.copyOf(args, args.length));
        }
    }
}
