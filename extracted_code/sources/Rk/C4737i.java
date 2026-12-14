package rk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: rk.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4737i extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f54660c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f54661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f54662e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4737i(String str, String str2, int i10) {
        super(1);
        this.f54660c = i10;
        this.f54661d = str;
        this.f54662e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f54660c) {
            case 0:
                C4744p function = (C4744p) obj;
                Intrinsics.d(function, "$this$function");
                C4732d c4732d = AbstractC4738j.f54664b;
                String str = this.f54661d;
                function.a(str, c4732d);
                C4732d c4732d2 = AbstractC4738j.f54663a;
                function.a(this.f54662e, c4732d, c4732d, c4732d2, c4732d2);
                function.c(str, c4732d2);
                break;
            case 1:
                C4744p function2 = (C4744p) obj;
                Intrinsics.d(function2, "$this$function");
                C4732d c4732d3 = AbstractC4738j.f54664b;
                String str2 = this.f54661d;
                function2.a(str2, c4732d3);
                function2.a(this.f54662e, c4732d3, c4732d3, c4732d3);
                function2.c(str2, c4732d3);
                break;
            case 2:
                C4744p function3 = (C4744p) obj;
                Intrinsics.d(function3, "$this$function");
                C4732d c4732d4 = AbstractC4738j.f54664b;
                String str3 = this.f54661d;
                function3.a(str3, c4732d4);
                C4732d c4732d5 = AbstractC4738j.f54665c;
                C4732d c4732d6 = AbstractC4738j.f54663a;
                function3.a(this.f54662e, c4732d4, c4732d4, c4732d5, c4732d6);
                function3.c(str3, c4732d6);
                break;
            case 3:
                C4744p function4 = (C4744p) obj;
                Intrinsics.d(function4, "$this$function");
                C4732d c4732d7 = AbstractC4738j.f54664b;
                String str4 = this.f54661d;
                function4.a(str4, c4732d7);
                C4732d c4732d8 = AbstractC4738j.f54665c;
                function4.a(str4, c4732d8);
                C4732d c4732d9 = AbstractC4738j.f54663a;
                function4.a(this.f54662e, c4732d7, c4732d8, c4732d8, c4732d9);
                function4.c(str4, c4732d9);
                break;
            case 4:
                C4744p function5 = (C4744p) obj;
                Intrinsics.d(function5, "$this$function");
                C4732d c4732d10 = AbstractC4738j.f54665c;
                function5.a(this.f54661d, c4732d10);
                function5.c(this.f54662e, AbstractC4738j.f54664b, c4732d10);
                break;
            default:
                C4744p function6 = (C4744p) obj;
                Intrinsics.d(function6, "$this$function");
                function6.a(this.f54661d, AbstractC4738j.f54663a);
                function6.c(this.f54662e, AbstractC4738j.f54664b, AbstractC4738j.f54665c);
                break;
        }
        return Unit.INSTANCE;
    }
}
