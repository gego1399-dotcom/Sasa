package Dd;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public class h extends Exception {
    @Deprecated
    public h() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str) {
        super(str);
        Preconditions.checkNotEmpty(str, "Detail message must not be empty");
    }
}
