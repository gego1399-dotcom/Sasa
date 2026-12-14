package e0;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: e0.j1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3118j1 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f43648c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f43649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f43650e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f43651f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Hi.g f43652g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f43653h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f43654i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ I.p0 f43655j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Q0.o0 f43656k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f43657l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Integer n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ArrayList f43658o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Integer f43659p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3118j1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Hi.g gVar, int i10, int i11, I.p0 p0Var, Q0.o0 o0Var, int i12, int i13, Integer num, ArrayList arrayList5, Integer num2) {
        super(1);
        this.f43648c = arrayList;
        this.f43649d = arrayList2;
        this.f43650e = arrayList3;
        this.f43651f = arrayList4;
        this.f43652g = gVar;
        this.f43653h = i10;
        this.f43654i = i11;
        this.f43655j = p0Var;
        this.f43656k = o0Var;
        this.f43657l = i12;
        this.m = i13;
        this.n = num;
        this.f43658o = arrayList5;
        this.f43659p = num2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10;
        Q0.a0 a0Var = (Q0.a0) obj;
        ArrayList arrayList = this.f43648c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Q0.a0.f(a0Var, (Q0.b0) arrayList.get(i11), 0, 0);
        }
        ArrayList arrayList2 = this.f43649d;
        int size2 = arrayList2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            Q0.a0.f(a0Var, (Q0.b0) arrayList2.get(i12), 0, 0);
        }
        ArrayList arrayList3 = this.f43650e;
        int size3 = arrayList3.size();
        int i13 = 0;
        while (true) {
            i10 = this.f43657l;
            if (i13 >= size3) {
                break;
            }
            Q0.b0 b0Var = (Q0.b0) arrayList3.get(i13);
            int i14 = (this.f43653h - this.f43654i) / 2;
            Q0.o0 o0Var = this.f43656k;
            Q0.a0.f(a0Var, b0Var, this.f43655j.a(o0Var, o0Var.getLayoutDirection()) + i14, i10 - this.m);
            i13++;
        }
        ArrayList arrayList4 = this.f43651f;
        int size4 = arrayList4.size();
        for (int i15 = 0; i15 < size4; i15++) {
            Q0.b0 b0Var2 = (Q0.b0) arrayList4.get(i15);
            Integer num = this.n;
            Q0.a0.f(a0Var, b0Var2, 0, i10 - (num != null ? num.intValue() : 0));
        }
        Hi.g gVar = this.f43652g;
        if (gVar != null) {
            ArrayList arrayList5 = this.f43658o;
            int size5 = arrayList5.size();
            for (int i16 = 0; i16 < size5; i16++) {
                Q0.b0 b0Var3 = (Q0.b0) arrayList5.get(i16);
                int i17 = gVar.f6663b;
                Integer num2 = this.f43659p;
                Intrinsics.checkNotNull(num2);
                Q0.a0.f(a0Var, b0Var3, i17, i10 - num2.intValue());
            }
        }
        return Unit.INSTANCE;
    }
}
