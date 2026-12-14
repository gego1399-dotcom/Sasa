package Q0;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public interface O extends r {
    default N Q(int i10, int i11, Map map, Function1 function1) {
        return l0(i10, i11, map, null, function1);
    }

    N l0(int i10, int i11, Map map, Function1 function1, Function1 function12);
}
