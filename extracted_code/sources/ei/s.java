package ei;

import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public abstract class s {
    public static final void a(Function1 function1, d dVar) {
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(dVar))));
    }

    public static final void b(ArrayList arrayList, Function1 function1) {
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(arrayList)));
    }
}
