package e2;

import Mg.r;
import android.content.Context;
import d2.C2847c;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f43914a = new LinkedHashSet();

    public static final C2847c a(Context context, String sharedPreferencesName, Set keysToMigrate) {
        Intrinsics.d(context, "context");
        Intrinsics.d(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.d(keysToMigrate, "keysToMigrate");
        Continuation continuation = null;
        return keysToMigrate == f43914a ? new C2847c(context, sharedPreferencesName, new r(keysToMigrate, continuation, 4), new j(3, null), 4) : new C2847c(context, sharedPreferencesName, keysToMigrate, new r(keysToMigrate, continuation, 4), new j(3, null));
    }
}
