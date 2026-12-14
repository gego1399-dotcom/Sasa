package Na;

import java.util.Arrays;

/* loaded from: classes3.dex */
public enum A {
    /* JADX INFO: Fake field, exist only in values array */
    ContextChoose("context_choose"),
    /* JADX INFO: Fake field, exist only in values array */
    JoinTournament("join_tournament");


    /* renamed from: a, reason: collision with root package name */
    public final String f10597a;

    A(String str) {
        this.f10597a = str;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static A[] valuesCustom() {
        return (A[]) Arrays.copyOf(values(), 2);
    }
}
