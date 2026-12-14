package Mg;

import dl.C3056n;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class m implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10295a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10296b;

    public /* synthetic */ m(int i10, Object obj) {
        this.f10295a = i10;
        this.f10296b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = this.f10295a;
        Object obj2 = this.f10296b;
        switch (i10) {
            case 0:
                ((v1.m) obj2).cancel(false);
                return Unit.INSTANCE;
            default:
                Result.Companion companion = Result.INSTANCE;
                Unit unit = Unit.INSTANCE;
                ((C3056n) obj2).resumeWith(Result.m66constructorimpl(unit));
                return unit;
        }
    }
}
