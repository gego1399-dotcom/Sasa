package Ba;

import java.util.Arrays;

/* loaded from: classes3.dex */
public enum q {
    URL("endpoint"),
    /* JADX INFO: Fake field, exist only in values array */
    ENABLED("is_enabled"),
    DATASETID("dataset_id"),
    ACCESSKEY("access_key");


    /* renamed from: a, reason: collision with root package name */
    public final String f1928a;

    q(String str) {
        this.f1928a = str;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static q[] valuesCustom() {
        return (q[]) Arrays.copyOf(values(), 4);
    }

    public final String a() {
        return this.f1928a;
    }
}
