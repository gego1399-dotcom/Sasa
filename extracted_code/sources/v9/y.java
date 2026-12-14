package v9;

import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import dl.G;
import io.ktor.utils.io.C3790m;
import io.ktor.utils.io.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import xi.EnumC5214e;

/* loaded from: classes3.dex */
public final class y extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f56784j;

    /* renamed from: k, reason: collision with root package name */
    public int f56785k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f56786l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f56784j = i10;
        this.f56786l = obj;
        this.m = obj2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f56784j) {
            case 0:
                return new y((J9.t) this.f56786l, (String) this.m, continuation, 0);
            case 1:
                return new y((x9.e) this.f56786l, (HintItem) this.m, continuation, 1);
            case 2:
                y yVar = new y((O9.a) this.m, continuation, 2);
                yVar.f56786l = obj;
                return yVar;
            case 3:
                return new y((String) this.m, (P8.a) this.f56786l, continuation, 3);
            case 4:
                y yVar2 = new y((O9.a) this.m, continuation, 4);
                yVar2.f56786l = obj;
                return yVar2;
            case 5:
                return new y((String) this.m, (P8.a) this.f56786l, continuation, 5);
            case 6:
                return new y((TokenizableComponent) this.f56786l, (F9.g) this.m, continuation, 6);
            case 7:
                return new y((Ii.e) this.f56786l, (C3790m) this.m, continuation, 7);
            case 8:
                y yVar3 = new y((EnumC5214e) this.m, continuation, 8);
                yVar3.f56786l = obj;
                return yVar3;
            default:
                y yVar4 = new y((Ii.a) this.m, continuation, 9);
                yVar4.f56786l = obj;
                return yVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f56784j) {
            case 0:
                return new y((J9.t) this.f56786l, (String) this.m, (Continuation) obj2, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new y((x9.e) this.f56786l, (HintItem) this.m, (Continuation) obj2, 1).invokeSuspend(Unit.INSTANCE);
            case 2:
                y yVar = new y((O9.a) this.m, (Continuation) obj2, 2);
                yVar.f56786l = (String) obj;
                return yVar.invokeSuspend(Unit.INSTANCE);
            case 3:
                return new y((String) this.m, (P8.a) this.f56786l, (Continuation) obj2, 3).invokeSuspend(Unit.INSTANCE);
            case 4:
                y yVar2 = new y((O9.a) this.m, (Continuation) obj2, 4);
                yVar2.f56786l = (String) obj;
                return yVar2.invokeSuspend(Unit.INSTANCE);
            case 5:
                return new y((String) this.m, (P8.a) this.f56786l, (Continuation) obj2, 5).invokeSuspend(Unit.INSTANCE);
            case 6:
                return new y((TokenizableComponent) this.f56786l, (F9.g) this.m, (Continuation) obj2, 6).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((y) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((y) create((Ci.c) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((y) create((W) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x014a, code lost:
    
        if (((java.lang.Boolean) r8).booleanValue() != false) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013b  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v9.y.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f56784j = i10;
        this.m = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(String str, P8.a aVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f56784j = i10;
        this.m = str;
        this.f56786l = aVar;
    }
}
