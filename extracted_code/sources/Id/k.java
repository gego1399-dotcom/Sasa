package Id;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class k extends l {
    public k(ArrayList arrayList) {
        super("Dependency cycle detected: " + Arrays.toString(arrayList.toArray()));
    }
}
